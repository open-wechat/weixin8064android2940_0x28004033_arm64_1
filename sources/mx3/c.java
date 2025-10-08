package mx3;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public class c extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f307516a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar, Looper looper) {
        super(looper);
        this.f307516a = kVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$2");
        if (message.what == 10008) {
            m2.s("MicroMsg.AdDownloadApkMgr", "unregister package receiver", null);
            try {
                Context context = a3.f181960a;
                k kVar = this.f307516a;
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
                e eVar = kVar.f307582a;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
                context.unregisterReceiver(eVar);
            } catch (Exception e16) {
                m2.e("MicroMsg.AdDownloadApkMgr", "unregister package receiver, exp=" + e16.toString(), null);
            }
            k kVar2 = this.f307516a;
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
            kVar2.f307583b = false;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr$2");
    }
}
