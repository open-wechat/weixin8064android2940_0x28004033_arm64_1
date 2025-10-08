package tv0;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pp2.h4;
import wq4.om2;

/* loaded from: classes4.dex */
public final class g implements u {

    /* renamed from: a, reason: collision with root package name */
    public om2 f367122a = new om2();

    @Override // tv0.u
    public String a() {
        SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        String strE = h4.e(b());
        kotlin.jvm.internal.o.f(strE, "makeContent(...)");
        SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        return strE;
    }

    public om2 b() {
        SnsMethodCalculate.markStartTimeMs("getCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        om2 om2Var = this.f367122a;
        SnsMethodCalculate.markEndTimeMs("getCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        return om2Var;
    }
}
