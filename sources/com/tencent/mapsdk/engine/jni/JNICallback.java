package com.tencent.mapsdk.engine.jni;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.os.AsyncTask;
import com.tencent.map.lib.JNIInterfaceCallback;
import com.tencent.map.lib.models.MapTileID;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.engine.jni.models.IconImageInfo;
import com.tencent.mapsdk.engine.jni.models.TextBitmapInfo;
import com.tencent.mapsdk.internal.bq;
import com.tencent.mapsdk.internal.hr;
import com.tencent.mapsdk.internal.kt;
import com.tencent.mapsdk.internal.kx;
import com.tencent.mapsdk.internal.lb;
import com.tencent.mapsdk.internal.lt;
import com.tencent.mapsdk.internal.na;
import com.tencent.mapsdk.internal.oo;
import com.tencent.mapsdk.internal.os;
import com.tencent.mapsdk.internal.ot;
import com.tencent.mapsdk.internal.ox;
import com.tencent.mapsdk.internal.oy;
import com.tencent.mapsdk.internal.oz;
import com.tencent.mapsdk.internal.pa;
import com.tencent.mapsdk.internal.pb;
import com.tencent.mapsdk.internal.pc;
import com.tencent.mapsdk.internal.pd;
import com.tencent.mapsdk.internal.pe;
import com.tencent.mapsdk.internal.w;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.Hashtable;

/* loaded from: classes11.dex */
public class JNICallback implements JNIInterfaceCallback {
    private static final int CB_TYPE_CAL_TEXT_SIZE = 2;
    private static final int CB_TYPE_CANCEL_DOWNLOAD = 10;
    private static final int CB_TYPE_DECODE_IMG = 11;
    private static final int CB_TYPE_DOWNLOAD = 3;
    private static final int CB_TYPE_DRAW_TEXT = 1;
    private static final int CB_TYPE_INDOOR_BUILDING_CHANGED = 8;
    private static final int CB_TYPE_LOAD_RES = 4;
    private static final int CB_TYPE_NOTIFY_SET_CENTER_AND_SCALE_ANIM_FINISHED = 9;
    private static final int CB_TYPE_REPORT_ENGINE_CRASH_INFO = 7;
    private static final int CB_TYPE_UPDATE_MAP_PARAM = 6;
    private static final int CB_TYPE_WRITE_FILE = 5;
    private static final int IMG_TYPE_SAT = 1;
    private os mCancelDownloadCallback;
    private oy mCbkGetGLContext;
    private ot mDownloadCallback;
    private final bq mEngineCrashInfoRecorder;
    private ox mIndoorBuildingChangeCallback;
    private final pa mMapAnimCallback;
    private oz mMapCameraChangeCallback;
    private final pe mMapLayerClickResultCallback;
    private final pb mMapLoadFinishedCallback;
    private pd mMapParamChangeCallback;
    private oo mRender;
    private w mResources;
    private Hashtable<Long, Paint> mTextPaints = new Hashtable<>();
    private Hashtable<Long, PointF> mTextSizeBuffers = new Hashtable<>();
    private Bitmap textCanvas;
    private final pc thisMapMarkerCollisionChangedCallback;

    public static final class a extends AsyncTask<Void, Void, Void> {

        /* renamed from: a, reason: collision with root package name */
        private String f30185a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f30186b;

