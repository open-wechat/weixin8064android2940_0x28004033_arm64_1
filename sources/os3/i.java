package os3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedHashMap;
import java.util.Map;
import r90.e4;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f322145a = new i();

    public final h a(int i16, Map map, e4 e4Var) {
        SnsMethodCalculate.markStartTimeMs("convertToWebViewData", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewDataConvertor");
        if (map == null) {
            h hVar = new h(i16, "", "", "", e4Var, false);
            SnsMethodCalculate.markEndTimeMs("convertToWebViewData", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewDataConvertor");
            return hVar;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) ls3.i.f300281a.a(map);
        Object obj = linkedHashMap.get("url");
        String string = obj != null ? obj.toString() : null;
        boolean z16 = x8.f182599a;
        String str = string == null ? "" : string;
        Object obj2 = linkedHashMap.get("canvasKey");
        String string2 = obj2 != null ? obj2.toString() : null;
        String str2 = string2 == null ? "" : string2;
        Object obj3 = linkedHashMap.get("componentId");
        String string3 = obj3 != null ? obj3.toString() : null;
        String str3 = string3 == null ? "" : string3;
        Object obj4 = linkedHashMap.get("bgTransparent");
        h hVar2 = new h(i16, str, str2, str3, e4Var, x8.n1(obj4 instanceof Boolean ? (Boolean) obj4 : null));
        SnsMethodCalculate.markEndTimeMs("convertToWebViewData", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewDataConvertor");
        return hVar2;
    }
}
