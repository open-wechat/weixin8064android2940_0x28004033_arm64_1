package ve1;

import com.eclipsesource.mmv8.V8;
import com.eclipsesource.mmv8.V8ScriptEvaluateRequest;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityLibInjectStruct;
import com.tencent.mm.plugin.appbrand.appcache.AbsReader;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import fk.j1;
import fk.j3;
import fk.k1;
import wk5.i0;

/* loaded from: classes8.dex */
public class f implements j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j3 f381249a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f381250b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f381251c;

    public f(c cVar, j3 j3Var, long j16) {
        this.f381251c = cVar;
        this.f381249a = j3Var;
        this.f381250b = j16;
    }

    @Override // fk.j1
    public void a(String str, k1 executeDetails) {
        String str2;
        long j16;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((s) this.f381251c).getClass();
        j3 item = this.f381249a;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(executeDetails, "executeDetails");
        StringBuilder sb6 = new StringBuilder("reportEvaluateResult, filePath:");
        String str3 = item.f230016a;
        sb6.append(str3);
        sb6.append(", startTimeMs:");
        long j17 = this.f381250b;
        sb6.append(j17);
        sb6.append(", endTimeMs:");
        sb6.append(jCurrentTimeMillis);
        sb6.append(", cost:");
        sb6.append(jCurrentTimeMillis - j17);
        String string = sb6.toString();
        WeAppQualityLibInjectStruct weAppQualityLibInjectStruct = null;
        m2.j("MicroMsg.V8WorkerManagerWC", string, null);
        String[] SCRIPTS_LIB_FOR_WORKER = com.tencent.luggage.sdk.jsapi.component.o.f28890n0;
        kotlin.jvm.internal.o.f(SCRIPTS_LIB_FOR_WORKER, "SCRIPTS_LIB_FOR_WORKER");
        int length = SCRIPTS_LIB_FOR_WORKER.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                str2 = null;
                break;
            }
            str2 = SCRIPTS_LIB_FOR_WORKER[i16];
            String str4 = str3 == null ? "" : str3;
            kotlin.jvm.internal.o.d(str2);
            if (i0.l(str4, str2, false)) {
                break;
            } else {
                i16++;
            }
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        String str5 = z.f182616a;
        l lVar = (l) item;
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(lVar.f381266d);
        int length2 = executeDetails.sourceLength;
        if (length2 <= 0) {
            V8ScriptEvaluateRequest v8ScriptEvaluateRequest = lVar.f230017b;
            int i17 = v8ScriptEvaluateRequest.scriptType;
            if (i17 == 1) {
                j16 = v8ScriptEvaluateRequest.scriptFd.length;
            } else if (i17 != 3) {
                j16 = 0;
            } else {
                String str6 = v8ScriptEvaluateRequest.scriptText;
                length2 = (str6 != null ? str6 : "").length();
                j16 = length2;
            }
        } else {
            j16 = length2;
        }
        WeAppQualityLibInjectStruct weAppQualityLibInjectStructH = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.h(lVar.f381267e, k6VarB, null);
        if (weAppQualityLibInjectStructH != null) {
            if ((k6VarB instanceof k6) && (k6VarB.l2(false) instanceof AbsReader)) {
                String strA = ((AbsReader) k6VarB.l2(false)).M1().a();
                boolean z17 = x8.f182599a;
                weAppQualityLibInjectStructH.f59668w = weAppQualityLibInjectStructH.b("expt", strA, true);
            }
            weAppQualityLibInjectStruct = weAppQualityLibInjectStructH;
        }
        if (weAppQualityLibInjectStruct == null) {
            return;
        }
        weAppQualityLibInjectStruct.p(str2);
        weAppQualityLibInjectStruct.f59661p = j16;
        ICommLibReader iCommLibReader = lVar.f381268f;
        kotlin.jvm.internal.o.d(iCommLibReader);
        weAppQualityLibInjectStruct.f59660o = weAppQualityLibInjectStruct.b("libVersion", iCommLibReader.Z0(), true);
        weAppQualityLibInjectStruct.f59662q = 5L;
        weAppQualityLibInjectStruct.f59666u = weAppQualityLibInjectStruct.b("engineVersion", V8.getV8Version(), true);
        weAppQualityLibInjectStruct.k();
    }
}
