package hw3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes4.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f265491d;

    /* renamed from: e */
    public final /* synthetic */ o f265492e;

    public m(o oVar, Context context) {
        this.f265492e = oVar;
        this.f265491d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f265491d;
        o oVar = this.f265492e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd$2");
        try {
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
            au3.k kVar = oVar.f265499h;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
            AdClickActionInfo adClickActionInfo = oVar.f265496e;
            if (kVar != null) {
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                au3.k kVar2 = oVar.f265499h;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                kVar2.a(adClickActionInfo);
            }
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                u7.h(context, adClickActionInfo.f152859u);
            }
        } catch (Throwable th6) {
            m2.e("HalfSubscribeController", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd$2");
    }
}
