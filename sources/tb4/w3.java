package tb4;

/* loaded from: classes7.dex */
public final class w3 implements qb4.b {

    /* renamed from: a */
    public final /* synthetic */ a4 f363343a;

    public w3(a4 a4Var) {
        this.f363343a = a4Var;
    }

    @Override // qb4.b
    public void a(int i16) {
        a4 a4Var = this.f363343a;
        com.tencent.mm.sdk.platformtools.m2.j(a4Var.f363027g, "onSelected: " + i16, null);
        a4Var.f363036s = i16;
        di5.l lVar = a4Var.f363038u;
        if (lVar != null) {
            ((v3) lVar).invoke(a4Var.f363032o.get(i16));
        }
    }
}
