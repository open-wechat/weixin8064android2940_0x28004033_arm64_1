package com.tencent.tav.decoder;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.logger.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes13.dex */
public class VideoTexture implements SurfaceTexture.OnFrameAvailableListener {
    private static final String TAG = "VideoTexture";
    private Filter copyFilter;
    private VideoCropInfo cropInfo;
    private boolean frameAvailable;
    private final Object frameSyncObject;
    private int preferRotation;
    private boolean quitFlag;
    private RenderContext renderContext;
    private HandlerThread renderThread;
    private SurfaceTexture surfaceTexture;
    private int surfaceTextureRotation;
    private final float[] surfaceTextureTransform;
    private TextureInfo textureInfo;
    private Matrix textureMatrix;
    private int textureType;

    public VideoTexture(TextureInfo textureInfo) {
        this.frameSyncObject = new Object();
        this.quitFlag = false;
        float[] fArr = new float[16];
        this.surfaceTextureTransform = fArr;
        this.surfaceTextureRotation = 0;
        this.preferRotation = 0;
        this.textureInfo = textureInfo;
        initSurfaceTexture(textureInfo.textureID);
        this.surfaceTexture.getTransformMatrix(fArr);
        this.preferRotation = 0;
    }

    private Matrix getTextureMatrix(SurfaceTexture surfaceTexture, int i16) {
        surfaceTexture.getTransformMatrix(this.surfaceTextureTransform);
        float[] fArr = this.surfaceTextureTransform;
        float f16 = fArr[0];
        float f17 = fArr[4];
        float f18 = fArr[12];
        float f19 = fArr[1];
        float f26 = fArr[5];
        float f27 = fArr[13];
        Matrix matrix = new Matrix();
        Matrix matrix2 = new Matrix();
        if (i16 != 0) {
            DecoderUtils.getRotationMatrix(matrix2, i16, 1.0f, 1.0f);
        }
        if (((int) f16) == f16 && ((int) f19) == f19 && ((int) f17) == f17 && ((int) f26) == f26) {
            matrix.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f});
            if (i16 != 0) {
                matrix.preConcat(matrix2);
            }
        } else {
            matrix.setValues(new float[]{f16, f17, f18, f19, f26, f27, 0.0f, 0.0f, 1.0f});
        }
        if (i16 != 0) {
            Matrix matrix3 = new Matrix();
            matrix2.invert(matrix3);
            matrix.postConcat(matrix3);
        }
        return matrix;
    }

    private void initSurfaceTexture(int i16) {
        this.surfaceTexture = new SurfaceTexture(i16);
        this.surfaceTexture.setOnFrameAvailableListener(this, this.renderThread != null ? new Handler(this.renderThread.getLooper()) : new Handler(Looper.getMainLooper()));
    }

    private boolean isIdentity() {
        Matrix matrix = this.textureMatrix;
        return matrix == null || matrix.isIdentity();
    }

    private boolean isOES() {
        return this.textureType == 36197;
    }

    private void reflectLooper() throws IllegalAccessException, NoSuchFieldException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        Class<?>[] declaredClasses = SurfaceTexture.class.getDeclaredClasses();
        int length = declaredClasses.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                cls = null;
                break;
            }
            cls = declaredClasses[i16];
            if (cls.getName().toLowerCase().contains("handler")) {
                break;
            } else {
                i16++;
            }
        }
        if (cls == null) {
            return;
        }
        Class<?>[] clsArr = {SurfaceTexture.class, Looper.class};
        try {
            HandlerThread handlerThread = this.renderThread;
            Object objNewInstance = cls.getConstructor(clsArr).newInstance(this.surfaceTexture, handlerThread != null ? handlerThread.getLooper() : Looper.getMainLooper());
            Field declaredField = this.surfaceTexture.getClass().getDeclaredField("mEventHandler");
            declaredField.setAccessible(true);
            declaredField.set(this.surfaceTexture, objNewInstance);
        } catch (Exception e16) {
            Logger.e(TAG, "reflectLooper", e16);
        }
    }

    private void releaseFilter() {
        Filter filter = this.copyFilter;
        if (filter != null) {
            filter.release();
        }
    }

    private void releaseTextureInfo() {
        TextureInfo textureInfo = this.textureInfo;
        if (textureInfo != null) {
            textureInfo.release();
            this.textureInfo = null;
        }
    }

    public boolean awaitNewImage() {
        return awaitNewImage(3000L);
    }

    public TextureInfo copyTexture() {
        if (this.copyFilter == null) {
            Filter filter = new Filter();
            this.copyFilter = filter;
            filter.setRendererWidth(this.renderContext.width());
            this.copyFilter.setRendererHeight(this.renderContext.height());
            this.copyFilter.setRenderForScreen(false);
        }
        Filter filter2 = this.copyFilter;
        TextureInfo textureInfo = this.textureInfo;
        return filter2.applyFilter(textureInfo, null, textureInfo.getTextureMatrix());
    }

    public VideoCropInfo getCropInfo() {
        return this.cropInfo;
    }

    public int getPreferRotation() {
        return this.preferRotation;
    }

    public RenderContext getRenderContext() {
        return this.renderContext;
    }

    public int getSurfaceTextureRotation() {
        return this.surfaceTextureRotation;
    }

    public float[] getSurfaceTextureTransform() {
        return this.surfaceTextureTransform;
    }

    public TextureInfo getTextureInfo() {
        return this.textureInfo;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.frameSyncObject) {
            if (this.frameAvailable) {
                new RuntimeException("frameAvailable already set, frame could be dropped");
            } else {
                this.frameAvailable = true;
                this.frameSyncObject.notifyAll();
            }
        }
    }

    public void quitIfWaiting() {
        synchronized (this.frameSyncObject) {
            this.quitFlag = true;
            this.frameSyncObject.notifyAll();
        }
    }

    public void release() {
        releaseTextureInfo();
        releaseSurfaceTexture();
        releaseFilter();
    }

    public void releaseSurfaceTexture() {
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.surfaceTexture = null;
        }
    }

    public void setCropInfo(VideoCropInfo videoCropInfo) {
        this.cropInfo = videoCropInfo;
        if (videoCropInfo == null || videoCropInfo.width <= 0 || videoCropInfo.height <= 0) {
            return;
        }
        TextureInfo textureInfo = this.textureInfo;
        int i16 = textureInfo.textureID;
        int i17 = textureInfo.textureType;
        int i18 = videoCropInfo.width;
        int i19 = videoCropInfo.height;
        Matrix textureMatrix = textureInfo.getTextureMatrix();
        TextureInfo textureInfo2 = this.textureInfo;
        this.textureInfo = new TextureInfo(i16, i17, i18, i19, textureMatrix, textureInfo2.preferRotation, textureInfo2.surfaceTextureTransform);
    }

    public void setRenderContext(RenderContext renderContext) {
        this.renderContext = renderContext;
    }

    public void setSurfaceTextureRotation(int i16) {
        this.surfaceTextureRotation = i16;
    }

    public SurfaceTexture surfaceTexture() {
        return this.surfaceTexture;
    }

    public Matrix surfaceTextureMatrix() {
        if (isIdentity() && isOES()) {
            this.textureMatrix = getTextureMatrix(this.surfaceTexture, this.preferRotation);
        }
        return this.textureMatrix;
    }

    public boolean awaitNewImage(long j16) {
        int iCeil = (int) Math.ceil((j16 * 1.0f) / 50.0f);
        synchronized (this.frameSyncObject) {
            while (!this.frameAvailable && !this.quitFlag && iCeil > 0) {
                iCeil--;
                try {
                    this.frameSyncObject.wait(50L);
                } catch (InterruptedException unused) {
                }
            }
            this.frameAvailable = false;
            if (iCeil == 0) {
                return false;
            }
            if (this.quitFlag) {
                this.quitFlag = false;
                return false;
            }
            RenderContext.checkEglError("before updateTexImage");
            this.surfaceTexture.updateTexImage();
            this.textureInfo.setTextureMatrix(getTextureMatrix(this.surfaceTexture, this.preferRotation));
            this.textureInfo.setSurfaceTextureTransform(this.surfaceTextureTransform);
            this.textureInfo.setSurfaceTextureRotation(this.surfaceTextureRotation);
            VideoCropInfo videoCropInfo = this.cropInfo;
            if (videoCropInfo == null) {
                return true;
            }
            if (videoCropInfo.cropRight - videoCropInfo.cropLeft == videoCropInfo.width && videoCropInfo.cropBottom - videoCropInfo.cropTop == videoCropInfo.height) {
                return true;
            }
            TextureInfo textureInfo = this.textureInfo;
            VideoCropInfo videoCropInfo2 = this.cropInfo;
            textureInfo.setTextureRect(new Rect(videoCropInfo2.cropLeft, videoCropInfo2.cropTop, videoCropInfo2.cropRight, videoCropInfo2.cropBottom));
            return true;
        }
    }

    public VideoTexture(int i16, int i17) {
        this(i16, i17, 36197, 0, null);
    }

    public VideoTexture(int i16, int i17, int i18, int i19, HandlerThread handlerThread) {
        this(i16, i17, i18, i19, RenderContext.createTexture(i18), handlerThread);
    }

    public VideoTexture(int i16, int i17, int i18, int i19, int i26, HandlerThread handlerThread) {
        this.frameSyncObject = new Object();
        this.quitFlag = false;
        this.surfaceTextureTransform = new float[16];
        this.surfaceTextureRotation = 0;
        this.preferRotation = 0;
        this.textureType = i18;
        this.renderThread = handlerThread;
        initSurfaceTexture(i26);
        this.textureInfo = new TextureInfo(i26, i18, i16, i17, null, i19);
        this.preferRotation = i19;
    }
}
