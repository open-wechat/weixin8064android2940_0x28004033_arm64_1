package on0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class i implements c {

    /* renamed from: a, reason: collision with root package name */
    public rj.l f321080a;

    /* renamed from: b, reason: collision with root package name */
    public final a f321081b;

    /* renamed from: c, reason: collision with root package name */
    public final rj.h f321082c;

    /* renamed from: d, reason: collision with root package name */
    public final rj.i f321083d;

    public i(a aVar, rj.h hVar, rj.i iVar) {
        this.f321081b = null;
        this.f321081b = aVar;
        this.f321082c = hVar;
        this.f321083d = iVar;
        this.f321080a = new rj.l(aVar.f321070a, new g(this), new h(this));
    }

    public void a(double d16) {
        double d17 = d16 + 1.0d;
        m2.j("MicroMsg.UsageLruMap", "growMaxSize %s and old %s  result %s", Double.valueOf(d16), Integer.valueOf(this.f321081b.f321070a), Integer.valueOf((int) (r1.f321070a * d17)));
        this.f321080a.s((int) (r1.f321070a * d17));
    }

    public abstract Object b(Object obj, Object obj2);
}
