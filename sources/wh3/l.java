package wh3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.plugin.api.recordView.MMSightCameraGLSurfaceView;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import ui3.y;
import ui3.z;

/* loaded from: classes13.dex */
public final class l extends BasePluginLayout implements z {
    public static final /* synthetic */ int E = 0;
    public MMSightCameraGLSurfaceView A;
    public final Point B;
    public int C;
    public float D;

    /* renamed from: h */
    public final int f392100h;

    /* renamed from: i */
    public WindowManager f392101i;

    /* renamed from: m */
    public int f392102m;

    /* renamed from: n */
    public CameraPreviewGLSurfaceView f392103n;

    /* renamed from: o */
    public ei3.b f392104o;

    /* renamed from: p */
    public dn0.j f392105p;

    /* renamed from: q */
    public v63.d f392106q;

    /* renamed from: r */
    public t63.i f392107r;

    /* renamed from: s */
    public t63.j f392108s;

    /* renamed from: t */
    public t63.c f392109t;

    /* renamed from: u */
    public t63.f f392110u;

    /* renamed from: v */
    public t63.e f392111v;

    /* renamed from: w */
    public com.tencent.mm.plugin.api.recordView.i f392112w;

    /* renamed from: x */
    public com.tencent.mm.plugin.api.recordView.m f392113x;

    /* renamed from: y */
    public boolean f392114y;

