package f74;

import gf5.nb0;
import gf5.yc0;
import urgen.ur_0025.UR_65C4;

/* loaded from: classes9.dex */
public final class c8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yc0 f226641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nb0 f226642e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x74.e f226643f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k8 f226644g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(yc0 yc0Var, nb0 nb0Var, x74.e eVar, k8 k8Var) {
        super(0);
        this.f226641d = yc0Var;
        this.f226642e = nb0Var;
        this.f226643f = eVar;
        this.f226644g = k8Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = b94.p2.f13487e;
        yc0 tapeItem = this.f226641d;
        kotlin.jvm.internal.o.f(tapeItem, "$tapeItem");
        nb0 context = this.f226642e;
        kotlin.jvm.internal.o.g(context, "context");
        byte[] byteArray = tapeItem.toByteArray();
        byte[] byteArray2 = context.toByteArray();
        kotlin.jvm.internal.o.d(byteArray);
        kotlin.jvm.internal.o.d(byteArray2);
        b94.n2 n2Var = (b94.n2) UR_65C4.UR_64B0(byteArray, byteArray2);
        kotlin.jvm.internal.o.e(n2Var, "null cannot be cast to non-null type com.tencent.mm.plugin.ting.ur.PlayTaskServiceCpp");
        b94.p2 p2Var = (b94.p2) n2Var;
        p2Var.o0(this.f226643f.f421297c);
        this.f226644g.aa(p2Var, 0);
        return oh5.f0.f319900a;
    }
}
