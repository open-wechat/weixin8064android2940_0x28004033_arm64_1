package sc1;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes4.dex */
public final class j implements me1.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rc1.a f354697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyManagePage f354698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f354699c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f354700d;

    public j(rc1.a aVar, AppBrandPrivacyManagePage appBrandPrivacyManagePage, h0 h0Var, w wVar) {
        this.f354697a = aVar;
        this.f354698b = appBrandPrivacyManagePage;
        this.f354699c = h0Var;
        this.f354700d = wVar;
    }

    @Override // me1.j
    public final void a(LoadMoreRecyclerView loadMoreRecyclerView, c2 c2Var) {
        if (this.f354697a.f344142e) {
            kotlinx.coroutines.l.d(androidx.lifecycle.z.a(this.f354698b), null, null, new i(this.f354699c, this.f354697a, this.f354700d, this.f354698b, null), 3, null);
        } else {
            m2.j("MicroMsg.AppBrandPrivacyManagePage", "onLoadMore, loading is not shown", null);
        }
    }
}
