package rv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public String f350134a;

    /* renamed from: b, reason: collision with root package name */
    public uq3.c1 f350135b;

    /* renamed from: c, reason: collision with root package name */
    public String f350136c;

    /* renamed from: d, reason: collision with root package name */
    public String f350137d;

    /* renamed from: e, reason: collision with root package name */
    public String f350138e;

    /* renamed from: f, reason: collision with root package name */
    public uq3.c1 f350139f;

    public static final l b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo$Companion");
        l lVar = null;
        if (map == null || str == null || !map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo$Companion");
        } else {
            lVar = new l();
            String str2 = (String) map.get(str.concat(".title"));
            if (str2 == null) {
                str2 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            lVar.f350134a = str2;
            SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            uq3.b1 b1Var = uq3.c1.f374864c;
            uq3.c1 c1VarA = b1Var.a(map, str.concat(".titleColor"));
            SnsMethodCalculate.markStartTimeMs("setTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            lVar.f350135b = c1VarA;
            SnsMethodCalculate.markEndTimeMs("setTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            String str3 = (String) map.get(str.concat(".numberRequestId"));
            if (str3 == null) {
                str3 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberRequestId", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            lVar.f350136c = str3;
            SnsMethodCalculate.markEndTimeMs("setNumberRequestId", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            String str4 = (String) map.get(str.concat(".numberDefaultTitle"));
            if (str4 == null) {
                str4 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            lVar.f350138e = str4;
            SnsMethodCalculate.markEndTimeMs("setNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            String str5 = (String) map.get(str.concat(".numberDesc"));
            String str6 = str5 != null ? str5 : "";
            SnsMethodCalculate.markStartTimeMs("setNumberDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            lVar.f350137d = str6;
            SnsMethodCalculate.markEndTimeMs("setNumberDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            uq3.c1 c1VarA2 = b1Var.a(map, str.concat(".numberTitleColor"));
            SnsMethodCalculate.markStartTimeMs("setNumberColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            lVar.f350139f = c1VarA2;
            SnsMethodCalculate.markEndTimeMs("setNumberColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
        return lVar;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
        String str = this.f350138e;
        SnsMethodCalculate.markEndTimeMs("getNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHighlightTagInfo");
        return str;
    }
}
