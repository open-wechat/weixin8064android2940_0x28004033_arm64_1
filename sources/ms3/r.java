package ms3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;
import java.util.Map;
import oh5.f0;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ls3.d f306518d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ls3.d dVar) {
        super(2);
        this.f306518d = dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String string;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestPhoneNumber$doAction$1");
        ((Boolean) obj).booleanValue();
        Map v16 = (Map) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestPhoneNumber$doAction$1");
        kotlin.jvm.internal.o.g(v16, "v");
        Object obj3 = v16.get("err_msg");
        if (obj3 == null || (string = obj3.toString()) == null) {
            string = "";
        }
        SnsMethodCalculate.markStartTimeMs("toMapWithoutNullValue", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.MapUtil");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (v16.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("toMapWithoutNullValue", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.MapUtil");
        } else {
            for (Map.Entry entry : v16.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if ((str.length() > 0) && value != null) {
                    linkedHashMap.put(str, value);
                }
            }
            SnsMethodCalculate.markEndTimeMs("toMapWithoutNullValue", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.MapUtil");
        }
        this.f306518d.a(string, linkedHashMap);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestPhoneNumber$doAction$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.form.impl.FormJsApiRequestPhoneNumber$doAction$1");
        return f0Var;
    }
}
