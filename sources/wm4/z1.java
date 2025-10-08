package wm4;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w0 f393979d;

    /* renamed from: e */
    public final /* synthetic */ d2 f393980e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(w0 w0Var, d2 d2Var) {
        super(0);
        this.f393979d = w0Var;
        this.f393980e = d2Var;
    }

    @Override // di5.a
    public Object invoke() {
        long jD;
        StringBuilder sb6 = new StringBuilder("#oldWayAppend begin ");
        w0 w0Var = this.f393979d;
        sb6.append(w0Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", sb6.toString(), null);
        d2 d2Var = this.f393980e;
        if (!d2Var.f393727b) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "This effect is not attached!", null);
        }
        if (d2Var.f393727b) {
            Iterator it = d2Var.f393731f.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                s1 s1Var = (s1) next;
                if (System.currentTimeMillis() - s1Var.f393927f > 8000) {
                    StringBuilder sb7 = new StringBuilder("#sdkResponseTimeoutCheck ptr=");
                    long j16 = s1Var.f393922a;
                    sb7.append(j16);
                    sb7.append(" lastmod=");
                    sb7.append(s1Var.f393927f);
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLivePkGiftEffect", sb7.toString(), null);
                    lc0.y yVar = d2Var.f393728c;
                    if (yVar != null) {
                        ((k4) yVar).u(j16);
                    }
                    it.remove();
                }
            }
            lc0.y yVar2 = d2Var.f393728c;
            if (yVar2 != null) {
                jD = ((k4) yVar2).d(w0Var.f393957b + "/Lua");
            } else {
                jD = -1;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#oldWayAppend " + w0Var.f393956a + ' ' + w0Var.f393957b + " new gl_ptr is:" + jD, null);
            if (jD != -1) {
                d2Var.e(100L, new y1(d2Var, jD, w0Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
