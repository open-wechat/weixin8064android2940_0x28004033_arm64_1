package nt0;

/* loaded from: classes7.dex */
public class j1 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f314278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f314279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f314280f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i1 f314281g;

    public j1(i1 i1Var, String str, String str2, String str3) {
        this.f314281g = i1Var;
        this.f314278d = str;
        this.f314279e = str2;
        this.f314280f = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.e2 e2VarG0;
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        if (f2VarA == null || (e2VarG0 = f2VarA.G0(this.f314278d)) == null) {
            return;
        }
        if (this.f314280f.equals(e2VarG0.I0(this.f314279e))) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("ChatroomDisplayNameCache", "Cache mismatch, clear all", null);
        rj.t tVar = this.f314281g.f314260e;
        synchronized (tVar) {
            tVar.f346450d = 0;
            tVar.f346449c.clear();
        }
        this.f314281g.f314259d.d();
    }
}
