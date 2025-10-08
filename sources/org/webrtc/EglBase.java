package org.webrtc;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLContext;
import org.webrtc.EglBase10;
import org.webrtc.EglBase14;

/* loaded from: classes13.dex */
public interface EglBase {
    public static final int EGL_OPENGL_ES2_BIT = 4;
    public static final int EGL_OPENGL_ES3_BIT = 64;
    public static final int EGL_RECORDABLE_ANDROID = 12610;
    public static final Object lock = new Object();
    public static final int[] CONFIG_PLAIN = EglBaseStatic.configBuilder().createConfigAttributes();
    public static final int[] CONFIG_RGBA = EglBaseStatic.configBuilder().setHasAlphaChannel(true).createConfigAttributes();
    public static final int[] CONFIG_PIXEL_BUFFER = EglBaseStatic.configBuilder().setSupportsPixelBuffer(true).createConfigAttributes();
    public static final int[] CONFIG_PIXEL_RGBA_BUFFER = EglBaseStatic.configBuilder().setHasAlphaChannel(true).setSupportsPixelBuffer(true).createConfigAttributes();
    public static final int[] CONFIG_RECORDABLE = EglBaseStatic.configBuilder().setIsRecordable(true).createConfigAttributes();

    public static class ConfigBuilder {
        private boolean hasAlphaChannel;
        private boolean isRecordable;
        private int openGlesVersion = 2;
        private boolean supportsPixelBuffer;

        public int[] createConfigAttributes() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(12324);
            arrayList.add(8);
            arrayList.add(12323);
            arrayList.add(8);
            arrayList.add(12322);
            arrayList.add(8);
            if (this.hasAlphaChannel) {
                arrayList.add(12321);
                arrayList.add(8);
            }
            int i16 = this.openGlesVersion;
            if (i16 == 2 || i16 == 3) {
                arrayList.add(12352);
                arrayList.add(Integer.valueOf(this.openGlesVersion == 3 ? 64 : 4));
            }
            if (this.supportsPixelBuffer) {
                arrayList.add(12339);
                arrayList.add(1);
            }
            if (this.isRecordable) {
                arrayList.add(Integer.valueOf(EglBase.EGL_RECORDABLE_ANDROID));
                arrayList.add(1);
            }
            arrayList.add(12344);
            int[] iArr = new int[arrayList.size()];
            for (int i17 = 0; i17 < arrayList.size(); i17++) {
                iArr[i17] = ((Integer) arrayList.get(i17)).intValue();
            }
            return iArr;
        }

        public ConfigBuilder setHasAlphaChannel(boolean z16) {
            this.hasAlphaChannel = z16;
            return this;
        }

        public ConfigBuilder setIsRecordable(boolean z16) {
            this.isRecordable = z16;
            return this;
        }

        public ConfigBuilder setOpenGlesVersion(int i16) {
            if (i16 >= 1 && i16 <= 3) {
                this.openGlesVersion = i16;
                return this;
            }
            throw new IllegalArgumentException("OpenGL ES version " + i16 + " not supported");
        }

        public ConfigBuilder setSupportsPixelBuffer(boolean z16) {
            this.supportsPixelBuffer = z16;
            return this;
        }
    }

    /* loaded from: classes8.dex */
    public interface Context {
        public static final long NO_CONTEXT = 0;

        long getNativeEglContext();
    }

    public static class EglBaseStatic {
        public static ConfigBuilder configBuilder() {
            return new ConfigBuilder();
        }

        public static EglBase create(Context context, int[] iArr) {
            if (context == null) {
                return EglBase14Impl.isEGL14Supported() ? createEgl14(iArr) : createEgl10(iArr);
            }
            if (context instanceof EglBase14.Context) {
                return createEgl14((EglBase14.Context) context, iArr);
            }
            if (context instanceof EglBase10.Context) {
                return createEgl10((EglBase10.Context) context, iArr);
            }
            throw new IllegalArgumentException("Unrecognized Context");
        }

        public static EglBase10 createEgl10(int[] iArr) {
            return new EglBase10Impl(null, iArr);
        }

        public static EglBase14 createEgl14(int[] iArr) {
            return new EglBase14Impl(null, iArr);
        }

        public static int getOpenGlesVersionFromConfig(int[] iArr) {
            for (int i16 = 0; i16 < iArr.length - 1; i16++) {
                if (iArr[i16] == 12352) {
                    int i17 = iArr[i16 + 1];
                    if (i17 != 4) {
                        return i17 != 64 ? 1 : 3;
                    }
                    return 2;
                }
            }
            return 1;
        }

        public static EglBase10 createEgl10(EglBase10.Context context, int[] iArr) {
            return new EglBase10Impl(context == null ? null : context.getRawContext(), iArr);
        }

        public static EglBase14 createEgl14(EglBase14.Context context, int[] iArr) {
            return new EglBase14Impl(context == null ? null : context.getRawContext(), iArr);
        }

        public static EglBase10 createEgl10(EGLContext eGLContext, int[] iArr) {
            return new EglBase10Impl(eGLContext, iArr);
        }

        public static EglBase14 createEgl14(android.opengl.EGLContext eGLContext, int[] iArr) {
            return new EglBase14Impl(eGLContext, iArr);
        }

        public static EglBase create() {
            return create(null, EglBase.CONFIG_PLAIN);
        }

        public static EglBase create(Context context) {
            return create(context, EglBase.CONFIG_PLAIN);
        }
    }

    void createDummyPbufferSurface();

    void createPbufferSurface(int i16, int i17);

    void createSurface(SurfaceTexture surfaceTexture);

    void createSurface(Surface surface);

    void detachCurrent();

    Context getEglBaseContext();

    boolean hasSurface();

    void makeCurrent();

    void release();

    void releaseSurface();

    int surfaceHeight();

    int surfaceWidth();

    void swapBuffers();

    void swapBuffers(long j16);
}
