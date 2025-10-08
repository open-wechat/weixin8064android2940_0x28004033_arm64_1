package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final List f156313a = new LinkedList();

    public l a(String str, Map map, String str2) {
        String str3;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdFeedbackInfo");
        String str4 = str2 + ".adxml.feedbackInfo.feedbackList.item";
        int i16 = 0;
        while (true) {
            if (i16 > 0) {
                str3 = str4 + i16;
            } else {
                str3 = str4;
            }
            String str5 = str3 + ".url";
            if (map.get(str5) == null || ((String) map.get(str5)).length() <= 0) {
                break;
            }
            m mVar = new m();
            String str6 = (String) map.get(str5);
            boolean z16 = x8.f182599a;
            if (str6 == null) {
                str6 = "";
            }
            mVar.f156319d = str6;
            String str7 = (String) map.get(str3 + ".Wording.zh");
            if (str7 == null) {
                str7 = "";
            }
            mVar.f156316a = str7;
            String str8 = (String) map.get(str3 + ".Wording.en");
            if (str8 == null) {
                str8 = "";
            }
            mVar.f156317b = str8;
            String str9 = (String) map.get(str3 + ".Wording.tw");
            mVar.f156318c = str9 != null ? str9 : "";
            if (mVar.f156316a.length() + mVar.f156317b.length() + mVar.f156318c.length() > 0) {
                ((LinkedList) this.f156313a).add(mVar);
            }
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdFeedbackInfo");
        return this;
    }
}
