package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f156237a;

    /* renamed from: b, reason: collision with root package name */
    public final List f156238b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f156239c;

    /* renamed from: d, reason: collision with root package name */
    public final String f156240d;

    /* renamed from: e, reason: collision with root package name */
    public final String f156241e;

    /* renamed from: f, reason: collision with root package name */
    public final String f156242f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f156243g;

    public d() {
        this.f156237a = 0;
        this.f156238b = new ArrayList();
        this.f156239c = new HashMap();
        this.f156240d = "";
        this.f156241e = "";
        this.f156242f = "";
        this.f156243g = false;
    }

    public List a() {
        SnsMethodCalculate.markStartTimeMs("getReasonList", "com.tencent.mm.plugin.sns.storage.ADInfo$AdUnlikeInfo");
        String strF = com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a);
        if (!"zh_CN".equals(strF) && !"zh_TW".equals(strF) && !"zh_HK".equals(strF)) {
            strF = "en";
        }
        Map map = this.f156239c;
        if (!((HashMap) map).containsKey(strF)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) this.f156238b).iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                if ("zh_CN".equals(strF) && !x8.K0(cVar.f156227a)) {
                    arrayList.add(cVar);
                } else if (("zh_TW".equals(strF) || "zh_HK".equals(strF)) && !x8.K0(cVar.f156228b)) {
                    arrayList.add(cVar);
                } else if ("en".equals(strF) && !x8.K0(cVar.f156229c)) {
                    arrayList.add(cVar);
                }
            }
            ((HashMap) map).put(strF, arrayList);
        }
        List list = (List) ((HashMap) map).get(strF);
        SnsMethodCalculate.markEndTimeMs("getReasonList", "com.tencent.mm.plugin.sns.storage.ADInfo$AdUnlikeInfo");
        return list;
    }

    public d(Map map, String str) {
        this.f156237a = 0;
        this.f156238b = new ArrayList();
        this.f156239c = new HashMap();
        this.f156240d = "";
        this.f156241e = "";
        this.f156242f = "";
        this.f156243g = false;
        String str2 = str + ".dislikeInfo.ReasonList";
        int i16 = 0;
        while (true) {
            String str3 = str2 + ".Reason";
            if (i16 > 0) {
                str3 = str3 + i16;
            }
            if (map.get(str3 + ".ReasonId") == null) {
                break;
            }
            List list = this.f156238b;
            String str4 = (String) map.get(str3 + ".Wording.zh");
            boolean z16 = x8.f182599a;
            str4 = str4 == null ? "" : str4;
            String str5 = (String) map.get(str3 + ".Wording.tw");
            str5 = str5 == null ? "" : str5;
            String str6 = (String) map.get(str3 + ".Wording.en");
            if (str6 == null) {
                str6 = "";
            }
            list.add(new c(str4, str5, str6, x8.D1((String) map.get(str3 + ".ReasonId"), 0)));
            i16++;
        }
        this.f156237a = x8.D1((String) map.get(str + ".dislikeInfo.unReceiveAdInterval"), 0);
        String str7 = (String) map.get(str + ".dislikeInfo.forbidClickReason.zh");
        this.f156240d = str7 == null ? "" : str7;
        String str8 = (String) map.get(str + ".dislikeInfo.forbidClickReason.tw");
        this.f156241e = str8 == null ? "" : str8;
        String str9 = (String) map.get(str + ".dislikeInfo.forbidClickReason.en");
        this.f156242f = str9 != null ? str9 : "";
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".dislikeInfo.useNewStyle");
        this.f156243g = x8.D1((String) map.get(sb6.toString()), 0) == 1;
    }
}
