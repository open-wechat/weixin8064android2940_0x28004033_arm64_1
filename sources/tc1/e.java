package tc1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.k37;

/* loaded from: classes4.dex */
public final class e implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f363497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandUserInfoRevokePage f363498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f363499f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f363500g;

    public e(RecyclerView recyclerView, AppBrandUserInfoRevokePage appBrandUserInfoRevokePage, k0 k0Var, LinearLayoutManager linearLayoutManager) {
        this.f363497d = recyclerView;
        this.f363498e = appBrandUserInfoRevokePage;
        this.f363499f = k0Var;
        this.f363500g = linearLayoutManager;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        m2.j("MicroMsg.AppBrandUserInfoRevokePage", "onChanged#initContentArea", null);
        if (!n0.f363535a.e((k37) obj)) {
            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "onChanged#initContentArea, rawUsageInfo is null or invalid", null);
            return;
        }
        this.f363497d.post(new d(this.f363499f, this.f363500g));
        this.f363498e.O().f363556f.removeObserver(this);
    }
}
