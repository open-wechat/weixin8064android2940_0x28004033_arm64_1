package mr4;

import android.widget.AbsListView;
import java.util.ArrayList;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class h extends b implements AbsListView.OnScrollListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h() {
        super(2);
        jr4.e[] eVarArr = jr4.e.f283253d;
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
        ie0.a.b("com/tencent/mm/reddot/report/logic/FindFriendTabExposureLogic", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/reddot/report/logic/FindFriendTabExposureLogic", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        x0 x0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/reddot/report/logic/FindFriendTabExposureLogic", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && this.f306408e && (x0Var = this.f306413m) != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new g(this, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/reddot/report/logic/FindFriendTabExposureLogic", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
