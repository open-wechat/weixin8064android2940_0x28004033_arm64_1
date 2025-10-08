package com.tencent.mm.media.widget.camerarecordview.preview;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import di5.l;
import hn0.c;
import hn0.q;
import in0.d;
import in0.f;
import in0.h;
import kotlin.Metadata;
import qm0.a;
import qm0.b;
import v63.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0007\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/media/widget/camerarecordview/preview/CameraPreviewGLSurfaceView;", "Landroid/opengl/GLSurfaceView;", "Lhn0/q;", "Lkotlin/Function1;", "Llm0/c;", "Loh5/f0;", "frameAvailableListener", "setOnDrawListener", "getPreviewTexture", "Landroid/opengl/EGLContext;", "getEGLContext", "Lv63/o;", "getFrameDataCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "camera-widget-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class CameraPreviewGLSurfaceView extends GLSurfaceView implements q {

    /* renamed from: g */
    public static final /* synthetic */ int f64929g = 0;

    /* renamed from: d */
    public l f64930d;

    /* renamed from: e */
    public d f64931e;

    /* renamed from: f */
    public boolean f64932f;

    public CameraPreviewGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getHolder().addCallback(this);
        try {
            try {
                try {
                    getHolder().setType(2);
                } catch (Exception unused) {
                    getHolder().setType(1);
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            getHolder().setType(0);
        }
        setEGLContextFactory(new b());
        setEGLContextClientVersion(r4.H("mmkv_gl_key").n("support_egl_context_client_version", 3));
        setEGLConfigChooser(new a(5, 6, 5, 0, 0, 0));
        setPreserveEGLContextOnPause(false);
        setRenderer(new c(this));
        setRenderMode(0);
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", "init create CameraPreviewGLSurfaceView", new Object[0]);
    }

    @Override // hn0.q
    public EGLContext getEGLContext() {
        d dVar = this.f64931e;
        if (dVar != null) {
            return dVar.f271218d;
        }
        return null;
    }

    @Override // hn0.q
    public o getFrameDataCallback() {
        d dVar = this.f64931e;
        if (dVar != null) {
            return dVar.a();
        }
        return null;
    }

    @Override // hn0.q
    public lm0.c getPreviewTexture() {
        d dVar = this.f64931e;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    @Override // hn0.q
    public void l(l lVar) {
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", "tryCameraPreview  canPreview:" + this.f64932f, new Object[0]);
        if (!this.f64932f) {
            this.f64930d = lVar;
            return;
        }
        StringBuilder sb6 = new StringBuilder("callback.invoke  ");
        d dVar = this.f64931e;
        sb6.append(dVar != null ? dVar.b() : null);
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", sb6.toString(), new Object[0]);
        if (lVar != null) {
            d dVar2 = this.f64931e;
            lVar.invoke(dVar2 != null ? dVar2.b() : null);
        }
    }

    @Override // hn0.q
    public void n() {
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", "tryStopCameraPreview", new Object[0]);
        this.f64930d = null;
    }

    @Override // hn0.q
    public void p(wm0.c cameraConfig) {
        kotlin.jvm.internal.o.g(cameraConfig, "cameraConfig");
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", "updateCameraConfig:" + cameraConfig, new Object[0]);
        d dVar = this.f64931e;
        if (dVar != null) {
            dVar.j(cameraConfig);
        }
    }

    @Override // hn0.q
    public void release() {
        getHolder().removeCallback(this);
        d dVar = this.f64931e;
        if (dVar != null) {
            d.h(dVar, false, false, 3, null);
        }
        this.f64932f = false;
    }

    @Override // hn0.q
    public void setOnDrawListener(l lVar) {
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", "setOnDrawListener", new Object[0]);
        d dVar = this.f64931e;
        if (dVar != null) {
            dVar.f271219e = lVar;
        }
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("MicroMsg.CameraPreviewGLSurfaceView", "surfaceChanged:" + holder.getSurface() + ", format:" + i16 + ", w:" + i17 + ", h:" + i18, null);
        super.surfaceChanged(holder, i16, i17, i18);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("MicroMsg.CameraPreviewGLSurfaceView", "surfaceCreated: " + holder.getSurface(), null);
        super.surfaceCreated(holder);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("MicroMsg.CameraPreviewGLSurfaceView", "surfaceDestroyed: " + holder.getSurface(), null);
        d dVar = this.f64931e;
        if (dVar != null) {
            d.h(dVar, false, true, 1, null);
        }
        this.f64932f = false;
        super.surfaceDestroyed(holder);
    }

    @Override // hn0.r
    public void t(final di5.a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        queueEvent(new Runnable(r16) { // from class: hn0.d

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f263387d;

            {
                kotlin.jvm.internal.o.g(r16, "function");
                this.f263387d = r16;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f263387d.invoke();
            }
        });
    }

    @Override // hn0.q
    public void u(pm0.c renderer, boolean z16) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", "setPreviewRenderer cpuCrop:" + z16 + ", previewController:" + this.f64931e, new Object[0]);
        d dVar = this.f64931e;
        if (dVar != null) {
            d.h(dVar, false, true, 1, null);
        }
        d fVar = z16 ? new f(this) : new h(this);
        this.f64931e = fVar;
        fVar.i(renderer);
    }

    @Override // hn0.q
    public void z() {
        pm0.c cVar;
        d dVar = this.f64931e;
        if (dVar == null || (cVar = dVar.f271217c) == null) {
            return;
        }
        cVar.f328719k = true;
    }
}
