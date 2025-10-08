package hu0;

import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes14.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f265039d;

    public o1(w1 w1Var) {
        this.f265039d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        StringBuilder sb6 = new StringBuilder("checkCrashTask onAppForeground = ");
        w1 w1Var = this.f265039d;
        sb6.append(w1Var.f265155p);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", sb6.toString(), null);
        if (w1Var.f265155p) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : w1Var.f265148f.entrySet()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - ((u1) entry.getValue()).f265116d;
            long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_cdn_callback_tooslow_crash_maxtime, 120000L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "getToolSlowCrashMaxTime:" + jBa, null);
            if (jCurrentTimeMillis > Math.max(120000L, jBa) && ((u1) entry.getValue()).f265117e == -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "tooSlowlist add:" + ((u1) entry.getValue()).f265114b, null);
                arrayList.add((u1) entry.getValue());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        StringBuilder sb7 = new StringBuilder("checkCrashTaskd");
        sb7.append(w1Var.f265155p);
        sb7.append(", ");
        sb7.append(w1Var.f265152m == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", sb7.toString(), null);
        if (w1Var.f265155p) {
            return;
        }
        Thread thread = w1Var.f265152m;
        if (thread != null) {
            for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnTransportService", stackTraceElement.toString(), null);
            }
        }
        v1 v1Var = (v1) arrayList.get(0);
        ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
        errorMsgInfoStruct.f53339e = 1040L;
        errorMsgInfoStruct.p(v1Var.f265114b);
        errorMsgInfoStruct.f53338d = System.currentTimeMillis() - v1Var.f265116d;
        errorMsgInfoStruct.o();
        errorMsgInfoStruct.k();
        StringBuilder sb8 = new StringBuilder("assert(before sleep)");
        sb8.append(w1Var.f265155p);
        sb8.append(", ");
        sb8.append(w1Var.f265152m == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", sb8.toString(), null);
        w1Var.getClass();
        String strJ = qy1.d.g().j("clicfg_cdn_callback_allow_slowcrash", "0", false, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "getIsAllowSlowCrash() sw:%s", strJ);
        if (x8.D0(strJ, "1")) {
            try {
                Thread.sleep(10000L);
            } catch (InterruptedException unused) {
            }
            StringBuilder sb9 = new StringBuilder("assert(after sleep)");
            sb9.append(w1Var.f265155p);
            sb9.append(", ");
            sb9.append(w1Var.f265152m == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", sb9.toString(), null);
            if (w1Var.f265155p) {
                return;
            }
            nh5.a.h("Cdn callback too Slow: " + ((u1) arrayList.get(0)).f265114b);
            throw null;
        }
    }
}