        public a(String str, byte[] bArr) {
            this.f30185a = str;
            this.f30186b = bArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x003e A[EXC_TOP_SPLITTER, PHI: r2
  0x003e: PHI (r2v5 java.io.FileOutputStream) = (r2v4 java.io.FileOutputStream), (r2v7 java.io.FileOutputStream) binds: [B:17:0x003c, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private java.lang.Void a() throws java.lang.Throwable {
            /*
                r4 = this;
                java.io.File r0 = new java.io.File
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = r4.f30185a
                r1.append(r2)
                java.lang.String r2 = ".tmp"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                r1 = 0
                boolean r2 = r0.exists()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L3b java.io.FileNotFoundException -> L42
                if (r2 != 0) goto L22
                com.tencent.mapsdk.internal.ks.a(r0)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L3b java.io.FileNotFoundException -> L42
            L22:
                java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L3b java.io.FileNotFoundException -> L42
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L3b java.io.FileNotFoundException -> L42
                byte[] r3 = r4.f30186b     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L3c java.io.FileNotFoundException -> L43
                r2.write(r3)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L3c java.io.FileNotFoundException -> L43
                r2.close()     // Catch: java.io.IOException -> L2f
            L2f:
                r2 = 1
                goto L47
            L31:
                r0 = move-exception
                r1 = r2
                goto L35
            L34:
                r0 = move-exception
            L35:
                if (r1 == 0) goto L3a
                r1.close()     // Catch: java.io.IOException -> L3a
            L3a:
                throw r0
            L3b:
                r2 = r1
            L3c:
                if (r2 == 0) goto L46
            L3e:
                r2.close()     // Catch: java.io.IOException -> L46
                goto L46
            L42:
                r2 = r1
            L43:
                if (r2 == 0) goto L46
                goto L3e
            L46:
                r2 = 0
            L47:
                if (r2 == 0) goto L53
                java.io.File r2 = new java.io.File
                java.lang.String r3 = r4.f30185a
                r2.<init>(r3)
                r0.renameTo(r2)
            L53:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.engine.jni.JNICallback.a.a():java.lang.Void");
        }

        @Override // android.os.AsyncTask
        public final /* synthetic */ Void doInBackground(Void[] voidArr) {
            return a();
        }
    }

    public JNICallback(oo ooVar, w wVar, ot otVar, os osVar, pb pbVar, ox oxVar, pa paVar, bq bqVar, pd pdVar, oz ozVar, pe peVar, pc pcVar) {
        this.mRender = ooVar;
        this.mResources = wVar;
        this.mDownloadCallback = otVar;
        this.mCancelDownloadCallback = osVar;
        this.mMapLoadFinishedCallback = pbVar;
        this.mMapParamChangeCallback = pdVar;
        this.mIndoorBuildingChangeCallback = oxVar;
        this.mMapCameraChangeCallback = ozVar;
        this.mMapAnimCallback = paVar;
        this.mEngineCrashInfoRecorder = bqVar;
        this.mMapLayerClickResultCallback = peVar;
        this.thisMapMarkerCollisionChangedCallback = pcVar;
    }

    private void cacheTextPaint(Paint paint) {
        Hashtable<Long, Paint> hashtable = this.mTextPaints;
        if (hashtable != null) {
            hashtable.put(Long.valueOf(Thread.currentThread().getId()), paint);
        }
    }

    private void cacheTextSize(PointF pointF) {
        Hashtable<Long, PointF> hashtable = this.mTextSizeBuffers;
        if (hashtable != null) {
            hashtable.put(Long.valueOf(Thread.currentThread().getId()), pointF);
        }
    }

    private PointF calTextSize(String str, int i16) {
        float fMeasureText = initTextPaint(i16).measureText(str) + 1.0f;
        int i17 = i16 + 8;
        PointF textSize = getTextSize();
        if (textSize == null) {
            textSize = new PointF();
            cacheTextSize(textSize);
        }
        textSize.x = fMeasureText;
        textSize.y = i17;
        return textSize;
    }

    private void cancelDownload(String str, lt ltVar) {
        if (this.mCancelDownloadCallback != null) {
            LogUtil.b("Engine callback cancel download:".concat(String.valueOf(str)));
            this.mCancelDownloadCallback.a(str, ltVar);
        }
    }

    private IconImageInfo decodeImage(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        IconImageInfo iconImageInfo = new IconImageInfo();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                iconImageInfo.bitmap = BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                iconImageInfo.scale = 1.0f;
            } catch (OutOfMemoryError unused) {
                LogUtil.c("Engine callback decodeImg: failed to decode stream.");
            }
            return iconImageInfo;
        } finally {
            kt.a((Closeable) byteArrayInputStream);
        }
    }

    private void download(String str, lt ltVar) {
        if (this.mDownloadCallback != null) {
            LogUtil.b("Engine callback download:" + str + ":" + ltVar);
            this.mDownloadCallback.b(str, ltVar);
        }
    }

    private Bitmap drawText(int i16, String str, byte[] bArr) {
        TextBitmapInfo textBitmapInfo = new TextBitmapInfo();
        textBitmapInfo.fill(bArr);
        if (textBitmapInfo.width == 0 || textBitmapInfo.height == 0) {
            return null;
        }
        if (this.textCanvas == null) {
            this.textCanvas = Bitmap.createBitmap(400, 400, Bitmap.Config.ALPHA_8);
        }
        if (this.textCanvas == null) {
            return null;
        }
        Paint paintInitTextPaint = initTextPaint(i16);
        this.textCanvas.eraseColor(0);
        Canvas canvas = new Canvas(this.textCanvas);
        float fDescent = 200.0f - ((paintInitTextPaint.descent() + paintInitTextPaint.ascent()) / 2.0f);
        paintInitTextPaint.setFakeBoldText(textBitmapInfo.bold);
        canvas.drawText(str, 200.0f, fDescent, paintInitTextPaint);
        return this.textCanvas;
    }

    private Paint getTextPaint() {
        Hashtable<Long, Paint> hashtable = this.mTextPaints;
        if (hashtable == null) {
            return null;
        }
        return hashtable.get(Long.valueOf(Thread.currentThread().getId()));
    }

    private PointF getTextSize() {
        Hashtable<Long, PointF> hashtable = this.mTextSizeBuffers;
        if (hashtable == null) {
            return null;
        }
        return hashtable.get(Long.valueOf(Thread.currentThread().getId()));
    }

    private Paint initTextPaint(int i16) {
        Paint textPaint = getTextPaint();
        if (textPaint == null) {
            textPaint = new na(this.mResources.f33870a);
            textPaint.setTypeface(Typeface.DEFAULT);
            textPaint.setAntiAlias(true);
            textPaint.setStyle(Paint.Style.FILL);
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setLinearText(true);
            cacheTextPaint(textPaint);
        }
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(i16);
        return textPaint;
    }

    private IconImageInfo loadImage(int i16, byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                String str = new String(bArr);
                if (i16 != 1) {
                    return this.mResources.a(str);
                }
                w wVar = this.mResources;
                IconImageInfo iconImageInfo = new IconImageInfo();
                iconImageInfo.scale = wVar.f33872c;
                iconImageInfo.anchorPointX1 = 0.5f;
                iconImageInfo.anchorPointY1 = 0.5f;
                iconImageInfo.bitmap = wVar.a(str, Bitmap.Config.RGB_565);
                return iconImageInfo;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private void writeFile(String str, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        new a(str, bArr).execute(new Void[0]);
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public Object callback(int i16, int i17, String str, byte[] bArr, Object obj) {
        JNIEvent jNIEvent = new JNIEvent();
        jNIEvent.f30187id = i17;
        jNIEvent.name = str;
        jNIEvent.data = bArr;
        jNIEvent.extra = obj;
        return callback(i16, jNIEvent);
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public int callbackGetGLContext() {
        oy oyVar = this.mCbkGetGLContext;
        if (oyVar != null) {
            return oyVar.getEGLContextHash();
        }
        return 0;
    }

    public void destory() {
        Hashtable<Long, Paint> hashtable = this.mTextPaints;
        if (hashtable != null) {
            hashtable.clear();
            this.mTextPaints = null;
        }
        Hashtable<Long, PointF> hashtable2 = this.mTextSizeBuffers;
        if (hashtable2 != null) {
            hashtable2.clear();
            this.mTextSizeBuffers = null;
        }
        this.mResources = null;
        this.mDownloadCallback = null;
        this.mCancelDownloadCallback = null;
        this.mMapParamChangeCallback = null;
        this.mIndoorBuildingChangeCallback = null;
        this.mMapCameraChangeCallback = null;
        this.mRender = null;
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public boolean onJniCallbackRenderMapFrame(int i16) {
        oo ooVar = this.mRender;
        if (ooVar != null) {
            return ooVar.a(i16);
        }
        return false;
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onMapCameraChangeStopped() {
        oz ozVar = this.mMapCameraChangeCallback;
        if (ozVar != null) {
            ozVar.k();
        }
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onMapCameraChanged() {
        oz ozVar = this.mMapCameraChangeCallback;
        if (ozVar != null) {
            ozVar.j();
        }
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onMapLoaded() {
        pb pbVar = this.mMapLoadFinishedCallback;
        if (pbVar != null) {
            pbVar.p_();
        }
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onMarkerCollisionCallback(int[] iArr, int[] iArr2) {
        pc pcVar = this.thisMapMarkerCollisionChangedCallback;
        if (pcVar != null) {
            pcVar.a(iArr, iArr2);
        }
    }

    @Override // com.tencent.map.lib.JNIInterfaceCallback
    public void onVisualLayerClickResult(float f16, float f17, long j16, String str, String str2) {
        pe peVar = this.mMapLayerClickResultCallback;
        if (peVar != null) {
            peVar.a(f16, f17, j16, str, str2);
        }
    }

    public void setMapCallbackGetGLContext(oy oyVar) {
        this.mCbkGetGLContext = oyVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Object callback(int i16, JNIEvent jNIEvent) throws SecurityException {
        switch (i16) {
            case 1:
                return drawText(jNIEvent.f30187id, jNIEvent.name, jNIEvent.data);
            case 2:
                return calTextSize(jNIEvent.name, jNIEvent.f30187id);
            case 3:
                if (!hr.a(jNIEvent.name)) {
                    lt ltVar = new lt();
                    ltVar.f31812a = jNIEvent.f30187id;
                    Object obj = jNIEvent.extra;
                    if (obj instanceof MapTileID) {
                        MapTileID mapTileID = (MapTileID) obj;
                        ltVar.f31813b = mapTileID.getDataSource().getValue();
                        ltVar.f31814c = mapTileID.getPriority().getValue();
                    }
                    ltVar.f31815d = jNIEvent.extra;
                    download(jNIEvent.name, ltVar);
                }
                return null;
            case 4:
                IconImageInfo iconImageInfoLoadImage = loadImage(jNIEvent.f30187id, jNIEvent.data);
                byte[] bArr = jNIEvent.data;
                if (bArr == null) {
                    return iconImageInfoLoadImage;
                }
                new String(bArr);
                return iconImageInfoLoadImage;
            case 5:
                LogUtil.b(kx.f31644g, "CB_TYPE_WRITE_FILE:" + jNIEvent.name);
                writeFile(jNIEvent.name, jNIEvent.data);
                return null;
            case 6:
                pd pdVar = this.mMapParamChangeCallback;
                if (pdVar != null) {
                    pdVar.g();
                }
                return null;
            case 7:
                bq bqVar = this.mEngineCrashInfoRecorder;
                if (bqVar != null) {
                    bqVar.a(jNIEvent.name);
                }
                return null;
            case 8:
                ox oxVar = this.mIndoorBuildingChangeCallback;
                if (oxVar != null) {
                    oxVar.e();
                }
                return null;
            case 9:
                pa paVar = this.mMapAnimCallback;
                if (paVar != null) {
                    paVar.b(jNIEvent.f30187id > 0);
                }
                return null;
            case 10:
                lb.a("CB_TYPE_CANCEL_DOWNLOAD", jNIEvent);
                if (!hr.a(jNIEvent.name)) {
                    lt ltVar2 = new lt();
                    ltVar2.f31812a = jNIEvent.f30187id;
                    Object obj2 = jNIEvent.extra;
                    if (obj2 instanceof MapTileID) {
                        MapTileID mapTileID2 = (MapTileID) obj2;
                        ltVar2.f31813b = mapTileID2.getDataSource().getValue();
                        ltVar2.f31814c = mapTileID2.getPriority().getValue();
                    }
                    ltVar2.f31815d = jNIEvent.extra;
                    cancelDownload(jNIEvent.name, ltVar2);
                }
                return null;
            case 11:
                lb.a("CB_TYPE_DECODE_IMG", jNIEvent);
                return decodeImage(jNIEvent.data);
            default:
                return null;
        }
    }
}
