package rv3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes4.dex */
public final class h0 {

    /* renamed from: a */
    public String f350091a;

    /* renamed from: b */
    public uq3.c1 f350092b;

    /* renamed from: c */
    public String f350093c;

    /* renamed from: d */
    public uq3.c1 f350094d;

    /* renamed from: e */
    public String f350095e;

    /* renamed from: f */
    public String f350096f;

    /* renamed from: g */
    public uq3.c1 f350097g;

    /* renamed from: h */
    public final com.tencent.mm.plugin.sns.storage.c1 f350098h;

    /* renamed from: i */
    public final com.tencent.mm.plugin.sns.storage.c1 f350099i;

    /* renamed from: k */
    public static final /* synthetic */ ki5.v[] f350090k = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(h0.class, "headImageList", "getHeadImageList()Ljava/util/List;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(h0.class, "jumpLinkActionInfo", "getJumpLinkActionInfo()Lcom/tencent/mm/plugin/sns/ad/adxml/AdClickActionInfo;", 0))};

    /* renamed from: j */
    public static final g0 f350089j = new g0(null);

    public h0() {
        int i16 = com.tencent.mm.plugin.sns.storage.t0.f156398a;
        com.tencent.mm.plugin.sns.storage.o1[] o1VarArr = com.tencent.mm.plugin.sns.storage.o1.f156350d;
        SnsMethodCalculate.markStartTimeMs("withList", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion");
        com.tencent.mm.plugin.sns.storage.m0 m0Var = new com.tencent.mm.plugin.sns.storage.m0();
        SnsMethodCalculate.markEndTimeMs("withList", "com.tencent.mm.plugin.sns.storage.AdImageRes$Companion");
        this.f350098h = m0Var;
        com.tencent.mm.plugin.sns.storage.o1[] o1VarArr2 = com.tencent.mm.plugin.sns.storage.o1.f156350d;
        this.f350099i = new com.tencent.mm.plugin.sns.storage.h0();
    }

    public static final h0 b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
        f350089j.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo$Companion");
        h0 h0Var = null;
        if (map == null || str == null || bv3.b0.c(map) || x8.K0(str) || !map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo$Companion");
        } else {
            h0Var = new h0();
            String str2 = (String) map.get(str.concat(".labelText"));
            if (str2 == null) {
                str2 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setLabelText", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            h0Var.f350091a = str2;
            SnsMethodCalculate.markEndTimeMs("setLabelText", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            uq3.b1 b1Var = uq3.c1.f374864c;
            uq3.c1 c1VarA = b1Var.a(map, str.concat(".labelTextColor"));
            SnsMethodCalculate.markStartTimeMs("setLabelTextColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            h0Var.f350092b = c1VarA;
            SnsMethodCalculate.markEndTimeMs("setLabelTextColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            String str3 = (String) map.get(str.concat(".title"));
            if (str3 == null) {
                str3 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            h0Var.f350093c = str3;
            SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            uq3.c1 c1VarA2 = b1Var.a(map, str.concat(".titleColor"));
            SnsMethodCalculate.markStartTimeMs("setTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            h0Var.f350094d = c1VarA2;
            SnsMethodCalculate.markEndTimeMs("setTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            String str4 = (String) map.get(str.concat(".numberDefaultTitle"));
            if (str4 == null) {
                str4 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            h0Var.f350095e = str4;
            SnsMethodCalculate.markEndTimeMs("setNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            String str5 = (String) map.get(str.concat(".numberRequestParams"));
            if (str5 == null) {
                str5 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberRequestParams", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            h0Var.f350096f = str5;
            SnsMethodCalculate.markEndTimeMs("setNumberRequestParams", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            uq3.c1 c1VarA3 = b1Var.a(map, str.concat(".numberTitleColor"));
            SnsMethodCalculate.markStartTimeMs("setNumberTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            h0Var.f350097g = c1VarA3;
            SnsMethodCalculate.markEndTimeMs("setNumberTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            ArrayList arrayList = new ArrayList();
            String strConcat = str.concat(".headImageList.headImage");
            int i16 = 0;
            while (true) {
                String strValueOf = i16 != 0 ? String.valueOf(i16) : "";
                if (!map.containsKey(strConcat + strValueOf)) {
                    break;
                }
                String str6 = (String) map.get(strConcat + strValueOf);
                if (str6 == null) {
                    break;
                }
                if (str6.length() > 0) {
                    arrayList.add(str6);
                }
                i16++;
            }
            SnsMethodCalculate.markStartTimeMs("setHeadImageList", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            com.tencent.mm.plugin.sns.storage.c1 c1Var = h0Var.f350098h;
            ki5.v[] vVarArr = f350090k;
            ((com.tencent.mm.plugin.sns.storage.m0) c1Var).a(h0Var, vVarArr[0], arrayList);
            SnsMethodCalculate.markEndTimeMs("setHeadImageList", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, str.concat(".jumpLinkActionInfo"));
            SnsMethodCalculate.markStartTimeMs("setJumpLinkActionInfo", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            ((com.tencent.mm.plugin.sns.storage.h0) h0Var.f350099i).b(h0Var, vVarArr[1], adClickActionInfoF);
            SnsMethodCalculate.markEndTimeMs("setJumpLinkActionInfo", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
        return h0Var;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
        String str = this.f350095e;
        SnsMethodCalculate.markEndTimeMs("getNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarInfo");
        return str;
    }
}
