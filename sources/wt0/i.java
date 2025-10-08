package wt0;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class i implements u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f417029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f417030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f417031f;

    public i(b bVar, String str, t tVar) {
        this.f417031f = bVar;
        this.f417029d = str;
        this.f417030e = tVar;
    }

    @Override // wt0.u
    public void b() {
        t tVar = this.f417030e;
        if (tVar != null) {
            tVar.a(null);
        }
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "BytesLoadTarget";
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        zc1.k0.a().postToWorker(new h(this));
    }
}
