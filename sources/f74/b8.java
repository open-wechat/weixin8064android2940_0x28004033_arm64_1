package f74;

import urgen.ur_0025.UR_65C4;

/* loaded from: classes9.dex */
public final class b8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f226626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x74.e f226627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k8 f226628f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(String str, x74.e eVar, k8 k8Var) {
        super(0);
        this.f226626d = str;
        this.f226627e = eVar;
        this.f226628f = k8Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = b94.p2.f13487e;
        String str = this.f226626d;
        b94.n2 n2Var = (b94.n2) UR_65C4.UR_C306(new String[]{str});
        kotlin.jvm.internal.o.e(n2Var, "null cannot be cast to non-null type com.tencent.mm.plugin.ting.ur.PlayTaskServiceCpp");
        b94.p2 p2Var = (b94.p2) n2Var;
        x74.e eVar = this.f226627e;
        p2Var.o0(eVar.f421297c);
        eVar.f421313s.f421324g = str;
        x74.l.r(eVar, false, null, null, 12, null);
        this.f226628f.aa(p2Var, 0);
        return oh5.f0.f319900a;
    }
}
