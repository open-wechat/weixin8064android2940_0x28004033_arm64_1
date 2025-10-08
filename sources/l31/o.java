package l31;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import e65.u;

/* loaded from: classes8.dex */
public final class o extends h7 {

    /* renamed from: b2 */
    public boolean f295523b2;

    public o() {
        super(t.class);
        this.f295523b2 = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void F1() {
        v0(new l(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void H1(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void J1(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void K1(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void L1(String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public void M1(String str) {
        v0(new k(this, str));
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.b
    public e65.d U1() {
        return ((e65.q) u.d()).u(new m(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5
    public String V0() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.p5, com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) throws Throwable {
        if (TextUtils.isEmpty(str) || str.startsWith("onAppRoute")) {
            return;
        }
        if (T1() == null || ((c0) T1().f70473p) == null) {
            m2.s("AppBrandGame.WAGamePageView", "publish runtime destroyed, event %s", str);
        } else {
            ((c0) T1().f70473p).i0(str, str2, getComponentId(), 0);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h7, com.tencent.luggage.sdk.jsapi.component.b, com.tencent.mm.plugin.appbrand.page.p5
    public void j1(Context context, AppBrandRuntime appBrandRuntime) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        super.j1(context, appBrandRuntime);
        this.f76747h = new n(null);
        m2.j("AppBrandGame.WAGamePageView", "[damonlei] WAGamePageView init cost [%d]ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}
