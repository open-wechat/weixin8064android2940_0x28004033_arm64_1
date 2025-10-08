package tc1;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.appbrand.ui.privacy.revoke.AppBrandUserInfoRevokePage;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class s0 extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandUserInfoRevokePage f363554d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.j0 f363555e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.g0 f363556f;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.j0 f363557g;

    /* renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.g0 f363558h;

    /* renamed from: i, reason: collision with root package name */
    public final androidx.lifecycle.j0 f363559i;

    /* renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.g0 f363560m;

    public s0(AppBrandUserInfoRevokePage appBrandUserInfoRevokePage, String str, kotlin.jvm.internal.i iVar) {
        this.f363554d = appBrandUserInfoRevokePage;
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(null);
        this.f363555e = j0Var;
        this.f363556f = j0Var;
        androidx.lifecycle.j0 j0Var2 = new androidx.lifecycle.j0(l0.f363526d);
        this.f363557g = j0Var2;
        this.f363558h = j0Var2;
        androidx.lifecycle.j0 j0Var3 = new androidx.lifecycle.j0(null);
        this.f363559i = j0Var3;
        this.f363560m = j0Var3;
        m2.j("MicroMsg.AppBrand.UserInfoRevokeViewModel", "<init>, appId: " + str, null);
        kotlinx.coroutines.l.d(androidx.lifecycle.z.a(appBrandUserInfoRevokePage), null, null, new p0(this, str, null), 3, null);
    }

    public final void A3() {
        m2.j("MicroMsg.AppBrand.UserInfoRevokeViewModel", "onManageBtnClick", null);
        androidx.lifecycle.j0 j0Var = this.f363557g;
        l0 l0Var = (l0) j0Var.getValue();
        if (l0Var == null) {
            l0Var = l0.f363526d;
        }
        l0 l0Var2 = l0.f363526d;
        if (l0Var2 == l0Var) {
            l0Var2 = l0.f363527e;
        }
        j0Var.setValue(l0Var2);
    }
}
