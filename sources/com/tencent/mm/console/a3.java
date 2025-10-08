package com.tencent.mm.console;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.Locale;

/* loaded from: classes11.dex */
public class a3 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        fl0.o4 o4Var = com.tencent.mm.feature.performance.w1.f63808g;
        if (o4Var == null) {
            throw new IllegalStateException("ShellPowerProfiler has not been started!");
        }
        o4Var.a();
        fl0.o4 o4Var2 = com.tencent.mm.feature.performance.w1.f63808g;
        nh.w0 w0Var = o4Var2.f231134c;
        kotlin.jvm.internal.o.d(w0Var);
        xg.b bVar = w0Var.f436320l;
        kotlin.jvm.internal.o.d(bVar);
        nh.w0 w0Var2 = o4Var2.f231134c;
        kotlin.jvm.internal.o.d(w0Var2);
        yg.o2 o2VarT = w0Var2.t(bh.g.class);
        if (o2VarT != null) {
            fl0.m4 m4Var = fl0.m4.f231119a;
            fl0.n4 n4Var = new fl0.n4(bVar);
            bh.g gVar = (bh.g) o2VarT.f436476c;
            StringBuilder sb6 = new StringBuilder("estimatePower ");
            StringBuilder sb7 = new StringBuilder();
            nh.w0 w0Var3 = o4Var2.f231134c;
            kotlin.jvm.internal.o.d(w0Var3);
            String str = w0Var3.f436327s;
            kotlin.jvm.internal.o.f(str, "getScope(...)");
            Locale US = Locale.US;
            kotlin.jvm.internal.o.f(US, "US");
            sb7.append(wk5.i0.j(str, US));
            sb7.append('-');
            nh.w0 w0Var4 = o4Var2.f231134c;
            kotlin.jvm.internal.o.d(w0Var4);
            String strZ = w0Var4.z();
            kotlin.jvm.internal.o.f(strZ, "getModuleName(...)");
            sb7.append(wk5.i0.j(strZ, US));
            sb6.append(sb7.toString());
            sb6.append(": ");
            sb6.append((String) m4Var.apply(""));
            sb6.append("cpuPowerAvg=");
            Object objApply = n4Var.apply(gVar.f15824g.f436542a);
            kotlin.jvm.internal.o.f(objApply, "apply(...)");
            sb6.append(((Number) objApply).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("wakelocksPowerAvg=");
            Object objApply2 = n4Var.apply(gVar.f15826h.f436542a);
            kotlin.jvm.internal.o.f(objApply2, "apply(...)");
            sb6.append(((Number) objApply2).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("mobilePowerAvg=");
            Object objApply3 = n4Var.apply(gVar.f15828i.f436542a);
            kotlin.jvm.internal.o.f(objApply3, "apply(...)");
            sb6.append(((Number) objApply3).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("wifiPowerAvg=");
            Object objApply4 = n4Var.apply(gVar.f15830j.f436542a);
            kotlin.jvm.internal.o.f(objApply4, "apply(...)");
            sb6.append(((Number) objApply4).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("blueToothPowerAvg=");
            Object objApply5 = n4Var.apply(gVar.f15832k.f436542a);
            kotlin.jvm.internal.o.f(objApply5, "apply(...)");
            sb6.append(((Number) objApply5).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("gpsPowerAvg=");
            Object objApply6 = n4Var.apply(gVar.f15834l.f436542a);
            kotlin.jvm.internal.o.f(objApply6, "apply(...)");
            sb6.append(((Number) objApply6).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("sensorsPowerAvg=");
            Object objApply7 = n4Var.apply(gVar.f15836m.f436542a);
            kotlin.jvm.internal.o.f(objApply7, "apply(...)");
            sb6.append(((Number) objApply7).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("cameraPowerAvg=");
            Object objApply8 = n4Var.apply(gVar.f15838n.f436542a);
            kotlin.jvm.internal.o.f(objApply8, "apply(...)");
            sb6.append(((Number) objApply8).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("flashLightPowerAvg=");
            Object objApply9 = n4Var.apply(gVar.f15840o.f436542a);
            kotlin.jvm.internal.o.f(objApply9, "apply(...)");
            sb6.append(((Number) objApply9).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("audioPowerAvg=");
            Object objApply10 = n4Var.apply(gVar.f15842p.f436542a);
            kotlin.jvm.internal.o.f(objApply10, "apply(...)");
            sb6.append(((Number) objApply10).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("videoPowerAvg=");
            Object objApply11 = n4Var.apply(gVar.f15844q.f436542a);
            kotlin.jvm.internal.o.f(objApply11, "apply(...)");
            sb6.append(((Number) objApply11).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("screenPowerAvg=");
            Object objApply12 = n4Var.apply(gVar.f15846r.f436542a);
            kotlin.jvm.internal.o.f(objApply12, "apply(...)");
            sb6.append(((Number) objApply12).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("systemServicePowerAvg=");
            Object objApply13 = n4Var.apply(gVar.f15848s.f436542a);
            kotlin.jvm.internal.o.f(objApply13, "apply(...)");
            sb6.append(((Number) objApply13).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("idlePowerAvg=");
            Object objApply14 = n4Var.apply(gVar.f15850t.f436542a);
            kotlin.jvm.internal.o.f(objApply14, "apply(...)");
            sb6.append(((Number) objApply14).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("totalPowerAvg=");
            Object objApply15 = n4Var.apply(Double.valueOf(gVar.d()));
            kotlin.jvm.internal.o.f(objApply15, "apply(...)");
            sb6.append(((Number) objApply15).doubleValue());
            sb6.append((String) m4Var.apply(","));
            sb6.append("capacity=");
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            sb6.append(dh.m.f(context));
            sb6.append("");
            com.tencent.mm.sdk.platformtools.m2.j("ShellPowerProfiler", sb6.toString(), null);
        }
    }
}
