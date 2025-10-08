package c92;

import android.graphics.Canvas;
import android.os.Build;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f implements c, SurfaceHolder.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final SurfaceHolder f21036d;

    /* renamed from: e, reason: collision with root package name */
    public final SurfaceView f21037e;

    /* renamed from: f, reason: collision with root package name */
    public b f21038f;

    public f(SurfaceView surfaceView) {
        o.g(surfaceView, "surfaceView");
        this.f21037e = surfaceView;
        SurfaceHolder holder = surfaceView.getHolder();
        this.f21036d = holder;
        if (holder != null) {
            holder.addCallback(this);
        }
        if (holder != null) {
            holder.setFormat(-2);
        }
    }

    @Override // c92.c
    public void a(b bVar) {
        this.f21038f = bVar;
    }

    @Override // c92.c
    public Canvas lockCanvas() {
        int i16 = Build.VERSION.SDK_INT;
        SurfaceHolder surfaceHolder = this.f21036d;
        if (i16 >= 26) {
            if (surfaceHolder != null) {
                return surfaceHolder.lockHardwareCanvas();
            }
            return null;
        }
        if (surfaceHolder != null) {
            return surfaceHolder.lockCanvas();
        }
        return null;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        o.g(holder, "holder");
        b bVar = this.f21038f;
        if (bVar != null) {
            m2.j(((KtvRenderLayoutView) bVar).f105791d, "onViewChanged", null);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        o.g(holder, "holder");
        b bVar = this.f21038f;
        if (bVar != null) {
            KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) bVar;
            m2.j(ktvRenderLayoutView.f105791d, "onViewCreated", null);
            e92.e eVar = ktvRenderLayoutView.f105793f;
            if (eVar != null) {
                eVar.d();
            } else {
                o.o("drawerLooper");
                throw null;
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        o.g(holder, "holder");
        b bVar = this.f21038f;
        if (bVar != null) {
            KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) bVar;
            e92.e eVar = ktvRenderLayoutView.f105793f;
            if (eVar == null) {
                o.o("drawerLooper");
                throw null;
            }
            eVar.a();
            m2.j(ktvRenderLayoutView.f105791d, "onViewDestroyed", null);
        }
    }

    @Override // c92.c
    public void unlockCanvasAndPost(Canvas canvas) {
        SurfaceHolder surfaceHolder = this.f21036d;
        if (surfaceHolder != null) {
            surfaceHolder.unlockCanvasAndPost(canvas);
        }
    }
}
