package lb1;

import wq4.wf6;

/* loaded from: classes8.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f297086d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b2 b2Var) {
        super(1);
        this.f297086d = b2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Long lValueOf;
        wf6 wf6Var = (wf6) obj;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(wf6Var != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberManagerUI", "update %b", objArr);
        b2 b2Var = this.f297086d;
        if (wf6Var != null) {
            l2 l2Var = l2.f297218a;
            j2 j2VarA = l2Var.a(b2Var.f297094b);
            if (j2VarA != null) {
                j2 j2VarA2 = l2Var.a(b2Var.f297094b);
                lValueOf = j2VarA2 != null ? Long.valueOf(j2VarA2.f297190v) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA.f297190v = lValueOf.longValue() + 1;
            }
        } else {
            l2 l2Var2 = l2.f297218a;
            j2 j2VarA3 = l2Var2.a(b2Var.f297094b);
            if (j2VarA3 != null) {
                j2 j2VarA4 = l2Var2.a(b2Var.f297094b);
                lValueOf = j2VarA4 != null ? Long.valueOf(j2VarA4.f297191w) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA3.f297191w = lValueOf.longValue() + 1;
            }
        }
        return oh5.f0.f319900a;
    }
}
