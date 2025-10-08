package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes4.dex */
public final class l1 {
    public l1(kotlin.jvm.internal.i iVar) {
    }

    public final m1 a(Map map, String str) {
        float fFloatValue;
        Float fE;
        Float fE2;
        t2 t2Var;
        Float fE3;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayState$Companion");
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayState$Companion");
            return null;
        }
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayState$Companion");
            return null;
        }
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayState$Companion");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String strConcat = str.concat(".tagInfoList.tagInfo");
        int i16 = 0;
        while (true) {
            String strValueOf = i16 != 0 ? String.valueOf(i16) : "";
            i16++;
            fFloatValue = 0.0f;
            if (!map.containsKey(strConcat + strValueOf)) {
                break;
            }
            String str2 = strConcat + strValueOf;
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.TagInfo$Companion");
            if (str2 == null) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.TagInfo$Companion");
                t2Var = null;
            } else {
                String str3 = (String) map.get(str2.concat(".tagIcon"));
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) map.get(str2.concat(".tagText"));
                String str5 = str4 != null ? str4 : "";
                String str6 = (String) map.get(str2.concat(".animationDuration"));
                t2Var = new t2(str3, str5, (str6 == null || (fE3 = wk5.g0.e(str6)) == null) ? 0.0f : fE3.floatValue());
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.TagInfo$Companion");
            }
            if (t2Var == null) {
                break;
            }
            arrayList.add(t2Var);
        }
        String str7 = (String) map.get(str.concat(".sectionBegin"));
        float fFloatValue2 = (str7 == null || (fE2 = wk5.g0.e(str7)) == null) ? 0.0f : fE2.floatValue();
        String str8 = (String) map.get(str.concat(".sectionEnd"));
        if (str8 != null && (fE = wk5.g0.e(str8)) != null) {
            fFloatValue = fE.floatValue();
        }
        m1 m1Var = new m1(arrayList, fFloatValue2, fFloatValue);
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayState$Companion");
        return m1Var;
    }

    public final void b(m1 m1Var) {
        SnsMethodCalculate.markStartTimeMs("preload", "com.tencent.mm.plugin.sns.storage.PlayState$Companion");
        kotlin.jvm.internal.o.g(m1Var, "<this>");
        for (t2 t2Var : m1Var.a()) {
            if (t2Var != null) {
                String strA = t2Var.a();
                bv3.m.d(strA == null ? "" : strA, new k1(strA));
            }
        }
        SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.storage.PlayState$Companion");
    }
}
