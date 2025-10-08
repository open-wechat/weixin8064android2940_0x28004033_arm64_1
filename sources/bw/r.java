package bw;

import com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;

/* loaded from: classes6.dex */
public final class r extends o1 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1 f18524e;

    public r(j1 j1Var) {
        this.f18524e = j1Var;
    }

    @Override // bw.p1
    public void Yf(String filePath, long j16) {
        String str;
        kotlin.jvm.internal.o.g(filePath, "filePath");
        u41.f fVar = (u41.f) this.f18524e;
        fVar.getClass();
        if (!w6.k(filePath)) {
            m2.e("MicroMsg.JsApiGenRedPackageCover", "[-] file: '" + filePath + "' does not exist.", null);
            JsApiGenRedPackageCover.H(fVar.f369864a, fVar.f369865b, fVar.f369866c, JsApiGenRedPackageCover.f75747h, null, 8, null);
            return;
        }
        m2.j("MicroMsg.JsApiGenRedPackageCover", "[+] ok, received valid file: '" + filePath + '\'', null);
        JsApiGenRedPackageCover jsApiGenRedPackageCover = fVar.f369864a;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = fVar.f369865b;
        String strD = JsApiGenRedPackageCover.D(jsApiGenRedPackageCover, lVar, filePath);
        if (strD == null) {
            return;
        }
        oh5.l[] lVarArr = new oh5.l[2];
        lVarArr[0] = new oh5.l(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, strD);
        if (j16 == 0) {
            str = "0";
        } else if (j16 > 0) {
            str = Long.toString(j16, 10);
        } else {
            char[] cArr = new char[64];
            long j17 = (j16 >>> 1) / 5;
            long j18 = 10;
            int i16 = 63;
            cArr[63] = Character.forDigit((int) (j16 - (j17 * j18)), 10);
            for (long j19 = 0; j17 > j19; j19 = 0) {
                i16--;
                cArr[i16] = Character.forDigit((int) (j17 % j18), 10);
                j17 /= j18;
            }
            str = new String(cArr, i16, 64 - i16);
        }
        lVarArr[1] = new oh5.l("msgid", str);
        JsApiGenRedPackageCover.E(jsApiGenRedPackageCover, lVar, fVar.f369866c, ph5.c1.j(lVarArr));
    }

    @Override // bw.p1
    public void onCancel() {
        u41.f fVar = (u41.f) this.f18524e;
        fVar.getClass();
        m2.j("MicroMsg.JsApiGenRedPackageCover", "[+] user close chatbot chatting ui without clicking deeplink.", null);
        JsApiGenRedPackageCover.H(fVar.f369864a, fVar.f369865b, fVar.f369866c, JsApiGenRedPackageCover.f75748i, null, 8, null);
    }
}
