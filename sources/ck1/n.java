package ck1;

import android.widget.AbsListView;
import com.tencent.mm.plugin.brandservice.ui.BizSearchResultItemContainer;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class n implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f24514d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizSearchResultItemContainer f24515e;

    public n(BizSearchResultItemContainer bizSearchResultItemContainer) {
        this.f24515e = bizSearchResultItemContainer;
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
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (i16 + i17 == i18) {
            this.f24514d = true;
        } else {
            this.f24514d = false;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && this.f24514d) {
            BizSearchResultItemContainer bizSearchResultItemContainer = this.f24515e;
            r rVar = bizSearchResultItemContainer.f88549g;
            if ((!rVar.f24537f || rVar.f24532a == 0 || rVar.f24536e) ? false : true) {
                String str = rVar.f24533b;
                int i17 = rVar.f24535d;
                long[] jArr = bizSearchResultItemContainer.f88554o;
                bizSearchResultItemContainer.b(str, i17, jArr[jArr.length - 1]);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/BizSearchResultItemContainer$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
