package i23;

import com.tencent.mm.plugin.luckymoney.ui.sg;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceTransLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class o implements a {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyVoiceTransLayout f266366a;

    public o(LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout) {
        this.f266366a = luckyMoneyVoiceTransLayout;
    }

    public void a() {
        m2.j("MicroMsg.LuckyMoneyVoiceTransLayout", "onDetectStop, someone doStop or time out", null);
        LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout = this.f266366a;
        luckyMoneyVoiceTransLayout.f138961v.d();
        long j16 = luckyMoneyVoiceTransLayout.f138956q;
        boolean z16 = x8.f182599a;
        luckyMoneyVoiceTransLayout.f138957r = System.currentTimeMillis() - j16;
        if (luckyMoneyVoiceTransLayout.f138957r < 1000) {
            n voiceListener = luckyMoneyVoiceTransLayout.getVoiceListener();
            if (voiceListener != null) {
                ((sg) voiceListener).a(2, luckyMoneyVoiceTransLayout.getCom.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH java.lang.String());
                return;
            }
            return;
        }
        if (w6.k(luckyMoneyVoiceTransLayout.getCom.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH java.lang.String())) {
            n voiceListener2 = luckyMoneyVoiceTransLayout.getVoiceListener();
            if (voiceListener2 != null) {
                ((sg) voiceListener2).a(0, luckyMoneyVoiceTransLayout.getCom.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH java.lang.String());
                return;
            }
            return;
        }
        n voiceListener3 = luckyMoneyVoiceTransLayout.getVoiceListener();
        if (voiceListener3 != null) {
            ((sg) voiceListener3).a(3, luckyMoneyVoiceTransLayout.getCom.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH java.lang.String());
        }
    }
}
