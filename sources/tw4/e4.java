package tw4;

import android.widget.AbsListView;
import com.tencent.mm.ui.base.MMLoadMoreListView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e4 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ MMLoadMoreListView f367615d;

    public e4(MMLoadMoreListView mMLoadMoreListView) {
        this.f367615d = mMLoadMoreListView;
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
        ie0.a.b("com/tencent/mm/ui/base/MMLoadMoreListView$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        MMLoadMoreListView mMLoadMoreListView = this.f367615d;
        if (i16 == 0 && mMLoadMoreListView.getChildAt(0) != null && mMLoadMoreListView.getChildAt(0).getTop() == mMLoadMoreListView.getPaddingTop()) {
            mMLoadMoreListView.f185897f = true;
        } else {
            mMLoadMoreListView.f185897f = false;
        }
        new StringBuilder("").append(mMLoadMoreListView.f185897f);
        ie0.a.h(this, "com/tencent/mm/ui/base/MMLoadMoreListView$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        f4 f4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMLoadMoreListView$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && (f4Var = this.f367615d.f185896e) != null) {
            f4Var.onLoadMore();
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/MMLoadMoreListView$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
