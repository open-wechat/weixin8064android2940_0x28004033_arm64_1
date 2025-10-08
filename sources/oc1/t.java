package oc1;

import android.view.MenuItem;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionVerticalSortList;

/* loaded from: classes8.dex */
public final class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandCollectionVerticalSortList f317821d;

    public t(AppBrandCollectionVerticalSortList appBrandCollectionVerticalSortList) {
        this.f317821d = appBrandCollectionVerticalSortList;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FragmentActivity activity = this.f317821d.getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }
}
