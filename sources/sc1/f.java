package sc1;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f354677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyManagePage f354678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f354679f;

    public f(AppBrandPrivacyManagePage appBrandPrivacyManagePage, int i16) {
        this.f354678e = appBrandPrivacyManagePage;
        this.f354679f = i16;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage$initContentArea$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage$initContentArea$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage$initContentArea$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int i18 = this.f354677d + i17;
        this.f354677d = i18;
        a aVar = i18 <= this.f354679f ? a.f354663d : a.f354664e;
        d dVar = AppBrandPrivacyManagePage.f84712e;
        this.f354678e.S(aVar);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage$initContentArea$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
