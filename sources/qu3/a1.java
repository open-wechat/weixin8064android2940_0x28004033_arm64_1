package qu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pw3.a f340245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f340246e;

    public a1(c1 c1Var, pw3.a aVar) {
        this.f340246e = c1Var;
        this.f340245d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        pw3.a aVar = this.f340245d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback$1");
        try {
            String str = aVar.f331359g;
            c1 c1Var = this.f340246e;
            if (str != null) {
                c1.a(c1Var).adExtTailWording = aVar.f331359g;
            }
            c1.a(c1Var).adExtTailWordingExchangeValue = aVar.f331360h;
            m2.j("DynamicDataReqHelper", "adExtTailWordingExchangeValue: " + c1.a(c1Var).adExtTailWordingExchangeValue + ", adExtTailWording: " + c1.a(c1Var).adExtTailWording + "\uff0cadInfo hashcode: " + c1.a(c1Var).hashCode(), null);
            if (aVar.f331355c != null) {
                c1.a(c1Var).adActionExtTailLink = aVar.f331355c;
            }
            c1.a(c1Var).adActionExtTailType = aVar.f331353a;
            if (aVar.f331356d.size() > 0) {
                c1.a(c1Var).adActionExtUserList.clear();
                c1.a(c1Var).adActionExtUserList.addAll(aVar.f331356d);
            }
            if (aVar.f331354b != null) {
                c1.a(c1Var).adActionExtTailWording = aVar.f331354b;
            }
            if (aVar.f331357e != null) {
                c1.a(c1Var).adActionExtTailUserDisplayName = aVar.f331357e;
            }
            if (aVar.f331358f != null) {
                c1.a(c1Var).adActionExtTailFormattedWording = aVar.f331358f;
            }
            m2.j("DynamicDataReqHelper", "adActionExtTailWording: " + c1.a(c1Var).adActionExtTailWording + "\uff0cadInfo hashcode: " + c1.a(c1Var).hashCode(), null);
        } catch (Throwable th6) {
            m2.e("DynamicDataReqHelper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback$1");
    }
}
