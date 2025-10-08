package bu0;

/* loaded from: classes4.dex */
public final class e extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f17810e;

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f17811d;

    static {
        ht4.e0 e0Var = nt0.v.f314502p;
        f17810e = new String[]{ht4.l0.getCreateSQLs(nt0.v.f314502p, "BizBlockFinderInfo")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ht4.i0 db6) {
        super(db6, nt0.v.f314502p, "BizBlockFinderInfo", gl.v0.f253014g);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = nt0.v.f314502p;
        this.f17811d = db6;
    }

    public final boolean e(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizBlockFinderInfoStorage", "[delete] username: " + str + " unblock", null);
        nt0.v vVar = new nt0.v();
        vVar.field_bizUsername = str;
        return super.delete(vVar, new String[0]);
    }
}
