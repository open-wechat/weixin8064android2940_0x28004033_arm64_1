package pb0;

import java.util.LinkedList;
import wq4.cj5;
import wq4.dj5;

/* loaded from: classes2.dex */
public final class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f326307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f326308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f326309f;

    public o3(String str, LinkedList linkedList, int i16) {
        this.f326307d = str;
        this.f326308e = linkedList;
        this.f326309f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f326309f;
        String str = this.f326307d;
        try {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66576c = "/cgi-bin/mmpay-bin/sec/mmpayriskappsvr_report_screenshotpage";
            lVar.f66577d = 25487;
            lVar.f66574a = new cj5();
            lVar.f66575b = new dj5();
            lVar.f66588o = 2;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ScreenshotPageRequest");
            cj5 cj5Var = (cj5) fVar;
            cj5Var.f396458e = str;
            LinkedList linkedList = this.f326308e;
            if (linkedList != null && linkedList.size() > 0) {
                cj5Var.f396459f = linkedList;
            }
            cj5Var.f396460g = i16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUtilNewService", "[doReportScreenShotPageCgi] pageType: " + str + ", trans_id_list: " + linkedList + " , error_code: " + i16, null);
            com.tencent.mm.modelbase.c3.d(oVarA, null, false);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletUtilNewService", "[doReportScreenShotPageCgi] failed : " + th6 + ".message", null);
        }
    }
}
