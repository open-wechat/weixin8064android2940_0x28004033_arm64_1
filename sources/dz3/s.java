package dz3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f217622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f217623e;

    public s(d0 d0Var, AppCompatActivity appCompatActivity) {
        this.f217622d = d0Var;
        this.f217623e = appCompatActivity;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$scrollListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/component/toolbar/ImproveToolBarUIC$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/component/toolbar/ImproveToolBarUIC$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$scrollListener$1");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0191  */
    @Override // androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz3.s.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
