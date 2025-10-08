package ov3;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdBulletScreenRecyclerView f322679d;

    public a(AdBulletScreenRecyclerView adBulletScreenRecyclerView) {
        this.f322679d = adBulletScreenRecyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView$init$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/danmuview/AdBulletScreenRecyclerView$init$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/danmuview/AdBulletScreenRecyclerView$init$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView$init$1");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView$init$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/danmuview/AdBulletScreenRecyclerView$init$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        int i18 = AdBulletScreenRecyclerView.W1;
        SnsMethodCalculate.markStartTimeMs("access$getMCurrentScrollX$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        AdBulletScreenRecyclerView adBulletScreenRecyclerView = this.f322679d;
        int i19 = adBulletScreenRecyclerView.V1;
        SnsMethodCalculate.markEndTimeMs("access$getMCurrentScrollX$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        SnsMethodCalculate.markStartTimeMs("access$setMCurrentScrollX$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        adBulletScreenRecyclerView.V1 = i19 + i16;
        SnsMethodCalculate.markEndTimeMs("access$setMCurrentScrollX$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        SnsMethodCalculate.markStartTimeMs("access$getMCurrentScrollY$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        int i26 = adBulletScreenRecyclerView.U1;
        SnsMethodCalculate.markEndTimeMs("access$getMCurrentScrollY$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        SnsMethodCalculate.markStartTimeMs("access$setMCurrentScrollY$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        adBulletScreenRecyclerView.U1 = i26 + i17;
        SnsMethodCalculate.markEndTimeMs("access$setMCurrentScrollY$p", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/widget/danmuview/AdBulletScreenRecyclerView$init$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenRecyclerView$init$1");
    }
}
