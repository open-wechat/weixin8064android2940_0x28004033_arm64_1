package y62;

import wq4.ov1;
import wq4.rv1;

/* loaded from: classes.dex */
public final class nr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pr f431363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f431364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ov1 f431365f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr(pr prVar, rv1 rv1Var, ov1 ov1Var) {
        super(0);
        this.f431363d = prVar;
        this.f431364e = rv1Var;
        this.f431365f = ov1Var;
    }

    @Override // di5.a
    public Object invoke() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        pr prVar = this.f431363d;
        if (jCurrentTimeMillis - prVar.f431494p < 1000) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveReserveNoticeGuideController", "showBubble: can not double click", null);
        } else {
            prVar.f431494p = System.currentTimeMillis();
            rv1 rv1Var = this.f431364e;
            String string = rv1Var.getString(4);
            if (string == null) {
                string = "";
            }
            prVar.b4(2, string);
            if (rv1Var.getInteger(1) != 0) {
                pr.Y3(prVar, rv1Var, 1);
            } else {
                pr.Y3(prVar, rv1Var, 2);
            }
            kotlinx.coroutines.q2 q2Var = prVar.f431496r;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            kotlinx.coroutines.q2 q2Var2 = prVar.f431497s;
            if (q2Var2 != null && q2Var2.a()) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveReserveNoticeGuideController", "checkDismissAfterReserve: is delaying", null);
            } else {
                Number numberValueOf = Integer.valueOf(this.f431365f.getInteger(3));
                if (!(numberValueOf.intValue() > 0)) {
                    numberValueOf = null;
                }
                if (numberValueOf == null) {
                    numberValueOf = 5000L;
                }
                prVar.f431497s = ld2.u.p(prVar, null, null, new jr(numberValueOf.longValue(), prVar, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
