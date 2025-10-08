package rr3;

import android.text.TextUtils;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.bw2;

/* loaded from: classes4.dex */
public final class b0 {

    /* renamed from: a */
    public static final b0 f348759a = new b0();

    /* renamed from: b */
    public static bw2 f348760b;

    public static final String b(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("getCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return null;
        }
        if (str2 == null) {
            SnsMethodCalculate.markEndTimeMs("getCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return null;
        }
        String strC = f348759a.c(str, str2);
        String strE = rq3.o.e(strC);
        m2.j("RandomPickCardStorage", "getCardExtInfo, key=" + strC + ", value=" + strE, null);
        SnsMethodCalculate.markEndTimeMs("getCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        return strE;
    }

    public static final void j(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("saveCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("saveCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return;
        }
        if (str2 == null) {
            SnsMethodCalculate.markEndTimeMs("saveCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return;
        }
        if (str3 == null || str3.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("saveCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return;
        }
        String strC = f348759a.c(str, str2);
        rq3.o.i(strC, str3);
        m2.j("RandomPickCardStorage", "saveCardExtInfo, key=" + strC + ", value=" + str3, null);
        SnsMethodCalculate.markEndTimeMs("saveCardExtInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
    }

    public static final void l(bw2 bw2Var) {
        SnsMethodCalculate.markStartTimeMs("setTempCardFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        f348760b = bw2Var;
        StringBuilder sb6 = new StringBuilder("setTempCardFreshInfo, freshInfo=[cardId=");
        sb6.append(bw2Var != null ? bw2Var.f395946d : null);
        sb6.append(", time=");
        sb6.append(bw2Var != null ? Long.valueOf(bw2Var.f395947e) : null);
        sb6.append(']');
        m2.j("RandomPickCardStorage", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("setTempCardFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
    }

    public static final void n(String str, String str2, int i16) {
        b0 b0Var;
        List listE;
        SnsMethodCalculate.markStartTimeMs("updateFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("updateFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return;
        }
        m2.j("RandomPickCardStorage", "updateFreshInfo, pageId=" + str + ", cardId=" + str2 + ", clickIndex=" + i16, null);
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("updateFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return;
        }
        bw2 bw2Var = new bw2();
        bw2Var.f395946d = str2;
        bw2Var.f395947e = kc.e();
        SnsMethodCalculate.markStartTimeMs("updateRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        try {
            b0Var = f348759a;
            listE = b0Var.e(str);
        } catch (Throwable th6) {
            pw3.p.c("RandomPickCardStorage", th6);
        }
        if (((ArrayList) listE).isEmpty()) {
            m2.e("RandomPickCardStorage", "updateRandomCardList, pageId is " + str + ", no local, freshInfo card id is " + bw2Var.f395946d, null);
            SnsMethodCalculate.markEndTimeMs("updateRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            SnsMethodCalculate.markEndTimeMs("updateFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        }
        m2.j("RandomPickCardStorage", "updateRandomCardList, pageId is " + str + ", freshInfo card id is " + bw2Var.f395946d, null);
        List listT0 = ph5.n0.T0(listE);
        b0Var.o(listT0, bw2Var, i16);
        b0Var.k(str, listT0);
        SnsMethodCalculate.markEndTimeMs("updateRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        SnsMethodCalculate.markEndTimeMs("updateFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
    }

    public final void a(Boolean bool, List list) {
        SnsMethodCalculate.markStartTimeMs("fixPreviewModePickStatus", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE) && f348760b != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                s sVar = (s) it.next();
                String strB = sVar.b();
                boolean z16 = false;
                if (strB != null) {
                    bw2 bw2Var = f348760b;
                    if (strB.equals(bw2Var != null ? bw2Var.f395946d : null)) {
                        z16 = true;
                    }
                }
                if (z16 && !sVar.g()) {
                    sVar.h(kc.e());
                    break;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("fixPreviewModePickStatus", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
    }

    public final String c(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getCardExtInfoKey", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        String str3 = g() + '_' + str + '_' + str2 + "_cardExtInfo";
        SnsMethodCalculate.markEndTimeMs("getCardExtInfoKey", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        return str3;
    }

    public final String d(String str) {
        SnsMethodCalculate.markStartTimeMs("getFreshListCacheKey", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        String str2 = g() + '_' + str + "_pickCardList";
        SnsMethodCalculate.markEndTimeMs("getFreshListCacheKey", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        return str2;
    }

    public final List e(String str) throws JSONException {
        JSONArray jSONArray;
        int i16;
        SnsMethodCalculate.markStartTimeMs("getLocalRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        String strD = d(str);
        String strE = rq3.o.e(strD);
        JSONObject jSONObject = null;
        m2.j("RandomPickCardStorage", "getLocalRandomCardList, key is " + strD + ", ret is " + strE, null);
        SnsMethodCalculate.markStartTimeMs("parseRandomCardListFromJson", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        ArrayList arrayList = new ArrayList();
        if (strE == null || strE.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("parseRandomCardListFromJson", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        } else {
            try {
                JSONArray jSONArray2 = new JSONArray(strE);
                int length = jSONArray2.length();
                int i17 = 0;
                while (i17 < length) {
                    Object obj = jSONArray2.get(i17);
                    JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : jSONObject;
                    if (jSONObject2 == null) {
                        jSONArray = jSONArray2;
                    } else {
                        String strOptString = jSONObject2.optString("cardId");
                        long jOptLong = jSONObject2.optLong("time");
                        int iOptInt = jSONObject2.optInt("xmlIndex");
                        int iOptInt2 = jSONObject2.optInt("showIndex");
                        jSONArray = jSONArray2;
                        String strOptString2 = jSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        if (!(strOptString == null || strOptString.length() == 0)) {
                            s sVar = new s();
                            i16 = length;
                            SnsMethodCalculate.markStartTimeMs("setCardId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
                            sVar.f348837b = strOptString;
                            SnsMethodCalculate.markEndTimeMs("setCardId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
                            sVar.h(jOptLong);
                            SnsMethodCalculate.markStartTimeMs("setXmlIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
                            sVar.f348839d = iOptInt;
                            SnsMethodCalculate.markEndTimeMs("setXmlIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
                            sVar.i(iOptInt2);
                            SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
                            sVar.f348836a = strOptString2;
                            SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
                            arrayList.add(sVar);
                            i17++;
                            jSONArray2 = jSONArray;
                            length = i16;
                            jSONObject = null;
                        }
                    }
                    i16 = length;
                    i17++;
                    jSONArray2 = jSONArray;
                    length = i16;
                    jSONObject = null;
                }
            } catch (Exception e16) {
                m2.e("RandomPickCardStorage", "parseRandomCardListFromJson, exp is " + e16 + ", str is " + strE, null);
            }
            SnsMethodCalculate.markEndTimeMs("parseRandomCardListFromJson", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        }
        SnsMethodCalculate.markEndTimeMs("getLocalRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        return arrayList;
    }

    public final List f(String pageId, List list, Boolean bool) {
        boolean z16;
        List listH;
        SnsMethodCalculate.markStartTimeMs("getUISortedDataList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        kotlin.jvm.internal.o.g(pageId, "pageId");
        if (list != null) {
            try {
                z16 = list.isEmpty();
            } catch (Throwable th6) {
                pw3.p.c("RandomPickCardStorage", th6);
                ArrayList arrayList = new ArrayList();
                SnsMethodCalculate.markEndTimeMs("getUISortedDataList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                return arrayList;
            }
        }
        if (z16) {
            ArrayList arrayList2 = new ArrayList();
            SnsMethodCalculate.markEndTimeMs("getUISortedDataList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return arrayList2;
        }
        ArrayList<s> arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            arrayList3.add(sVar.a(sVar));
        }
        b0 b0Var = f348759a;
        List listE = b0Var.e(pageId);
        if (listE.isEmpty()) {
            m2.j("RandomPickCardStorage", "getUISortedDataList, but localCardItemList is null or empty, maybe from share msg", null);
            for (s sVar2 : arrayList3) {
                if (sVar2.d() == -1) {
                    sVar2.i(sVar2.f());
                }
            }
            b0Var.a(bool, arrayList3);
            listH = b0Var.h(arrayList3);
        } else {
            b0Var.a(bool, listE);
            listH = b0Var.h(listE);
        }
        ArrayList<s> arrayList4 = new ArrayList();
        for (s sVar3 : ph5.n0.D0(listH, new a0())) {
            for (s sVar4 : arrayList3) {
                String strB = sVar3.b();
                if (strB != null && strB.equals(sVar4.b())) {
                    sVar4.h(sVar3.c());
                    sVar4.i(sVar3.d());
                    arrayList4.add(sVar4);
                }
            }
        }
        String str = "pageId=" + pageId + ' ';
        for (s sVar5 : arrayList4) {
            str = str + '[' + sVar5.b() + ", " + sVar5.e() + ", " + sVar5.c() + ", " + sVar5.f() + ", " + sVar5.d() + ']';
        }
        m2.j("RandomPickCardStorage", "getUISortedDataList = " + str, null);
        SnsMethodCalculate.markEndTimeMs("getUISortedDataList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        return arrayList4;
    }

    public final String g() {
        String uin;
        SnsMethodCalculate.markStartTimeMs("getUin", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        try {
            if (a3.q()) {
                uin = j1.b().j();
                kotlin.jvm.internal.o.f(uin, "getUinString(...)");
            } else {
                uin = AdLandingPagesProxy.getInstance().getUin();
                kotlin.jvm.internal.o.f(uin, "getUin(...)");
            }
        } catch (Throwable th6) {
            pw3.p.c("RandomPickCardStorage", th6);
            uin = "";
        }
        SnsMethodCalculate.markEndTimeMs("getUin", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        return uin;
    }

    public final List h(List list) {
        SnsMethodCalculate.markStartTimeMs("mergeShareHBCardFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        List arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            arrayList.add(sVar.a(sVar));
        }
        bw2 bw2Var = f348760b;
        if (bw2Var != null) {
            arrayList = ph5.n0.T0(arrayList);
            SnsMethodCalculate.markStartTimeMs("updateTmpFreshInfo$default", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            p(arrayList, bw2Var, false);
            SnsMethodCalculate.markEndTimeMs("updateTmpFreshInfo$default", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        }
        SnsMethodCalculate.markEndTimeMs("mergeShareHBCardFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        return arrayList;
    }

    public final String i(List list) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("randomCardListToJson", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        JSONArray jSONArray = new JSONArray();
        if (list == null || list.isEmpty()) {
            m2.e("RandomPickCardStorage", "randomCardListToJson, xmlList is null or empty", null);
            SnsMethodCalculate.markEndTimeMs("randomCardListToJson", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return "";
        }
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            s sVar = (s) obj;
            if (sVar != null) {
                String strB = sVar.b();
                if (!(strB == null || strB.length() == 0)) {
                    JSONObject jSONObject = new JSONObject();
                    String strB2 = sVar.b();
                    if (strB2 == null) {
                        strB2 = "";
                    }
                    jSONObject.put("cardId", strB2);
                    jSONObject.put("time", sVar.c());
                    jSONObject.put("xmlIndex", sVar.f());
                    jSONObject.put("showIndex", sVar.d());
                    jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, sVar.e());
                    jSONArray.put(jSONObject);
                }
            }
            i16 = i17;
        }
        String string = jSONArray.length() > 0 ? jSONArray.toString() : "";
        SnsMethodCalculate.markEndTimeMs("randomCardListToJson", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        return string;
    }

    public final void k(String str, List list) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("saveRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("saveRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return;
        }
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("saveRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return;
        }
        String strI = i(list);
        if (strI == null || strI.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("saveRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            return;
        }
        String strD = d(str);
        rq3.o.i(strD, strI);
        m2.j("RandomPickCardStorage", "saveRandomCardList, key is " + strD + ", ret is " + strI, null);
        SnsMethodCalculate.markEndTimeMs("saveRandomCardList", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
    }

    public final void m(s sVar, bw2 bw2Var, s sVar2, int i16) {
        SnsMethodCalculate.markStartTimeMs("swapShowIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        sVar.h(bw2Var.f395947e);
        sVar2.i(sVar.d());
        sVar.i(i16);
        SnsMethodCalculate.markEndTimeMs("swapShowIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(java.util.List r13, wq4.bw2 r14, int r15) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rr3.b0.o(java.util.List, wq4.bw2, int):void");
    }

    public final void p(List list, bw2 bw2Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateTmpFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
        Iterator it = list.iterator();
        s sVar = null;
        s sVar2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            s sVar3 = (s) it.next();
            if (!sVar3.g() && (sVar2 == null || sVar2.d() > sVar3.d())) {
                sVar2 = sVar3;
            }
            String strB = sVar3.b();
            if (strB != null && strB.equals(bw2Var.f395946d)) {
                sVar = sVar3;
            }
        }
        StringBuilder sb6 = new StringBuilder("updateTmpFreshInfo, pickedItem is ");
        sb6.append(sVar != null ? sVar.toString() : null);
        sb6.append(", firstNoPickItem is ");
        sb6.append(sVar2 != null ? sVar2.toString() : null);
        m2.j("RandomPickCardStorage", sb6.toString(), null);
        if (sVar != null && sVar.g()) {
            sVar.h(kc.e());
        } else {
            if (sVar2 == null) {
                SnsMethodCalculate.markEndTimeMs("updateTmpFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                return;
            }
            if (sVar == null) {
                SnsMethodCalculate.markEndTimeMs("updateTmpFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                return;
            }
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("swapShowIndexAndOverridePickedFlag", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
                int iD = sVar2.d();
                sVar.h(1L);
                sVar2.i(sVar.d());
                sVar.i(iD);
                SnsMethodCalculate.markEndTimeMs("swapShowIndexAndOverridePickedFlag", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
            } else {
                m(sVar, bw2Var, sVar2, sVar2.d());
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateTmpFreshInfo", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage");
    }
}
