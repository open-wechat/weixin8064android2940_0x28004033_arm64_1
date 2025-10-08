package hp2;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class b implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f264155a;

    public b(e eVar) {
        this.f264155a = eVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new a(this.f264155a, bitmap));
        }
    }
}
