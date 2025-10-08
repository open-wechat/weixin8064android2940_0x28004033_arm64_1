package sc1;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f354683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyManagePage f354684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LoadMoreRecyclerView f354685f;

    public g(ViewGroup viewGroup, AppBrandPrivacyManagePage appBrandPrivacyManagePage, LoadMoreRecyclerView loadMoreRecyclerView) {
        this.f354683d = viewGroup;
        this.f354684e = appBrandPrivacyManagePage;
        this.f354685f = loadMoreRecyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int measuredHeight = this.f354683d.getMeasuredHeight();
        AppBrandPrivacyManagePage appBrandPrivacyManagePage = this.f354684e;
        this.f354685f.f(new f(appBrandPrivacyManagePage, measuredHeight - is4.a.f(appBrandPrivacyManagePage.getContext(), R.dimen.f36535df)));
    }
}
