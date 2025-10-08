package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class g extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f155459d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayoutManager f155460e;

    /* renamed from: f, reason: collision with root package name */
    public int f155461f = Integer.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    public int f155462g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f155463h = -1;

    /* renamed from: i, reason: collision with root package name */
    public long f155464i = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f155465m = new f(this);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f155466n;

    public g(h hVar, RecyclerView recyclerView, LinearLayoutManager linearLayoutManager) {
        this.f155466n = hVar;
        this.f155459d = recyclerView;
        this.f155460e = linearLayoutManager;
    }

    public final void a(int i16, int i17, long j16) {
        SnsMethodCalculate.markStartTimeMs("flyingItems", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        h hVar = this.f155466n;
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("flyingExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        if (i16 > i17) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingCarouselComp", "start > end", null);
            SnsMethodCalculate.markEndTimeMs("flyingExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        } else {
            hVar.O(i16, i17);
            long j17 = j16 / (i17 != i16 ? 1 + (i17 - i16) : 1);
            while (i16 <= i17) {
                c cVar = (c) hVar.f155488u.get(Integer.valueOf(i16));
                if (cVar != null) {
                    SnsMethodCalculate.markStartTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$ExposureInfo");
                    if (cVar.f155373d) {
                        cVar.f155373d = false;
                        cVar.f155372c = 0L;
                        cVar.f155371b += j17;
                    }
                    SnsMethodCalculate.markEndTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$ExposureInfo");
                }
                i16++;
            }
            SnsMethodCalculate.markEndTimeMs("flyingExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        }
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        SnsMethodCalculate.markEndTimeMs("flyingItems", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingCarouselComp$MyScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (i16 != this.f155461f) {
            Runnable runnable = this.f155465m;
            RecyclerView recyclerView2 = this.f155459d;
            if (i16 != 1) {
                SnsMethodCalculate.markStartTimeMs("stopDraggin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
                recyclerView2.getHandler().removeCallbacks(runnable);
                SnsMethodCalculate.markEndTimeMs("stopDraggin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
            }
            LinearLayoutManager linearLayoutManager = this.f155460e;
            if (i16 == 0) {
                h.L(this.f155466n);
                if (this.f155461f == 2) {
                    int iW = linearLayoutManager.w();
                    int iY = linearLayoutManager.y();
                    int i17 = this.f155462g;
                    if (iY < i17) {
                        a(iY, i17, System.currentTimeMillis() - this.f155464i);
                    } else {
                        int i18 = this.f155463h;
                        if (iW > i18) {
                            a(i18, iW, System.currentTimeMillis() - this.f155464i);
                        }
                    }
                }
            } else if (i16 == 1) {
                SnsMethodCalculate.markStartTimeMs("startDragging", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
                SnsMethodCalculate.markStartTimeMs("stopDraggin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
                recyclerView2.getHandler().removeCallbacks(runnable);
                SnsMethodCalculate.markEndTimeMs("stopDraggin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
                recyclerView2.postDelayed(runnable, 100L);
                SnsMethodCalculate.markEndTimeMs("startDragging", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
            } else if (i16 == 2) {
                this.f155462g = linearLayoutManager.w();
                this.f155463h = linearLayoutManager.y();
                this.f155464i = System.currentTimeMillis();
            }
        }
        this.f155461f = i16;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingCarouselComp$MyScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingCarouselComp$MyScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingCarouselComp$MyScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$MyScrollListener");
    }
}
