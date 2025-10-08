package it3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import java.util.Map;

/* loaded from: classes8.dex */
public final class n extends l23.p {

    /* renamed from: i, reason: collision with root package name */
    public final String f272404i;

    /* renamed from: m, reason: collision with root package name */
    public final String f272405m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String instanceName) {
        super(instanceName);
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        g();
        this.f272404i = "mbpkgs/MagicAdLandPage.wspkg";
        g();
        this.f272405m = "sns/mb/MagicAdLandPage.wspkg";
    }

    @Override // j23.t
    public String g() {
        SnsMethodCalculate.markStartTimeMs("provideAppId", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        SnsMethodCalculate.markEndTimeMs("provideAppId", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        return "MagicAdLandPage";
    }

    @Override // l23.o
    public boolean i() {
        boolean zK;
        SnsMethodCalculate.markStartTimeMs("enableCheckRemoteBoots", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        Map map = p.f272407a;
        SnsMethodCalculate.markStartTimeMs("getUseLocalWsPkg", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
        SnsMethodCalculate.markStartTimeMs("getDebuggable", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
        boolean zBooleanValue = ((Boolean) ((oh5.n) p.f272409c).getValue()).booleanValue();
        SnsMethodCalculate.markEndTimeMs("getDebuggable", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
        if (zBooleanValue) {
            zK = w6.k(vj0.b.I() + ".localwspkg");
        } else {
            zK = false;
        }
        SnsMethodCalculate.markEndTimeMs("getUseLocalWsPkg", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
        boolean z16 = !zK;
        SnsMethodCalculate.markEndTimeMs("enableCheckRemoteBoots", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        return z16;
    }

    @Override // l23.o
    public l23.a k() {
        SnsMethodCalculate.markStartTimeMs("getBaseEmbedPkgConfig", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        l23.a aVar = new l23.a(this.f272405m, 1L, "5bfc9eac99e00cae6224d1a2f7910c33", 0L, 8, null);
        SnsMethodCalculate.markEndTimeMs("getBaseEmbedPkgConfig", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        return aVar;
    }

    @Override // l23.o
    public l23.c n() {
        SnsMethodCalculate.markStartTimeMs("getDebugConfig", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        l23.c cVar = new l23.c(this.f272404i, l23.b.f295316d);
        SnsMethodCalculate.markEndTimeMs("getDebugConfig", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        return cVar;
    }

    @Override // l23.o
    public String s() {
        SnsMethodCalculate.markStartTimeMs("getMainScriptPath", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        SnsMethodCalculate.markEndTimeMs("getMainScriptPath", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdPkgManager");
        return "/index.js";
    }
}
