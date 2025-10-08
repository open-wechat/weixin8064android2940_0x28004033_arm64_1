package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f156349a;

    @mx3.l1(flag = 2, resType = 2)
    private final List<String> imageUrls;

    public o0(List imageUrls, String productDesc) {
        kotlin.jvm.internal.o.g(imageUrls, "imageUrls");
        kotlin.jvm.internal.o.g(productDesc, "productDesc");
        this.imageUrls = imageUrls;
        this.f156349a = productDesc;
    }

    public static final o0 b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo$Companion");
        o0 o0Var = null;
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo$Companion");
        } else {
            ArrayList arrayList = new ArrayList();
            String strConcat = str.concat(".imageUrl");
            int i16 = 0;
            while (true) {
                if (i16 >= 3) {
                    break;
                }
                String str2 = (String) map.get(strConcat + (i16 != 0 ? String.valueOf(i16) : ""));
                String str3 = str2 != null ? str2 : "";
                if (!wk5.n0.K(str3)) {
                    arrayList.add(str3);
                }
                i16++;
            }
            String str4 = (String) map.get(str.concat(".productDesc"));
            o0 o0Var2 = new o0(arrayList, str4 != null ? str4 : "");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo$Companion");
            o0Var = o0Var2;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo");
        return o0Var;
    }

    public final List a() {
        SnsMethodCalculate.markStartTimeMs("getImageUrls", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo");
        List<String> list = this.imageUrls;
        SnsMethodCalculate.markEndTimeMs("getImageUrls", "com.tencent.mm.plugin.sns.storage.AdMultiProductsInfo");
        return list;
    }
}
