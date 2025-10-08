package ah;

import yg.c1;

/* loaded from: classes11.dex */
public class j implements zg.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f3228a;

    public j(k kVar) {
        this.f3228a = kVar;
    }

    @Override // zg.b
    public boolean a(c1 c1Var, long j16) {
        k kVar = this.f3228a;
        o oVar = kVar.f3231c;
        oVar.f3240b.post(new n(oVar, c1Var));
        o oVar2 = kVar.f3231c;
        return oVar2.f3243e == null || !oVar2.f3241c.get(kVar.f3230b, false);
    }
}
