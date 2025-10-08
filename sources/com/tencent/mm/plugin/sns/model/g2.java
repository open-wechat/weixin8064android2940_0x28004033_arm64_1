package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class g2 extends f2 {

    /* renamed from: c, reason: collision with root package name */
    public final String f154410c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.memory.r f154411d = null;

    /* renamed from: e, reason: collision with root package name */
    public final int f154412e;

    /* renamed from: f, reason: collision with root package name */
    public final String f154413f;

    /* renamed from: g, reason: collision with root package name */
    public final String f154414g;

    /* renamed from: h, reason: collision with root package name */
    public final List f154415h;

    public g2(String str, String str2, List list) {
        this.f154410c = "";
        ((HashSet) l4.Na().f154506x).add(str);
        this.f154414g = str2;
        this.f154413f = l4.ga();
        this.f154412e = l4.Ra();
        this.f154415h = list;
        this.f154410c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0158, code lost:
    
        r0 = com.tencent.mm.plugin.sns.model.f6.d(r0, r4);
        com.tencent.mm.vfs.w6.v(r0);
        com.tencent.mm.sdk.platformtools.x.z0(pw3.x0.u0(r12, r19.f154412e), 100, android.graphics.Bitmap.CompressFormat.JPEG, r0 + r5, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x017c, code lost:
    
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("makeMutilMedia", "com.tencent.mm.plugin.sns.model.MutiImageLoader");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0180, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0181, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MutiImageLoader", r0, "makeMutilMedia failed: " + r5, new java.lang.Object[0]);
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("makeMutilMedia", "com.tencent.mm.plugin.sns.model.MutiImageLoader");
     */
    @Override // com.tencent.mm.plugin.sns.model.f2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(java.lang.Object[] r20) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.g2.a(java.lang.Object[]):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public ExecutorService b() {
        SnsMethodCalculate.markStartTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.MutiImageLoader");
        ExecutorService executorServiceIa = l4.Ia();
        SnsMethodCalculate.markEndTimeMs("getExecutor", "com.tencent.mm.plugin.sns.model.MutiImageLoader");
        return executorServiceIa;
    }

    @Override // com.tencent.mm.plugin.sns.model.f2
    public void c(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.MutiImageLoader");
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.MutiImageLoader");
        super.c((Boolean) obj);
        HashSet hashSet = (HashSet) l4.Na().f154506x;
        String str = this.f154410c;
        hashSet.remove(str);
        i1 i1VarNa = l4.Na();
        com.tencent.mm.memory.r rVar = this.f154411d;
        i1VarNa.getClass();
        SnsMethodCalculate.markStartTimeMs(com.tencent.mm.plugin.appbrand.jsapi.coverview.m0.NAME, "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1VarNa.t0("", str, rVar);
        SnsMethodCalculate.markEndTimeMs(com.tencent.mm.plugin.appbrand.jsapi.coverview.m0.NAME, "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.MutiImageLoader");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.model.MutiImageLoader");
    }
}
