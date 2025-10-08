package vd4;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* loaded from: classes13.dex */
public final class t0 implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f381127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f381128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f381129f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f381130g;

    public t0(kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2, p1 p1Var, int i16) {
        this.f381127d = h0Var;
        this.f381128e = h0Var2;
        this.f381129f = p1Var;
        this.f381130g = i16;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        x1 x1Var;
        kotlin.jvm.internal.o.g(surface, "surface");
        Object obj = this.f381127d.f292782d;
        int i18 = this.f381130g;
        p1 p1Var = this.f381129f;
        kotlin.jvm.internal.h0 h0Var = this.f381128e;
        if (obj != null) {
            x1 x1Var2 = p1Var.f381093g;
            if (x1Var2 != null) {
                x1Var2.a((q) h0Var.f292782d, i18);
                return;
            }
            return;
        }
        h0Var.f292782d = new q(surface, i16, i17);
        x1 x1Var3 = p1Var.f381093g;
        boolean z16 = false;
        if (x1Var3 != null) {
            Object obj2 = h0Var.f292782d;
            kotlin.jvm.internal.o.d(obj2);
            if (x1Var3.b((q) obj2)) {
                z16 = true;
            }
        }
        if (!z16 || (x1Var = p1Var.f381093g) == null) {
            return;
        }
        x1Var.a((q) h0Var.f292782d, i18);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        x1 x1Var = this.f381129f.f381093g;
        if (x1Var == null) {
            return true;
        }
        x1Var.c((q) this.f381128e.f292782d, this.f381130g);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        q qVar = (q) this.f381128e.f292782d;
        if (qVar != null) {
            qVar.d(0, 0, i16, i17);
        }
        x1 x1Var = this.f381129f.f381093g;
        if (x1Var != null) {
            x1Var.d();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
