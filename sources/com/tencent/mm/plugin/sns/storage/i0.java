package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import wq4.q84;

/* loaded from: classes4.dex */
public final class i0 {

    /* renamed from: a */
    public final int f156292a;

    @mx3.k1(resType = 5)
    private final AdClickActionInfo clickActionInfo;

    @mx3.l1
    private final List<b1> gridItems;

    public i0(AdClickActionInfo clickActionInfo, List gridItems, int i16) {
        kotlin.jvm.internal.o.g(clickActionInfo, "clickActionInfo");
        kotlin.jvm.internal.o.g(gridItems, "gridItems");
        this.clickActionInfo = clickActionInfo;
        this.gridItems = gridItems;
        this.f156292a = i16;
    }

    public static final i0 d(Map map, String str) {
        b1 b1Var;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo$Companion");
        i0 i0Var = null;
        if (map != null && str != null) {
            ArrayList arrayList = new ArrayList();
            String strConcat = str.concat(".gridItems.item");
            int i16 = 0;
            while (true) {
                if (i16 >= 3) {
                    i0 i0Var2 = new i0(AdClickActionInfo.f(map, str.concat(".clickActionInfo")), arrayList, x8.O((String) map.get(str.concat(".displayMode")), 0));
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo$Companion");
                    i0Var = i0Var2;
                    break;
                }
                String str2 = strConcat + (i16 != 0 ? String.valueOf(i16) : "");
                SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.GridItemInfo$Companion");
                q84 q84VarA = f1.f156255a.a(str2 + ".media", map);
                if (q84VarA == null) {
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.GridItemInfo$Companion");
                    b1Var = null;
                } else {
                    q84VarA.N = true;
                    b1Var = new b1(q84VarA, AdClickActionInfo.f(map, str2 + ".clickActionInfo"));
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.GridItemInfo$Companion");
                }
                if (b1Var == null) {
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo$Companion");
                    break;
                }
                arrayList.add(b1Var);
                i16++;
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo");
        return i0Var;
    }

    public final AdClickActionInfo a() {
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo");
        AdClickActionInfo adClickActionInfo = this.clickActionInfo;
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo");
        return adClickActionInfo;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getDisplayMode", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo");
        SnsMethodCalculate.markEndTimeMs("getDisplayMode", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo");
        return this.f156292a;
    }

    public final List c() {
        SnsMethodCalculate.markStartTimeMs("getGridItems", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo");
        List<b1> list = this.gridItems;
        SnsMethodCalculate.markEndTimeMs("getGridItems", "com.tencent.mm.plugin.sns.storage.AdCombinedGridInfo");
        return list;
    }
}
