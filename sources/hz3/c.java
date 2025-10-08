package hz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wk5.n0;

/* loaded from: classes4.dex */
public final class c implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public static final c f265861a = new c();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tq1.a
    public final Map b(String str) {
        CharSequence charSequenceSubSequence;
        CharSequence charSequenceSubSequence2;
        CharSequence charSequenceSubSequence3;
        CharSequence charSequenceSubSequence4;
        CharSequence charSequenceSubSequence5;
        SnsMethodCalculate.markStartTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$registerPageReport$1");
        HashMap map = new HashMap();
        e.f265863a.k();
        SnsMethodCalculate.markStartTimeMs("access$groupExposeCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markStartTimeMs("groupExposeCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        Iterator it = e.f265867e.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((a) it.next()).a();
        }
        SnsMethodCalculate.markEndTimeMs("groupExposeCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markEndTimeMs("access$groupExposeCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        e eVar = e.f265863a;
        SnsMethodCalculate.markStartTimeMs("access$groupClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markStartTimeMs("groupClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        Iterator it5 = e.f265867e.iterator();
        int i16 = 0;
        while (it5.hasNext()) {
            a aVar = (a) it5.next();
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            int i17 = aVar.f265850c;
            SnsMethodCalculate.markEndTimeMs("getClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
            i16 += i17;
        }
        SnsMethodCalculate.markEndTimeMs("groupClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markEndTimeMs("access$groupClickCount", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put("if_expose_finderbar", Integer.valueOf(iA > 0 ? 1 : 0));
        map.put("if_click_finderbar", Integer.valueOf(i16 > 0 ? 1 : 0));
        map.put("finderbar_expose_cnt", Integer.valueOf(iA));
        e eVar2 = e.f265863a;
        SnsMethodCalculate.markStartTimeMs("getUnreadTierExposed", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        boolean z16 = e.f265869g;
        SnsMethodCalculate.markEndTimeMs("getUnreadTierExposed", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put("if_expose_loudubar", Integer.valueOf(z16 ? 1 : 0));
        SnsMethodCalculate.markStartTimeMs("getUnreadTierClicked", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        boolean z17 = e.f265870h;
        SnsMethodCalculate.markEndTimeMs("getUnreadTierClicked", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put("if_click_loudubar", Integer.valueOf(z17 ? 1 : 0));
        SnsMethodCalculate.markStartTimeMs("access$groupPageFeedid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markStartTimeMs("groupPageFeedid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it6 = e.f265867e.iterator();
        while (it6.hasNext()) {
            a aVar2 = (a) it6.next();
            if (aVar2.a() == 0) {
                SnsMethodCalculate.markStartTimeMs("getNextPageFeedid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                String str2 = aVar2.f265851d;
                SnsMethodCalculate.markEndTimeMs("getNextPageFeedid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                stringBuffer.append(str2);
                stringBuffer.append("|");
            }
        }
        int iE = n0.E(stringBuffer);
        while (true) {
            charSequenceSubSequence = "";
            if (-1 >= iE) {
                charSequenceSubSequence2 = "";
                break;
            }
            if ((stringBuffer.charAt(iE) == '|') != true) {
                charSequenceSubSequence2 = stringBuffer.subSequence(0, iE + 1);
                break;
            }
            iE--;
        }
        String string = charSequenceSubSequence2.toString();
        SnsMethodCalculate.markEndTimeMs("groupPageFeedid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markEndTimeMs("access$groupPageFeedid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put("next_page_feedid", string);
        e eVar3 = e.f265863a;
        SnsMethodCalculate.markStartTimeMs("getLastSnsUsername", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        String str3 = e.f265871i;
        SnsMethodCalculate.markEndTimeMs("getLastSnsUsername", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put("last_sns_username", str3);
        SnsMethodCalculate.markStartTimeMs("access$groupReason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markStartTimeMs("groupReason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        StringBuffer stringBuffer2 = new StringBuffer();
        Iterator it7 = e.f265867e.iterator();
        while (it7.hasNext()) {
            a aVar3 = (a) it7.next();
            if (aVar3.a() == 0) {
                SnsMethodCalculate.markStartTimeMs("getFinderbar_unexpose_reason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                int i18 = aVar3.f265852e;
                SnsMethodCalculate.markEndTimeMs("getFinderbar_unexpose_reason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                stringBuffer2.append(i18);
                stringBuffer2.append("|");
            }
        }
        int iE2 = n0.E(stringBuffer2);
        while (true) {
            if (-1 >= iE2) {
                charSequenceSubSequence3 = "";
                break;
            }
            if (!(stringBuffer2.charAt(iE2) == '|')) {
                charSequenceSubSequence3 = stringBuffer2.subSequence(0, iE2 + 1);
                break;
            }
            iE2--;
        }
        String string2 = charSequenceSubSequence3.toString();
        SnsMethodCalculate.markEndTimeMs("groupReason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markEndTimeMs("access$groupReason", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put("finderbar_unexpose_reason", string2);
        e eVar4 = e.f265863a;
        SnsMethodCalculate.markStartTimeMs("access$groupUserName", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markStartTimeMs("groupUserName", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        StringBuffer stringBuffer3 = new StringBuffer();
        Iterator it8 = e.f265867e.iterator();
        while (it8.hasNext()) {
            a aVar4 = (a) it8.next();
            if (aVar4.a() == 0) {
                SnsMethodCalculate.markStartTimeMs("getShow_username", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                String str4 = aVar4.f265853f;
                SnsMethodCalculate.markEndTimeMs("getShow_username", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                stringBuffer3.append(str4);
                stringBuffer3.append("|");
            }
        }
        int iE3 = n0.E(stringBuffer3);
        while (true) {
            if (-1 >= iE3) {
                charSequenceSubSequence4 = "";
                break;
            }
            if (!(stringBuffer3.charAt(iE3) == '|')) {
                charSequenceSubSequence4 = stringBuffer3.subSequence(0, iE3 + 1);
                break;
            }
            iE3--;
        }
        String string3 = charSequenceSubSequence4.toString();
        SnsMethodCalculate.markEndTimeMs("groupUserName", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markEndTimeMs("access$groupUserName", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put("show_username", string3);
        e eVar5 = e.f265863a;
        SnsMethodCalculate.markStartTimeMs("access$groupContentType", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markStartTimeMs("groupContentType", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        StringBuffer stringBuffer4 = new StringBuffer();
        Iterator it9 = e.f265867e.iterator();
        while (it9.hasNext()) {
            a aVar5 = (a) it9.next();
            if (aVar5.a() == 0) {
                SnsMethodCalculate.markStartTimeMs("getContent_type", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                int i19 = aVar5.f265855h;
                SnsMethodCalculate.markEndTimeMs("getContent_type", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                stringBuffer4.append(i19);
                stringBuffer4.append("|");
            }
        }
        int iE4 = n0.E(stringBuffer4);
        while (true) {
            if (-1 >= iE4) {
                charSequenceSubSequence5 = "";
                break;
            }
            if (!(stringBuffer4.charAt(iE4) == '|')) {
                charSequenceSubSequence5 = stringBuffer4.subSequence(0, iE4 + 1);
                break;
            }
            iE4--;
        }
        String string4 = charSequenceSubSequence5.toString();
        SnsMethodCalculate.markEndTimeMs("groupContentType", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markEndTimeMs("access$groupContentType", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put(oa.b.CONTENT_TYPE, string4);
        e eVar6 = e.f265863a;
        SnsMethodCalculate.markStartTimeMs("access$groupTipsId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markStartTimeMs("groupTipsId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        StringBuffer stringBuffer5 = new StringBuffer();
        Iterator it10 = e.f265867e.iterator();
        while (it10.hasNext()) {
            a aVar6 = (a) it10.next();
            if (aVar6.a() == 0) {
                SnsMethodCalculate.markStartTimeMs("getTips_uuid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                String str5 = aVar6.f265854g;
                SnsMethodCalculate.markEndTimeMs("getTips_uuid", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$TierReportData");
                stringBuffer5.append(str5);
                stringBuffer5.append("|");
            }
        }
        int iE5 = n0.E(stringBuffer5);
        while (true) {
            if (-1 >= iE5) {
                break;
            }
            if (!(stringBuffer5.charAt(iE5) == '|')) {
                charSequenceSubSequence = stringBuffer5.subSequence(0, iE5 + 1);
                break;
            }
            iE5--;
        }
        String string5 = charSequenceSubSequence.toString();
        SnsMethodCalculate.markEndTimeMs("groupTipsId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        SnsMethodCalculate.markEndTimeMs("access$groupTipsId", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager");
        map.put("tips_uuid", string5);
        SnsMethodCalculate.markEndTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager$registerPageReport$1");
        return map;
    }
}
