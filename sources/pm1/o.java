package pm1;

import com.tencent.mm.plugin.card.sharecard.ui.ShareCardListUI;
import com.tencent.mm.plugin.report.service.c1;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ShareCardListUI f328772d;

    public o(ShareCardListUI shareCardListUI) {
        this.f328772d = shareCardListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ShareCardListUI.U;
        ShareCardListUI shareCardListUI = this.f328772d;
        shareCardListUI.N6();
        if (shareCardListUI.f89271r == null) {
            shareCardListUI.N6();
        }
        ru0.e eVar = shareCardListUI.f89271r;
        if (eVar != null) {
            ((ru0.p) eVar).i(shareCardListUI.f89275v, true);
            c1.e(22, 10);
        }
        shareCardListUI.Q = true;
    }
}
