package ww3;

import android.content.res.Resources;
import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.lucky.ui.SnsLuckyMoneyDetailUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public boolean f417788d = false;

    /* renamed from: e */
    public boolean f417789e;

    /* renamed from: f */
    public final /* synthetic */ SnsLuckyMoneyDetailUI f417790f;

    public e(SnsLuckyMoneyDetailUI snsLuckyMoneyDetailUI) {
        this.f417790f = snsLuckyMoneyDetailUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/lucky/ui/SnsLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i18 == 0 || !this.f417788d) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/lucky/ui/SnsLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
            return;
        }
        boolean z16 = true;
        if (i16 <= 0) {
            View childAt = absListView.getChildAt(i16);
            if ((childAt != null ? 0 - childAt.getTop() : 0) <= 100) {
                z16 = false;
            }
        }
        if (this.f417789e != z16) {
            SnsLuckyMoneyDetailUI snsLuckyMoneyDetailUI = this.f417790f;
            if (z16) {
                snsLuckyMoneyDetailUI.getResources().getDrawable(R.color.a65);
                int i19 = SnsLuckyMoneyDetailUI.f154213n;
                snsLuckyMoneyDetailUI.getClass();
            } else {
                int i26 = SnsLuckyMoneyDetailUI.f154213n;
                snsLuckyMoneyDetailUI.getClass();
            }
            this.f417789e = z16;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/lucky/ui/SnsLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/lucky/ui/SnsLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (absListView.getCount() == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/lucky/ui/SnsLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            return;
        }
        if (i16 == 0) {
            this.f417788d = false;
        } else if (i16 == 1) {
            this.f417788d = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/lucky/ui/SnsLuckyMoneyDetailUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
