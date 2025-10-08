package hw3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes4.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f265493d;

    /* renamed from: e */
    public final /* synthetic */ o f265494e;

    public n(o oVar, Context context) {
        this.f265494e = oVar;
        this.f265493d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f265493d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd$3");
        try {
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                o oVar = this.f265494e;
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                AdClickActionInfo adClickActionInfo = oVar.f265496e;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                u7.g(context, adClickActionInfo.f152857t);
            }
        } catch (Throwable th6) {
            m2.e("HalfSubscribeController", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd$3");
    }
}
