package wm4;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w0 f393966d;

    /* renamed from: e */
    public final /* synthetic */ d2 f393967e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(w0 w0Var, d2 d2Var) {
        super(0);
        this.f393966d = w0Var;
        this.f393967e = d2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        long jD;
        StringBuilder sb6 = new StringBuilder("#newWayAppend begin ");
        w0 w0Var = this.f393966d;
        sb6.append(w0Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", sb6.toString(), null);
        d2 d2Var = this.f393967e;
        if (!d2Var.f393727b) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "This effect is not attached!", null);
        }
        if (d2Var.f393727b) {
            Iterator it = d2Var.f393731f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((s1) next).f393923b, w0Var.f393956a)) {
                    break;
                }
            }
            s1 s1Var = (s1) next;
            StringBuilder sb7 = new StringBuilder("#newWayAppend same_ptr=");
            sb7.append(s1Var != null ? Long.valueOf(s1Var.f393922a) : null);
            sb7.append(" same_stage=");
            sb7.append(s1Var != null ? Integer.valueOf(s1Var.f393925d) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", sb7.toString(), null);
            if (s1Var == null) {
                lc0.y yVar = d2Var.f393728c;
                if (yVar != null) {
                    jD = ((k4) yVar).d(w0Var.f393957b + "/Lua");
                } else {
                    jD = -1;
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#newWayAppend " + w0Var.f393956a + ' ' + w0Var.f393957b + " new gl_ptr is:" + jD, null);
                if (jD != -1) {
                    d2Var.e(100L, new v1(d2Var, jD, w0Var));
                }
            } else {
                d2Var.e(100L, new w1(d2Var, s1Var, w0Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
