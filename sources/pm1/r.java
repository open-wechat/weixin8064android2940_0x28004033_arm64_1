package pm1;

import com.tencent.mm.plugin.card.sharecard.ui.ShareCardListUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ShareCardListUI f328775d;

    public r(ShareCardListUI shareCardListUI) {
        this.f328775d = shareCardListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ShareCardListUI shareCardListUI = this.f328775d;
        shareCardListUI.S = false;
        if (shareCardListUI.isFinishing()) {
            m2.s("MicroMsg.ShareCardListUI", "Activity is finished!!!", null);
        } else {
            shareCardListUI.g7();
        }
    }
}
