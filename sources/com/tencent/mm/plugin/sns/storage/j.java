package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final List f156295a = new ArrayList();

    public j a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagInfo");
        int i16 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(ADXml.PRE_KEY_CARD_TAG_LIST);
            sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
            String string = sb6.toString();
            if (!map.containsKey(string)) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagInfo");
                return this;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ADXml", "card ad tag %s", map.get(string));
            if (!x8.K0((String) map.get(string))) {
                k kVar = new k();
                String str2 = (String) map.get(string);
                if (str2 == null) {
                    str2 = "";
                }
                kVar.f156303a = str2;
                Object obj = string + ADXml.SUFF_KEY_CARD_TAG_ICON_LIGHT_MODE_URL;
                Object obj2 = string + ADXml.SUFF_KEY_CARD_TAG_ICON_DARK_MODE_URL;
                Object obj3 = string + ADXml.SUFF_KEY_CARD_TAG_BACKGROUND_LIGHT_MODE_COLOR;
                Object obj4 = string + ADXml.SUFF_KEY_CARD_TAG_BACKGROUND_DARK_MODE_COLOR;
                Object obj5 = string + ADXml.SUFF_KEY_CARD_TAG_CONTENT_LIGHT_MODE_COLOR;
                Object obj6 = string + ADXml.SUFF_KEY_CARD_TAG_CONTENT_DARK_MODE_COLOR;
                String str3 = (String) map.get(obj);
                if (str3 == null) {
                    str3 = "";
                }
                kVar.f156304b = str3;
                String str4 = (String) map.get(obj2);
                if (str4 == null) {
                    str4 = "";
                }
                kVar.f156305c = str4;
                String str5 = (String) map.get(obj3);
                if (str5 == null) {
                    str5 = "";
                }
                kVar.f156306d = str5;
                String str6 = (String) map.get(obj4);
                if (str6 == null) {
                    str6 = "";
                }
                kVar.f156307e = str6;
                String str7 = (String) map.get(obj5);
                if (str7 == null) {
                    str7 = "";
                }
                kVar.f156308f = str7;
                String str8 = (String) map.get(obj6);
                kVar.f156309g = str8 != null ? str8 : "";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ADXml", "Tag content = ", kVar.f156303a + ", Tag light iconUrl = " + kVar.f156304b + ", Tag dark iconUrl = " + kVar.f156305c + ", Tag background light color = " + kVar.f156306d + ", Tag background dark color = " + kVar.f156307e + ", Tag content light color = " + kVar.f156308f + ", Tag content dark color = " + kVar.f156309g);
                ((ArrayList) this.f156295a).add(kVar);
            }
            i16++;
        }
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagInfo");
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagInfo");
            return false;
        }
        boolean zEquals = Objects.equals(this.f156295a, ((j) obj).f156295a);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagInfo");
        return zEquals;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagInfo");
        int iHash = Objects.hash(this.f156295a);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.storage.ADXml$AdCardTagInfo");
        return iHash;
    }
}
