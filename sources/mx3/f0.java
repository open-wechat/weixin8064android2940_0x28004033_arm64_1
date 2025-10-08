package mx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class f0 extends o {

    /* renamed from: f, reason: collision with root package name */
    public final e0 f307526f;

    /* renamed from: g, reason: collision with root package name */
    public final String f307527g;

    public f0(String str, String str2, boolean z16, int i16, int i17, e0 e0Var) {
        this.f307606a = str;
        this.f307607b = str2;
        this.f307527g = str2 + "_tmp";
        this.f307608c = z16;
        this.f307609d = i16;
        this.f307610e = i17;
        this.f307526f = e0Var;
        m2.j("MicroMsg.AdLandingPageDownloadSmallFileTask", "add downloadTask, url=" + str, null);
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
        int i16 = this.f307609d;
        if (i16 == 41) {
            SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
            return 1;
        }
        if (i16 == 133) {
            SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
            return 1;
        }
        if (i16 == 1000000001) {
            SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
            return 1;
        }
        if (i16 == 44) {
            SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
            return 1;
        }
        if (i16 == 45) {
            SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
            return 1;
        }
        if (i16 == 61) {
            SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
            return 2;
        }
        if (i16 != 62) {
            SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
            return 0;
        }
        SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
        return 3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(5:145|13|175|14|15)|(7:163|17|173|18|22|110|111)(14:26|169|27|28|153|29|30|183|31|32|167|33|34|(4:187|35|36|(3:143|38|(1:189)(4:51|141|52|53))(10:191|59|(2:181|61)|62|139|63|67|165|68|72)))|147|97|185|98|(2:149|100)|(1:102)|179|103|(1:108)|109|110|111) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:6|(1:8)(1:9)|10|171|11|12|(14:(5:145|13|175|14|15)|(7:163|17|173|18|22|110|111)(14:26|169|27|28|153|29|30|183|31|32|167|33|34|(4:187|35|36|(3:143|38|(1:189)(4:51|141|52|53))(10:191|59|(2:181|61)|62|139|63|67|165|68|72)))|147|97|185|98|(2:149|100)|(1:102)|179|103|(1:108)|109|110|111)|25|92|161|93|94|157|95|96) */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x063a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x063b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadSmallFileTask", r0.getMessage(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0730, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0732, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0733, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0263, code lost:
    
        r15.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0266, code lost:
    
        if (r7 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0268, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x026b, code lost:
    
        r15.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x026e, code lost:
    
        r3.getInputStream().close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0276, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0277, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadSmallFileTask", r0.getMessage(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x027f, code lost:
    
        r3.disconnect();
        r0 = com.tencent.mm.sdk.platformtools.z2.a(r39.f307606a);
        r2 = a();
        r3 = (int) (java.lang.System.currentTimeMillis() - r20);
        r4 = new tv0.x();
        r4.a("20UrlMd5", r0 + ",");
        r4.a("21MediaType", r2 + ",");
        r4.a("22IsPreload", (r39.f307608c ? 1 : 0) + ",");
        r4.a("23CostTime", r3 + ",");
        r4.a("24RetCode", r5 + ",");
        r4.a(r8, r39.f307610e + ",");
        r4.a(r28, r30 + ",");
        r4.a(r22, (r20 / 1000) + ",");
        r0 = new java.lang.StringBuilder(r27);
        r0.append(r4.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadSmallFileTask", r0.toString(), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13572, r4);
        r4 = r18;
        r2 = r19;
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r2);
        r7 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x062f A[Catch: IOException -> 0x0632, TRY_LEAVE, TryCatch #5 {IOException -> 0x0632, blocks: (B:100:0x062a, B:102:0x062f), top: B:149:0x062a }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0744 A[Catch: IOException -> 0x0747, TRY_LEAVE, TryCatch #10 {IOException -> 0x0747, blocks: (B:124:0x073f, B:126:0x0744), top: B:159:0x073f }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x062a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x073f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2112
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.f0.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
        String str = (String) obj;
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
        e0 e0Var = this.f307526f;
        if (str == null) {
            e0Var.b(this.f307607b);
        } else {
            m2.e("MicroMsg.AdLandingPageDownloadSmallFileTask", "onPostExecute, errMsg=" + str + ", url=" + this.f307606a, null);
            e0Var.d();
        }
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageDownloadSmallFileTask");
    }
}
