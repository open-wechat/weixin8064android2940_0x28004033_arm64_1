package t32;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dz0.w6;
import nt0.kc;
import pp2.f5;
import v52.p3;

/* loaded from: classes9.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f360528d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(r1 r1Var) {
        super(0);
        this.f360528d = r1Var;
    }

    @Override // di5.a
    public Object invoke() {
        e10.o oVar = (e10.o) bv4.n0.c(e10.o.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((d10.i) oVar).getClass();
        boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(context);
        Boolean boolValueOf = Boolean.valueOf(ho.b.r());
        Boolean boolValueOf2 = Boolean.valueOf(ho.b.p());
        r1 r1Var = this.f360528d;
        m2.j("Finder.GlobalPushNewXmlConsumer", "[onAppForeground] %s %s %s %s", boolValueOf, boolValueOf2, Boolean.valueOf(r1Var.n()), Boolean.valueOf(zYa));
        rg0.j1.u().d().x(y2.USERINFO_FINDER_APP_PUSH_REPORT_ENABLE_TIME_LONG, Long.valueOf(kc.c()));
        boolean zA = ((w6) bv4.n0.c(w6.class)).ke().A();
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        p3 p3Var = p3.f378610a;
        boolean zG = p3Var.g();
        boolean z16 = !r1.a(r1Var, 70368744177664L);
        boolean z17 = !r1.a(r1Var, 9007199254740992L);
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        boolean zF = p3Var.f();
        boolean zH = ((w6) bv4.n0.c(w6.class)).ke().H();
        boolean z18 = !r1.a(r1Var, 34359738368L);
        boolean zXg = ((w6) ((f5) bv4.n0.c(f5.class))).xg();
        boolean zF0 = ((w6) bv4.n0.c(w6.class)).ke().f0();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[8];
        objArr[0] = Long.valueOf(System.currentTimeMillis());
        objArr[1] = Integer.valueOf(!ho.b.r() ? 1 : 0);
        objArr[2] = Integer.valueOf(!ho.b.p() ? 1 : 0);
        objArr[3] = Integer.valueOf(!r1Var.n() ? 1 : 0);
        objArr[4] = Integer.valueOf((z18 && zXg && zF0) ? 0 : 1);
        Object obj = "";
        objArr[5] = (z17 && zF && zH) ? 0 : z17 ? 1 : "";
        if (!zF && zA && zG && z16) {
            obj = 0;
        } else if (!zF && zG) {
            obj = 1;
        }
        objArr[6] = obj;
        objArr[7] = Integer.valueOf(!zYa ? 1 : 0);
        g0Var.c(23497, objArr);
        return oh5.f0.f319900a;
    }
}
