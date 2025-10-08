package pr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final w0 f330390d = new w0();

    public w0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper$createHalfScreen$1");
        VASActivity vASActivity = (VASActivity) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper$createHalfScreen$1");
        if (vASActivity != null) {
            vASActivity.setVasFinishInterceptor(v0.f330388d);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper$createHalfScreen$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenWeComProfileHelper$createHalfScreen$1");
        return f0Var;
    }
}
