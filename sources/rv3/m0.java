package rv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes4.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.storage.c1 f350142a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.storage.c1 f350143b;

    /* renamed from: c, reason: collision with root package name */
    public String f350144c;

    /* renamed from: d, reason: collision with root package name */
    public uq3.c1 f350145d;

    /* renamed from: e, reason: collision with root package name */
    public b f350146e;

    /* renamed from: f, reason: collision with root package name */
    public String f350147f;

    /* renamed from: g, reason: collision with root package name */
    public uq3.c1 f350148g;

    /* renamed from: h, reason: collision with root package name */
    public String f350149h;

    /* renamed from: i, reason: collision with root package name */
    public uq3.c1 f350150i;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f350141k = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(m0.class, "normalIconImage", "getNormalIconImage()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(m0.class, "normalIconImageDark", "getNormalIconImageDark()Ljava/lang/String;", 0))};

    /* renamed from: j, reason: collision with root package name */
    public static final l0 f350140j = new l0(null);

    public m0() {
        int i16 = com.tencent.mm.plugin.sns.storage.t0.f156398a;
        com.tencent.mm.plugin.sns.storage.o1[] o1VarArr = com.tencent.mm.plugin.sns.storage.o1.f156350d;
        this.f350142a = new com.tencent.mm.plugin.sns.storage.n0();
        this.f350143b = new com.tencent.mm.plugin.sns.storage.n0();
    }

    public static final m0 b(Map map, String str) {
        Integer numG;
        Integer numG2;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
        f350140j.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo$Companion");
        b bVar = null;
        m0Var = null;
        m0Var = null;
        m0 m0Var = null;
        bVar = null;
        if (map == null || str == null || !map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo$Companion");
        } else {
            m0 m0Var2 = new m0();
            String str2 = (String) map.get(str.concat(".normalIconImage"));
            if (str2 == null) {
                str2 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNormalIconImage", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            com.tencent.mm.plugin.sns.storage.c1 c1Var = m0Var2.f350142a;
            ki5.v[] vVarArr = f350141k;
            ((com.tencent.mm.plugin.sns.storage.n0) c1Var).b(m0Var2, vVarArr[0], str2);
            SnsMethodCalculate.markEndTimeMs("setNormalIconImage", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            String str3 = (String) map.get(str.concat(".normalIconImageDark"));
            if (str3 == null) {
                str3 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNormalIconImageDark", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            ((com.tencent.mm.plugin.sns.storage.n0) m0Var2.f350143b).b(m0Var2, vVarArr[1], str3);
            SnsMethodCalculate.markEndTimeMs("setNormalIconImageDark", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            String str4 = (String) map.get(str.concat(".normalTitle"));
            if (str4 == null) {
                str4 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNormalTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            m0Var2.f350144c = str4;
            SnsMethodCalculate.markEndTimeMs("setNormalTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            uq3.b1 b1Var = uq3.c1.f374864c;
            uq3.c1 c1VarA = b1Var.a(map, str.concat(".normalTitleColor"));
            SnsMethodCalculate.markStartTimeMs("setNormalTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            m0Var2.f350145d = c1VarA;
            SnsMethodCalculate.markEndTimeMs("setNormalTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            a aVar = b.f350047d;
            String strConcat = str.concat(".activeIconPag");
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag$Companion");
            if (strConcat == null) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag$Companion");
            } else if (map.containsKey(strConcat)) {
                bVar = new b();
                String str5 = (String) map.get(strConcat.concat(".pagUrl"));
                if (str5 == null) {
                    str5 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                com.tencent.mm.plugin.sns.storage.c1 c1Var2 = bVar.f350049a;
                ki5.v[] vVarArr2 = b.f350048e;
                ((com.tencent.mm.plugin.sns.storage.p0) c1Var2).b(bVar, vVarArr2[0], str5);
                SnsMethodCalculate.markEndTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                String str6 = (String) map.get(strConcat.concat(".pagMD5"));
                if (str6 == null) {
                    str6 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                bVar.f350050b = str6;
                SnsMethodCalculate.markEndTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                String str7 = (String) map.get(strConcat.concat(".width"));
                if (str7 != null && (numG2 = wk5.h0.g(str7)) != null) {
                    numG2.intValue();
                }
                SnsMethodCalculate.markStartTimeMs("setWidth", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                SnsMethodCalculate.markEndTimeMs("setWidth", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                String str8 = (String) map.get(strConcat.concat(".height"));
                if (str8 != null && (numG = wk5.h0.g(str8)) != null) {
                    numG.intValue();
                }
                SnsMethodCalculate.markStartTimeMs("setHeight", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                SnsMethodCalculate.markEndTimeMs("setHeight", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                String str9 = (String) map.get(strConcat.concat(".pagThumbUrl"));
                if (str9 == null) {
                    str9 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setPagThumbUrl", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                ((com.tencent.mm.plugin.sns.storage.n0) bVar.f350051c).b(bVar, vVarArr2[1], str9);
                SnsMethodCalculate.markEndTimeMs("setPagThumbUrl", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag");
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag$Companion");
            } else {
                m2.j("ActiveIconPag", "this activeIconPag has not pag info", null);
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.ActiveIconPag$Companion");
            }
            SnsMethodCalculate.markStartTimeMs("setActiveIconPag", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            m0Var2.f350146e = bVar;
            SnsMethodCalculate.markEndTimeMs("setActiveIconPag", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            String str10 = (String) map.get(str.concat(".activeTitle"));
            if (str10 == null) {
                str10 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setActiveTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            m0Var2.f350147f = str10;
            SnsMethodCalculate.markEndTimeMs("setActiveTitle", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            uq3.c1 c1VarA2 = b1Var.a(map, str.concat(".activeTitleColor"));
            SnsMethodCalculate.markStartTimeMs("setActiveTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            m0Var2.f350148g = c1VarA2;
            SnsMethodCalculate.markEndTimeMs("setActiveTitleColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            String str11 = (String) map.get(str.concat(".desc"));
            String str12 = str11 != null ? str11 : "";
            SnsMethodCalculate.markStartTimeMs("setDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            m0Var2.f350149h = str12;
            SnsMethodCalculate.markEndTimeMs("setDesc", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            uq3.c1 c1VarA3 = b1Var.a(map, str.concat(".descColor"));
            SnsMethodCalculate.markStartTimeMs("setDescColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            m0Var2.f350150i = c1VarA3;
            SnsMethodCalculate.markEndTimeMs("setDescColorEntity", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo$Companion");
            m0Var = m0Var2;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
        return m0Var;
    }

    public final b a() {
        SnsMethodCalculate.markStartTimeMs("getActiveIconPag", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
        b bVar = this.f350146e;
        SnsMethodCalculate.markEndTimeMs("getActiveIconPag", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdInteractionTagInfo");
        return bVar;
    }
}
