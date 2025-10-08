package tc1;

import androidx.lifecycle.j1;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandUserInfoRevokePage f363510d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppBrandUserInfoRevokePage appBrandUserInfoRevokePage) {
        super(0);
        this.f363510d = appBrandUserInfoRevokePage;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandUserInfoRevokePage appBrandUserInfoRevokePage = this.f363510d;
        String stringExtra = appBrandUserInfoRevokePage.getStringExtra("appId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        return (s0) new j1(appBrandUserInfoRevokePage.getViewModel(), new q0(appBrandUserInfoRevokePage, stringExtra)).a(s0.class);
    }
}
