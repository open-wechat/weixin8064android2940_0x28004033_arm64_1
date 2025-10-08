package gl0;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class r1 extends s1 {

    /* renamed from: e */
    public static final r1 f254191e = new r1();

    public r1() {
        super("BackOff", 100, 60000L, 3600000L);
    }

    public void a() throws q1 {
        List<nl.b0> linkedList;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (dh.m.w(context)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "check charging: true", null);
            throw new q1("Charge", "abortByCharging");
        }
        String string = "";
        nl.d0 d0Var = nl.d0.f312535a;
        synchronized (d0Var.a()) {
            linkedList = d0Var.a().isEmpty() ? ph5.p0.f327427d : new LinkedList(d0Var.a());
        }
        for (nl.b0 b0Var : linkedList) {
            if (b0Var.b()) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append(TextUtils.isEmpty(string) ? "" : ",");
                sb6.append(b0Var.a());
                string = sb6.toString();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "check appliers: " + string, null);
        if (string.length() > 0) {
            throw new q1("Apply", "abortByAppliers:".concat(string));
        }
        t0 t0Var = t0.f254212k;
        AccProcLifeStats accProcLifeStatsI = t0Var.i();
        Map<String, Integer> mapA = ph5.t0.a(new kl0.e0(((kl0.k0) ((au0.j0) bv4.n0.c(au0.j0.class))).fa()));
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "collect RunningNetScenes: " + mapA, null);
        String strConcat = !mapA.isEmpty() ? (TextUtils.isEmpty("") ? "" : ",").concat("run") : "";
        accProcLifeStatsI.collectRunningNetScene(mapA);
        AccProcLifeStats accProcLifeStatsI2 = t0Var.i();
        Map<String, Integer> mapA2 = ph5.t0.a(new kl0.f0(((kl0.k0) ((au0.j0) bv4.n0.c(au0.j0.class))).ga()));
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "collect WaitingNetScenes: " + mapA2, null);
        if (!mapA2.isEmpty()) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(strConcat);
            sb7.append(TextUtils.isEmpty(strConcat) ? "" : ",");
            sb7.append("wait");
            strConcat = sb7.toString();
        }
        accProcLifeStatsI2.collectWaitingNetScene(mapA2);
        if (strConcat.length() > 0) {
            throw new q1("Apply", "abortByNetScene:".concat(strConcat));
        }
    }
}
