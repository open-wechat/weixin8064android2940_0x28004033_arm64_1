package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import oh5.f0;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ls3.d f306530d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ls3.d dVar) {
        super(3);
        this.f306530d = dVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiSetCanAutoFillData$doAction$1");
        String str = (String) obj2;
        Map map = (Map) obj3;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiSetCanAutoFillData$doAction$1");
        Map mapA = ls3.i.f300281a.a(map);
        m2.j("SnsAdForm.SetAutoFill", "the s2 is " + str + ", the v is " + map, null);
        if (str == null) {
            str = "";
        }
        this.f306530d.a(str, mapA);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiSetCanAutoFillData$doAction$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiSetCanAutoFillData$doAction$1");
        return f0Var;
    }
}
