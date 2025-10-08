package xs3;

import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public static final c f427498d = new c();

    public c() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zA;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$processPreload$1");
        Parcelable obj2 = (Parcelable) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$processPreload$1");
        o.g(obj2, "obj");
        try {
        } catch (Throwable th6) {
            m2.n("PreloadSnsAdHelper", th6, " processPreload error", new Object[0]);
        }
        if (obj2 instanceof PreloadInfo) {
            SnsMethodCalculate.markStartTimeMs("getXml", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo");
            SnsMethodCalculate.markEndTimeMs("getXml", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadInfo");
            String str = ((PreloadInfo) obj2).f153434d;
            if (str == null) {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$processPreload$1");
            } else {
                d dVar = d.f427499a;
                SnsMethodCalculate.markStartTimeMs("access$getXmlShouldPreloadWebViewMap$p", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                u2 u2Var = d.f427500b;
                SnsMethodCalculate.markEndTimeMs("access$getXmlShouldPreloadWebViewMap$p", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                if (u2Var.k(str)) {
                    SnsMethodCalculate.markStartTimeMs("access$getXmlShouldPreloadWebViewMap$p", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                    SnsMethodCalculate.markEndTimeMs("access$getXmlShouldPreloadWebViewMap$p", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                    Object obj3 = u2Var.get(str);
                    o.f(obj3, "get(...)");
                    zA = ((Boolean) obj3).booleanValue();
                    m2.j("PreloadSnsAdHelper", "already checked! " + zA, null);
                } else {
                    zA = d.a(d.f427499a, str);
                }
                SnsMethodCalculate.markStartTimeMs("access$getXmlShouldPreloadWebViewMap$p", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                SnsMethodCalculate.markEndTimeMs("access$getXmlShouldPreloadWebViewMap$p", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                u2Var.put(str, Boolean.valueOf(zA));
                if (zA) {
                    v0.c0();
                }
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$processPreload$1");
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$processPreload$1");
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$processPreload$1");
        return f0Var;
    }
}
