package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import wq4.q84;

/* loaded from: classes4.dex */
public final class a0 {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public final b0 a(Map map, String str) {
        n1 n1Var;
        j1 j1Var;
        m1 m1VarA;
        m1 m1VarA2;
        m1 m1VarA3;
        Float fE;
        Float fE2;
        Float fE3;
        Float fE4;
        Integer numG;
        Integer numG2;
        z zVar;
        Float fE5;
        Float fE6;
        Integer numG3;
        Integer numG4;
        Integer numG5;
        Integer numG6;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo$Companion");
        w0 w0Var = null;
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo$Companion");
            return null;
        }
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo$Companion");
            return null;
        }
        String str2 = (String) map.get(str.concat(".mediaType"));
        if (str2 == null) {
            str2 = "";
        }
        String strConcat = str.concat(".alphaVideoInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo$Companion");
        if (strConcat == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo$Companion");
        } else {
            f1 f1Var = f1.f156255a;
            q84 q84VarA = f1Var.a(strConcat.concat(".media"), map);
            q84 q84VarA2 = f1Var.a(strConcat.concat(".oneToOneHighMedia"), map);
            q84 q84VarA3 = f1Var.a(strConcat.concat(".oneToOneLowMedia"), map);
            String strConcat2 = strConcat.concat(".playModeInfo");
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayModeInfo$Companion");
            if (strConcat2 == null) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayModeInfo$Companion");
                j1Var = null;
            } else {
                String str3 = (String) map.get(strConcat2.concat(".playMode"));
                int iIntValue = (str3 == null || (numG = wk5.h0.g(str3)) == null) ? 0 : numG.intValue();
                String str4 = (String) map.get(strConcat2.concat(".startOffset"));
                float fFloatValue = (str4 == null || (fE4 = wk5.g0.e(str4)) == null) ? 0.0f : fE4.floatValue();
                String str5 = (String) map.get(strConcat2.concat(".loopStartTime"));
                float fFloatValue2 = (str5 == null || (fE3 = wk5.g0.e(str5)) == null) ? 0.0f : fE3.floatValue();
                String str6 = (String) map.get(strConcat2.concat(".loopEndTime"));
                float fFloatValue3 = (str6 == null || (fE2 = wk5.g0.e(str6)) == null) ? 0.0f : fE2.floatValue();
                if (iIntValue == 1) {
                    String strConcat3 = strConcat2.concat(".playStateInfo");
                    SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayStateInfo$Companion");
                    if (strConcat3 == null) {
                        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayStateInfo$Companion");
                    } else {
                        String str7 = (String) map.get(strConcat3.concat(".breakHideDuration"));
                        float fFloatValue4 = (str7 == null || (fE = wk5.g0.e(str7)) == null) ? 0.0f : fE.floatValue();
                        l1 l1Var = m1.f156321d;
                        m1 m1VarA4 = l1Var.a(map, strConcat3.concat(".breakState"));
                        if (m1VarA4 == null || (m1VarA = l1Var.a(map, strConcat3.concat(".stopState"))) == null || (m1VarA2 = l1Var.a(map, strConcat3.concat(".likeState"))) == null || (m1VarA3 = l1Var.a(map, strConcat3.concat(".commentState"))) == null) {
                            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayStateInfo$Companion");
                        } else {
                            n1 n1Var2 = new n1(fFloatValue4, m1VarA4, m1VarA, m1VarA2, m1VarA3, l1Var.a(map, strConcat3.concat(".cancelLikeState")));
                            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayStateInfo$Companion");
                            n1Var = n1Var2;
                            j1Var = new j1(iIntValue, fFloatValue, fFloatValue2, fFloatValue3, n1Var);
                            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayModeInfo$Companion");
                        }
                    }
                    n1Var = null;
                    j1Var = new j1(iIntValue, fFloatValue, fFloatValue2, fFloatValue3, n1Var);
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayModeInfo$Companion");
                } else {
                    n1Var = null;
                    j1Var = new j1(iIntValue, fFloatValue, fFloatValue2, fFloatValue3, n1Var);
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.PlayModeInfo$Companion");
                }
            }
            if (j1Var == null) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo$Companion");
                w0Var = null;
            } else {
                String str8 = (String) map.get(strConcat.concat(".videoCompositeType"));
                w0Var = new w0(q84VarA, q84VarA2, q84VarA3, j1Var, (str8 == null || (numG2 = wk5.h0.g(str8)) == null) ? 0 : numG2.intValue());
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo$Companion");
            }
        }
        if (w0Var == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo$Companion");
            return null;
        }
        String strConcat4 = str.concat(".clickInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo$Companion");
        if (strConcat4 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo$Companion");
            zVar = null;
        } else {
            String str9 = (String) map.get(strConcat4.concat(".areaLeft"));
            int iIntValue2 = (str9 == null || (numG6 = wk5.h0.g(str9)) == null) ? 0 : numG6.intValue();
            String str10 = (String) map.get(strConcat4.concat(".areaTop"));
            int iIntValue3 = (str10 == null || (numG5 = wk5.h0.g(str10)) == null) ? 0 : numG5.intValue();
            String str11 = (String) map.get(strConcat4.concat(".areaWidth"));
            int iIntValue4 = (str11 == null || (numG4 = wk5.h0.g(str11)) == null) ? 0 : numG4.intValue();
            String str12 = (String) map.get(strConcat4.concat(".areaHeight"));
            int iIntValue5 = (str12 == null || (numG3 = wk5.h0.g(str12)) == null) ? 0 : numG3.intValue();
            String str13 = (String) map.get(strConcat4.concat(".clickStartTime"));
            float fFloatValue5 = (str13 == null || (fE6 = wk5.g0.e(str13)) == null) ? 0.0f : fE6.floatValue();
            String str14 = (String) map.get(strConcat4.concat(".clickEndTime"));
            zVar = new z(iIntValue2, iIntValue3, iIntValue4, iIntValue5, fFloatValue5, (str14 == null || (fE5 = wk5.g0.e(str14)) == null) ? 0.0f : fE5.floatValue(), AdClickActionInfo.f(map, strConcat4.concat(".clickActionInfo")));
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo$Companion");
        }
        if (zVar == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo$Companion");
            return null;
        }
        b0 b0Var = new b0(str2, w0Var, zVar);
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo$Companion");
        return b0Var;
    }
}
