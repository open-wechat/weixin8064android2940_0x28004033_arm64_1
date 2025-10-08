package pm1;

import android.widget.AbsListView;
import com.tencent.mm.plugin.card.sharecard.ui.ShareCardListUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ ShareCardListUI f328774d;

    public q(ShareCardListUI shareCardListUI) {
        this.f328774d = shareCardListUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/sharecard/ui/ShareCardListUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            ShareCardListUI shareCardListUI = this.f328774d;
            if (!shareCardListUI.F && shareCardListUI.L != 4) {
                shareCardListUI.d7();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardListUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/sharecard/ui/ShareCardListUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardListUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
