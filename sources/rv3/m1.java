package rv3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public final class m1 {

    /* renamed from: a */
    public String f350153a;

    /* renamed from: b */
    public String f350154b;

    /* renamed from: c */
    public uq3.c1 f350155c;

    /* renamed from: d */
    public String f350156d;

    /* renamed from: e */
    public uq3.c1 f350157e;

    /* renamed from: f */
    public String f350158f;

    /* renamed from: g */
    public uq3.c1 f350159g;

    /* renamed from: h */
    public final com.tencent.mm.plugin.sns.storage.c1 f350160h;

    /* renamed from: i */
    public final com.tencent.mm.plugin.sns.storage.c1 f350161i;

    /* renamed from: j */
    public final com.tencent.mm.plugin.sns.storage.c1 f350162j;

    /* renamed from: k */
    public long f350163k;

    /* renamed from: l */
    public int f350164l;

    /* renamed from: n */
    public static final /* synthetic */ ki5.v[] f350152n = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(m1.class, "jumpLinkIconLight", "getJumpLinkIconLight()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(m1.class, "jumpLinkIconDark", "getJumpLinkIconDark()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(m1.class, "jumpLinkActionInfo", "getJumpLinkActionInfo()Lcom/tencent/mm/plugin/sns/ad/adxml/AdClickActionInfo;", 0))};

    /* renamed from: m */
    public static final l1 f350151m = new l1(null);

    public m1() {
        int i16 = com.tencent.mm.plugin.sns.storage.t0.f156398a;
        com.tencent.mm.plugin.sns.storage.o1[] o1VarArr = com.tencent.mm.plugin.sns.storage.o1.f156350d;
        this.f350160h = new com.tencent.mm.plugin.sns.storage.n0();
        this.f350161i = new com.tencent.mm.plugin.sns.storage.n0();
        com.tencent.mm.plugin.sns.storage.o1[] o1VarArr2 = com.tencent.mm.plugin.sns.storage.o1.f156350d;
        this.f350162j = new com.tencent.mm.plugin.sns.storage.h0();
        this.f350163k = 3000L;
    }

    public static final m1 c(Map map, String str) {
        Integer numG;
        Long lH;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
        f350151m.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo$Companion");
        m1 m1Var = null;
        if (map == null || str == null || bv3.b0.c(map) || x8.K0(str) || !map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo$Companion");
        } else {
            m1Var = new m1();
            String str2 = (String) map.get(str.concat(".numberDefaultTitle"));
            if (str2 == null) {
                str2 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350153a = str2;
            SnsMethodCalculate.markEndTimeMs("setNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            String str3 = (String) map.get(str.concat(".numberRequestParams"));
            if (str3 == null) {
                str3 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberRequestParams", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350154b = str3;
            SnsMethodCalculate.markEndTimeMs("setNumberRequestParams", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            uq3.b1 b1Var = uq3.c1.f374864c;
            uq3.c1 c1VarA = b1Var.a(map, str.concat(".numberTitleColor"));
            SnsMethodCalculate.markStartTimeMs("setNumberTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350155c = c1VarA;
            SnsMethodCalculate.markEndTimeMs("setNumberTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            String str4 = (String) map.get(str.concat(".jumpLinkTitle"));
            if (str4 == null) {
                str4 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setJumpLinkTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350156d = str4;
            SnsMethodCalculate.markEndTimeMs("setJumpLinkTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            uq3.c1 c1VarA2 = b1Var.a(map, str.concat(".linkTitleColor"));
            SnsMethodCalculate.markStartTimeMs("setLinkTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350157e = c1VarA2;
            SnsMethodCalculate.markEndTimeMs("setLinkTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            String str5 = (String) map.get(str.concat(".desc"));
            if (str5 == null) {
                str5 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350158f = str5;
            SnsMethodCalculate.markEndTimeMs("setDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            uq3.c1 c1VarA3 = b1Var.a(map, str.concat(".descColor"));
            SnsMethodCalculate.markStartTimeMs("setDescEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350159g = c1VarA3;
            SnsMethodCalculate.markEndTimeMs("setDescEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            String str6 = (String) map.get(str.concat(".jumpLinkIconLight"));
            if (str6 == null) {
                str6 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setJumpLinkIconLight", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            com.tencent.mm.plugin.sns.storage.c1 c1Var = m1Var.f350160h;
            ki5.v[] vVarArr = f350152n;
            int iIntValue = 0;
            ((com.tencent.mm.plugin.sns.storage.n0) c1Var).b(m1Var, vVarArr[0], str6);
            SnsMethodCalculate.markEndTimeMs("setJumpLinkIconLight", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            String str7 = (String) map.get(str.concat(".jumpLinkIconDark"));
            String str8 = str7 != null ? str7 : "";
            SnsMethodCalculate.markStartTimeMs("setJumpLinkIconDark", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            ((com.tencent.mm.plugin.sns.storage.n0) m1Var.f350161i).b(m1Var, vVarArr[1], str8);
            SnsMethodCalculate.markEndTimeMs("setJumpLinkIconDark", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, str.concat(".jumpLinkActionInfo"));
            SnsMethodCalculate.markStartTimeMs("setJumpLinkActionInfo", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            ((com.tencent.mm.plugin.sns.storage.h0) m1Var.f350162j).b(m1Var, vVarArr[2], adClickActionInfoF);
            SnsMethodCalculate.markEndTimeMs("setJumpLinkActionInfo", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            String str9 = (String) map.get(str.concat(".stateTriggerTime"));
            long jLongValue = (str9 == null || (lH = wk5.h0.h(str9)) == null) ? 3000L : lH.longValue();
            SnsMethodCalculate.markStartTimeMs("setStateTriggerTime", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350163k = jLongValue;
            SnsMethodCalculate.markEndTimeMs("setStateTriggerTime", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            String str10 = (String) map.get(str.concat(".stateTriggerType"));
            if (str10 != null && (numG = wk5.h0.g(str10)) != null) {
                iIntValue = numG.intValue();
            }
            SnsMethodCalculate.markStartTimeMs("setStateTriggerType", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            m1Var.f350164l = iIntValue;
            SnsMethodCalculate.markEndTimeMs("setStateTriggerType", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
        return m1Var;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
        String str = this.f350153a;
        SnsMethodCalculate.markEndTimeMs("getNumberDefaultTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
        return str;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getStateTriggerType", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
        int i16 = this.f350164l;
        SnsMethodCalculate.markEndTimeMs("getStateTriggerType", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarInfo");
        return i16;
    }
}
