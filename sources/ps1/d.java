package ps1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClient;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKManager;
import com.tencent.tmassistantsdk.downloadservice.TMAssistantDownloadSDKService;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class d implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f330485d;

    public d(h hVar) {
        this.f330485d = hVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        boolean z16;
        h hVar = this.f330485d;
        HashSet hashSet = hVar.f330499h;
        if (hashSet == null || hashSet.size() == 0) {
            Context context = hVar.f330495d;
            TMAssistantDownloadSDKManager.getInstance(context).releaseDownloadSDKClient("WechatDownloadClient");
            TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient = hVar.f330494c;
            if (tMAssistantDownloadSDKClient != null) {
                tMAssistantDownloadSDKClient.unRegisterDownloadTaskListener(hVar.f330505n);
            }
            hVar.f330494c = null;
            TMAssistantDownloadSDKManager.closeAllService(context);
            try {
                context.stopService(new Intent(context, (Class<?>) TMAssistantDownloadSDKService.class));
            } catch (Exception e16) {
                m2.e("MicroMsg.FileDownloaderImplTMAssistant", "Error occurred when stopping TMAssistant Service: " + e16.toString(), null);
            }
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "TMAssistantSDK Client released", null);
            z16 = true;
        } else {
            m2.j("MicroMsg.FileDownloaderImplTMAssistant", "Still have tasks running", null);
            z16 = false;
        }
        if (!z16) {
            hVar.f330504m.c(240000L, 240000L);
        }
        return true;
    }
}