    /* renamed from: z */
    public boolean f392115z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f392100h = 1;
        this.f392102m = 0;
        this.f392114y = true;
        this.B = new Point(0, 0);
    }

    private final int getScreenRotation() {
        if (this.f392101i == null) {
            Object systemService = a3.f181960a.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.f392101i = (WindowManager) systemService;
        }
        WindowManager windowManager = this.f392101i;
        if (windowManager == null) {
            return 0;
        }
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        Integer numValueOf = defaultDisplay != null ? Integer.valueOf(defaultDisplay.getRotation()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return 0;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return 90;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return 180;
        }
        return (numValueOf != null && numValueOf.intValue() == 3) ? 270 : 0;
    }

    public final int getCameraRotation() {
        dn0.j jVar = this.f392105p;
        if (jVar != null) {
            return jVar.f215043b.d();
        }
        return 90;
    }

    public final Bitmap getCurrentFramePicture() {
        h0 h0Var = new h0();
        dn0.j jVar = this.f392105p;
        kotlin.jvm.internal.o.d(jVar);
        jVar.o(new a(this, h0Var));
        return (Bitmap) h0Var.f292782d;
    }

    public final float getDisplayRatio() {
        return this.D;
    }

    public final Point getDrawSizePoint() {
        return this.B;
    }

    public final int getFlashMode() {
        dn0.j jVar = this.f392105p;
        if (jVar != null) {
            return jVar.f215043b.getFlashMode();
        }
        return 0;
    }

    public final Point getPictureSize() {
        ei3.b bVar = this.f392104o;
        return new Point(0, 0);
    }

    public final Point getPreviewSize() {
        Point pointW;
        dn0.j jVar = this.f392105p;
        return (jVar == null || (pointW = jVar.f215043b.w(false)) == null) ? new Point() : pointW;
    }

    public final float[] getSupportZoomRatios() {
        dn0.j jVar = this.f392105p;
        if (jVar == null || jVar.f215053l != 0) {
            return null;
        }
        return jVar.f215043b.A();
    }

    public final Point getVideoSize() {
        ei3.b bVar = this.f392104o;
        return new Point(0, 0);
    }

    @Override // ui3.z
    public void l(y status, Bundle bundle) {
        boolean z16;
        t63.f fVar;
        kn0.b bVar;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 0) {
            if (bundle != null) {
                dn0.j jVar = this.f392105p;
                kotlin.jvm.internal.o.d(jVar);
                int i16 = bundle.getInt("PARAM_PREPARE_CAMERA_ZOOM_LOCATION_INT");
                if (jVar.f215053l == 0) {
                    jVar.f215043b.u(i16, 10);
                    return;
                }
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (bundle != null) {
                dn0.j jVar2 = this.f392105p;
                kotlin.jvm.internal.o.d(jVar2);
                jVar2.p(bundle.getBoolean("PARAM_PREPARE_CAMERA_ZOOM_BOOLEAN", true), bundle.getBoolean("PARAM_PREPARE_CAMERA_ZOOM_SCROLL_BOOLEAN", true), bundle.getInt("PARAM_PREPARE_CAMERA_ZOOM_FACTOR_INT"));
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            z16 = bundle != null ? bundle.getBoolean("PARAM_PREPARE_CAMERA_IGNORE_FLIP_CHECK_BOOLEAN", false) : false;
            dn0.j jVar3 = this.f392105p;
            kotlin.jvm.internal.o.d(jVar3);
            jVar3.m(z16);
            z();
            return;
        }
        if (iOrdinal == 4) {
            if (bundle != null) {
                float f16 = bundle.getFloat("PARAM_POINT_X");
                float f17 = bundle.getFloat("PARAM_POINT_Y");
                dn0.j jVar4 = this.f392105p;
                kotlin.jvm.internal.o.d(jVar4);
                CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView = this.f392103n;
                kotlin.jvm.internal.o.d(cameraPreviewGLSurfaceView);
                int width = cameraPreviewGLSurfaceView.getWidth();
                CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView2 = this.f392103n;
                kotlin.jvm.internal.o.d(cameraPreviewGLSurfaceView2);
                jVar4.c(f16, f17, width, cameraPreviewGLSurfaceView2.getHeight(), 400L);
                return;
            }
            return;
        }
        if (iOrdinal == 5) {
            boolean z17 = bundle != null ? bundle.getBoolean("PARAM_RECORD_RESULT_MIRROR_BOOLEAN", true) : true;
            z16 = bundle != null ? bundle.getBoolean("PARAM_RECORD_MUTED_BOOLEAN", false) : false;
            dn0.j jVar5 = this.f392105p;
            if (jVar5 != null) {
                jVar5.f215060s = z17;
            }
            if (jVar5 != null && (bVar = jVar5.f215044c) != null) {
                bVar.setMute(z16);
            }
            dn0.j jVar6 = this.f392105p;
            kotlin.jvm.internal.o.d(jVar6);
            v63.d dVar = this.f392106q;
            kotlin.jvm.internal.o.d(dVar);
            boolean zC = dVar.c();
            v63.d dVar2 = this.f392106q;
            kotlin.jvm.internal.o.d(dVar2);
            if (jVar6.j(zC, dVar2.a()) || (fVar = this.f392110u) == null) {
                return;
            }
            fVar.a();
            return;
        }
        if (iOrdinal != 6) {
            if (iOrdinal != 15) {
                return;
            }
            dn0.j jVar7 = this.f392105p;
            kotlin.jvm.internal.o.d(jVar7);
            jVar7.f215043b.s(this.f392115z);
            dn0.j jVar8 = this.f392105p;
            kotlin.jvm.internal.o.d(jVar8);
            jVar8.o(new j(this));
            return;
        }
        dn0.j jVar9 = this.f392105p;
        kotlin.jvm.internal.o.d(jVar9);
        if (jVar9.l(new k(this))) {
            return;
        }
        t63.j jVar10 = this.f392108s;
        if (jVar10 != null) {
            jVar10.a(true);
        }
        dn0.j jVar11 = this.f392105p;
        if (jVar11 != null) {
            jVar11.e();
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.AppBrandCameraPluginLayout", "onPause", null);
        dn0.j jVar = this.f392105p;
        kotlin.jvm.internal.o.d(jVar);
        jVar.k();
        v63.d dVar = this.f392106q;
        kotlin.jvm.internal.o.d(dVar);
        dVar.disable();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        super.onResume();
        v63.d dVar = this.f392106q;
        kotlin.jvm.internal.o.d(dVar);
        dVar.enable();
        dn0.j jVar = this.f392105p;
        if (jVar != null) {
            f fVar = new f(this);
            wm0.o oVar = jVar.f215043b;
            ((wm0.b) oVar).f393508j = true;
            oVar.i(new dn0.a(fVar));
        }
        dn0.j jVar2 = this.f392105p;
        kotlin.jvm.internal.o.d(jVar2);
        dn0.j.i(jVar2, this.f392114y, null, new g(this), 2, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView = this.f392103n;
        if (cameraPreviewGLSurfaceView != null) {
            cameraPreviewGLSurfaceView.setOnTouchListener(null);
        }
        CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView2 = this.f392103n;
        if (cameraPreviewGLSurfaceView2 != null) {
            cameraPreviewGLSurfaceView2.release();
        }
        this.f392103n = null;
        dn0.j jVar = this.f392105p;
        if (jVar != null) {
            jVar.d();
        }
        this.f392105p = null;
        v63.d dVar = this.f392106q;
        if (dVar != null) {
            dVar.f379358g = null;
        }
        if (dVar != null) {
            dVar.disable();
        }
        this.f392106q = null;
        this.f392104o = null;
    }

    public final void setDisplayRatio(float f16) {
        this.D = f16;
    }

    public final void setFlashMode(int i16) {
        dn0.j jVar = this.f392105p;
        if (jVar != null) {
            jVar.f215043b.setFlashMode(i16);
        }
    }

    public final void setForceZoomTargetRatio(float f16) {
        dn0.j jVar = this.f392105p;
        if (jVar == null || jVar.f215053l != 0) {
            return;
        }
        jVar.f215043b.m(f16);
    }

    public final void setFrameDataCallback(t63.c cVar) {
        this.f392109t = cVar;
    }

    public final void setInitDoneCallback(t63.e eVar) {
        this.f392111v = eVar;
    }

    public final void setInitErrorCallback(t63.f fVar) {
        this.f392110u = fVar;
    }

    public final void setPreviewMode(int i16) {
        this.f392102m = i16;
    }

    public final void setRGBSizeLimit(int i16) {
        this.C = i16;
    }

    public final void setRecordCallback(t63.j jVar) {
        this.f392108s = jVar;
    }

    public final void setTouchListener(com.tencent.mm.plugin.api.recordView.h callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.plugin.api.recordView.i iVar = new com.tencent.mm.plugin.api.recordView.i();
        this.f392112w = iVar;
        iVar.f70416g = callback;
    }

    public final void setUseBackCamera(boolean z16) {
        this.f392114y = z16;
    }

    public final boolean y(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        if (this.f392113x != null) {
            int screenRotation = getScreenRotation();
            com.tencent.mm.plugin.api.recordView.m mVar = this.f392113x;
            if (mVar != null && (mVar.f70432j || mVar.f70425c != null)) {
                com.tencent.mm.plugin.api.recordView.k kVar = new com.tencent.mm.plugin.api.recordView.k(mVar, bArr, screenRotation);
                if (mVar.f70423a.isAlive()) {
                    mVar.f70424b.post(kVar);
                }
            }
        }
        if (this.f392109t == null) {
            return true;
        }
        Point previewSize = getPreviewSize();
        t63.c cVar = this.f392109t;
        if (cVar == null) {
            return true;
        }
        cVar.a(bArr, previewSize.x, previewSize.y);
        return true;
    }

    public final void z() {
        Point previewSize = getPreviewSize();
        Point point = this.B;
        int i16 = this.C;
        point.y = i16;
        point.x = (previewSize.x * i16) / previewSize.y;
        if (getScreenRotation() == 0 || getScreenRotation() == 180) {
            int i17 = point.y;
            point.y = point.x;
            point.x = i17;
        }
        com.tencent.mm.plugin.api.recordView.m mVar = this.f392113x;
        if (mVar != null) {
            int i18 = previewSize.x;
            int i19 = previewSize.y;
            dn0.j jVar = this.f392105p;
            int iD = jVar != null ? jVar.f215043b.d() : 0;
            int i26 = point.x;
            int i27 = point.y;
            m2.j("MicroMsg.YUVDateRenderToRBGBufferThread", "setFrameInfo, width: %s, height: %s, rotate: %s ,targetWidth:%d ,targetHeight:%d , this: %s ", Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(iD), Integer.valueOf(i26), Integer.valueOf(i27), mVar);
            if (i18 != mVar.f70427e || i19 != mVar.f70428f || iD != mVar.f70429g) {
                mVar.f70427e = i18;
                mVar.f70428f = i19;
                mVar.f70429g = iD;
            }
            mVar.f70430h = i26;
            mVar.f70431i = i27;
        }
    }
}
