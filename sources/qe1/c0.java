package qe1;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class c0 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f336014d;

    public c0(d0 d0Var) {
        this.f336014d = d0Var;
    }

    @Override // wt0.u
    public void b() {
        d0 d0Var = this.f336014d;
        d0Var.f336067c.a("Failed to load icon via network", d0Var);
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return this.f336014d.f336065a;
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        d0 d0Var = this.f336014d;
        z zVar = d0Var.f336070f;
        if (zVar != null) {
            zVar.a(bitmap, d0Var);
        }
    }
}
