package rd1;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public final class p implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f344433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f344434e;

    public p(boolean z16, q qVar) {
        this.f344433d = z16;
        this.f344434e = qVar;
    }

    @Override // wt0.u
    public void b() {
        this.f344434e.getMOnViewCreated().invoke(null);
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "AppBrandTradeOptionView";
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        boolean z16 = this.f344433d;
        q qVar = this.f344434e;
        if (z16) {
            qVar.setMDmBitmap(bitmap);
        } else {
            qVar.setMLmBitmap(bitmap);
        }
        qVar.b(qVar.getMStyleColor());
        if (qVar.getMDmBitmap() != null) {
            if (qVar.getMLmBitmap() != null) {
                qVar.getMOnViewCreated().invoke(qVar);
            }
        }
    }
}
