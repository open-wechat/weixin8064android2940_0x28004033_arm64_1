package cz4;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public final class i0 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xy4.k f207145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yy4.a f207146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f207147f;

    public i0(xy4.k kVar, yy4.a aVar, n0 n0Var) {
        this.f207145d = kVar;
        this.f207146e = aVar;
        this.f207147f = n0Var;
    }

    @Override // wt0.u
    public void b() {
        vu0.a.b().h(this.f207146e.f440580n, ((a) this.f207145d).f207037m, this.f207147f.f207196s);
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "SEARCH#" + zc1.l0.a(this);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        xy4.k kVar = this.f207145d;
        if (bitmap == null || bitmap.isRecycled()) {
            vu0.a.b().h(this.f207146e.f440580n, ((a) kVar).f207037m, this.f207147f.f207196s);
        } else {
            ((a) kVar).f207037m.setImageBitmap(bitmap);
        }
    }
}
