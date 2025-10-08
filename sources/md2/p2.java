package md2;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes.dex */
public final class p2 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f304153a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f304154b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f304155c;

    public p2(di5.l lVar, di5.l lVar2, String str) {
        this.f304153a = lVar;
        this.f304154b = lVar2;
        this.f304155c = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (this.f304153a != null) {
            qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
            kotlin.jvm.internal.o.d(bitmap);
            m2 m2Var = new m2(this.f304153a, this.f304155c);
            ((s74.m0) tVar).getClass();
            ((rd5.t0) rd5.t0.f344539d).g(new s74.q(bitmap, m2Var));
        }
        if (this.f304154b != null) {
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).Na(this.f304155c, new View(com.tencent.mm.sdk.platformtools.a3.f181960a), bitmap, new o2(this.f304155c, this.f304154b));
        }
    }
}
