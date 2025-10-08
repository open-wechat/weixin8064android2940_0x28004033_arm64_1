package pm1;

import android.view.View;
import android.widget.BaseAdapter;
import com.tencent.mm.plugin.card.sharecard.ui.ShareCardListUI;
import com.tencent.mm.plugin.report.service.g0;
import gm1.t0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareCardListUI f328773d;

    public p(ShareCardListUI shareCardListUI) {
        this.f328773d = shareCardListUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/sharecard/ui/ShareCardListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ShareCardListUI shareCardListUI = this.f328773d;
        nm1.f fVar = shareCardListUI.A;
        if (nm1.f.b() && nm1.f.c()) {
            shareCardListUI.L = 2;
        } else if (nm1.f.c()) {
            shareCardListUI.L = 3;
        }
        g0.INSTANCE.c(11582, "OperChangeOtherCity ", 0, 0, "", "", "");
        t0.ga().b("key_share_card_show_type", Integer.valueOf(shareCardListUI.L));
        BaseAdapter baseAdapter = shareCardListUI.f89262f;
        if (baseAdapter instanceof k) {
            k kVar = (k) baseAdapter;
            kVar.f328756q = shareCardListUI.L;
            kVar.f();
        }
        shareCardListUI.f89353y.a();
        shareCardListUI.A.getClass();
        nm1.f.f312734c = true;
        ie0.a.h(this, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
