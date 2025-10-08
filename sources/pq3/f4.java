package pq3;

import android.widget.AbsListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.SnsStarListDataUIC;
import com.tencent.mm.plugin.sns.SnsStarListUIC;
import com.tencent.mm.plugin.sns.ui.LoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f4 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStarListUIC f329935d;

    public f4(SnsStarListUIC snsStarListUIC) {
        this.f329935d = snsStarListUIC;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/SnsStarListUIC$initData$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        SnsStarListUIC snsStarListUIC = this.f329935d;
        if (SnsStarListUIC.C3(snsStarListUIC).getLastVisiblePosition() == SnsStarListUIC.C3(snsStarListUIC).getCount() - 2) {
            int count = SnsStarListUIC.C3(snsStarListUIC).getCount();
            SnsMethodCalculate.markStartTimeMs("access$getListCount$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            int i19 = snsStarListUIC.f152796n;
            SnsMethodCalculate.markEndTimeMs("access$getListCount$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
            if (count != i19) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListUIC", "now refresh count: " + SnsStarListUIC.C3(snsStarListUIC).getCount(), null);
                int count2 = SnsStarListUIC.C3(snsStarListUIC).getCount();
                SnsMethodCalculate.markStartTimeMs("access$setListCount$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                snsStarListUIC.f152796n = count2;
                SnsMethodCalculate.markEndTimeMs("access$setListCount$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                SnsMethodCalculate.markStartTimeMs("access$getLoadingDownView$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                SnsMethodCalculate.markEndTimeMs("access$getLoadingDownView$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                LoadingMoreView loadingMoreView = snsStarListUIC.f152790e;
                if (loadingMoreView != null) {
                    loadingMoreView.c();
                }
                AppCompatActivity activity = snsStarListUIC.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                ((SnsStarListDataUIC) d05.z.f207384a.a(activity).a(SnsStarListDataUIC.class)).I3();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/SnsStarListUIC$initData$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$2");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/SnsStarListUIC$initData$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0) {
            SnsStarListUIC snsStarListUIC = this.f329935d;
            if (SnsStarListUIC.C3(snsStarListUIC).getLastVisiblePosition() == SnsStarListUIC.C3(snsStarListUIC).getCount() - 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListUIC", "onScrollStateChanged >> to load more data", null);
                SnsMethodCalculate.markStartTimeMs("access$getLoadingDownView$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                SnsMethodCalculate.markEndTimeMs("access$getLoadingDownView$p", "com.tencent.mm.plugin.sns.SnsStarListUIC");
                LoadingMoreView loadingMoreView = snsStarListUIC.f152790e;
                if (loadingMoreView != null) {
                    loadingMoreView.c();
                }
                AppCompatActivity activity = snsStarListUIC.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                ((SnsStarListDataUIC) d05.z.f207384a.a(activity).a(SnsStarListDataUIC.class)).I3();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/SnsStarListUIC$initData$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.SnsStarListUIC$initData$2");
    }
}
