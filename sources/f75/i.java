package f75;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes14.dex */
public final class i extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f227166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f227167e;

    public i(WxRefreshLayout wxRefreshLayout, boolean z16) {
        this.f227166d = wxRefreshLayout;
        this.f227167e = z16;
    }

    @Override // k75.a
    public void b(Animator animator) {
        boolean z16 = false;
        if (animator != null && animator.getDuration() == 0) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        WxRefreshLayout wxRefreshLayout = this.f227166d;
        wxRefreshLayout.getCValues().f236635t = System.currentTimeMillis();
        wxRefreshLayout.f200380h.c(m75.b.f303044w);
        StringBuilder sb6 = new StringBuilder("onRefresh ");
        boolean z17 = this.f227167e;
        sb6.append(z17);
        m2.j("WxRefreshLayout", sb6.toString(), null);
        k75.c onSimpleAction = wxRefreshLayout.getOnSimpleAction();
        if (onSimpleAction != null) {
            onSimpleAction.a(z17);
        }
        i75.g headerPlugin = wxRefreshLayout.getHeaderPlugin();
        if (headerPlugin != null) {
            headerPlugin.e(wxRefreshLayout, wxRefreshLayout.getHeaderConfig().f236643a, (int) (wxRefreshLayout.getHeaderConfig().f236645c < 10.0f ? wxRefreshLayout.getHeaderConfig().f236643a * wxRefreshLayout.getHeaderConfig().f236645c : wxRefreshLayout.getHeaderConfig().f236645c));
        }
    }
}
