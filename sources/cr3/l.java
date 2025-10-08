package cr3;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m0;

/* loaded from: classes4.dex */
public final class l implements mx3.h {

    /* renamed from: a, reason: collision with root package name */
    public final String f205608a;

    /* renamed from: b, reason: collision with root package name */
    public final String f205609b;

    /* renamed from: c, reason: collision with root package name */
    public final int f205610c;

    /* renamed from: d, reason: collision with root package name */
    public final int f205611d;

    public l(String str, String str2, boolean z16, int i16, int i17) {
        this.f205608a = str;
        this.f205609b = str2;
        this.f205610c = i16;
        this.f205611d = i17;
    }

    @Override // mx3.h
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onPkgRemoved", "com.tencent.mm.plugin.sns.ad.download.ApkInstalledCallback");
        m2.j("ApkInstalledCallback", "pkg %s removed", str);
        String str2 = this.f205608a;
        if (!x8.K0(str2)) {
            ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
            kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
            m0.c(callbackIds).remove(str2);
        }
        if (!x8.K0(str) && kotlin.jvm.internal.o.b(str, this.f205609b)) {
            AdLandingPagesProxy.getInstance().deleteDeferredDeepLinkMM(str);
        }
        if (str2 != null) {
            mt3.t.f306821d.a(str2, new mt3.r(str2, 0, 0, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("onPkgRemoved", "com.tencent.mm.plugin.sns.ad.download.ApkInstalledCallback");
    }

    @Override // mx3.h
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onPkgInstalled", "com.tencent.mm.plugin.sns.ad.download.ApkInstalledCallback");
        m2.j("ApkInstalledCallback", "pkg %s installed", str);
        mx3.k kVarG = mx3.k.g();
        String str2 = this.f205608a;
        kVarG.s(5, str2);
        mx3.k.g().q(4001011, str2, new mx3.g(this.f205610c));
        m.a(this.f205611d, 106);
        if (str2 != null) {
            mt3.t.f306821d.a(str2, new mt3.r(str2, 5, 0, 4, null));
        }
        SnsMethodCalculate.markEndTimeMs("onPkgInstalled", "com.tencent.mm.plugin.sns.ad.download.ApkInstalledCallback");
    }
}
