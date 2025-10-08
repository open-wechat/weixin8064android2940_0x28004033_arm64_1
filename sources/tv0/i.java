package tv0;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pp2.h4;
import wq4.m52;

/* loaded from: classes4.dex */
public final class i implements u {

    /* renamed from: a, reason: collision with root package name */
    public m52 f367124a = new m52();

    @Override // tv0.u
    public String a() {
        SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        String strJ = h4.j(b());
        kotlin.jvm.internal.o.f(strJ, "makeLiveThemeContent(...)");
        SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        return strJ;
    }

    public m52 b() {
        SnsMethodCalculate.markStartTimeMs("getShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        m52 m52Var = this.f367124a;
        SnsMethodCalculate.markEndTimeMs("getShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        return m52Var;
    }
}
