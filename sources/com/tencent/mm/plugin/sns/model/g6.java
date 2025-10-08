package com.tencent.mm.plugin.sns.model;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.api.EmotionStrategyInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wq4.bx5;

/* loaded from: classes4.dex */
public final class g6 {

    /* renamed from: a, reason: collision with root package name */
    public static final g6 f154420a = new g6();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f154421b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f154422c = new LinkedHashMap();

    public final void a(String key, List list) {
        SnsMethodCalculate.markStartTimeMs("addEmotionSafeStrategyInfoListOnPost", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        kotlin.jvm.internal.o.g(key, "key");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmotionStrategyInfo emotionStrategyInfo = (EmotionStrategyInfo) it.next();
                bx5 bx5Var = new bx5();
                bx5Var.f395977d = emotionStrategyInfo.f50553d;
                bx5Var.f395978e = emotionStrategyInfo.f50554e;
                arrayList.add(bx5Var);
            }
        }
        f154422c.put(key, arrayList);
        SnsMethodCalculate.markEndTimeMs("addEmotionSafeStrategyInfoListOnPost", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
    }

    public final List b(String path) {
        SnsMethodCalculate.markStartTimeMs("getEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        kotlin.jvm.internal.o.g(path, "path");
        Map map = f154421b;
        if (((LinkedHashMap) map).get(path) == null) {
            map.put(path, new ArrayList());
        }
        Object obj = ((LinkedHashMap) map).get(path);
        kotlin.jvm.internal.o.d(obj);
        List list = (List) obj;
        SnsMethodCalculate.markEndTimeMs("getEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        return list;
    }

    public final void c(String path, Bundle bundle, String str) {
        SnsMethodCalculate.markStartTimeMs("putEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        kotlin.jvm.internal.o.g(path, "path");
        if (bundle == null || x8.K0(str) || x8.K0(path)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsPostSafeStrategyDataHelper", "putEmotionSafeStrategyInfoList: failed, arguments error", null);
            SnsMethodCalculate.markEndTimeMs("putEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
            return;
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList();
        }
        SnsMethodCalculate.markStartTimeMs("putEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        ArrayList arrayList = new ArrayList();
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            Parcelable parcelable = (Parcelable) it.next();
            if (parcelable instanceof EmotionStrategyInfo) {
                arrayList.add(parcelable);
            }
        }
        SnsMethodCalculate.markStartTimeMs("putEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        f154421b.put(path, arrayList);
        arrayList.size();
        SnsMethodCalculate.markEndTimeMs("putEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        SnsMethodCalculate.markEndTimeMs("putEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        SnsMethodCalculate.markEndTimeMs("putEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
    }

    public final void d(String oldKey, String newKey) {
        SnsMethodCalculate.markStartTimeMs("updateKeyAndMoveEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
        kotlin.jvm.internal.o.g(oldKey, "oldKey");
        kotlin.jvm.internal.o.g(newKey, "newKey");
        Map map = f154421b;
        Collection arrayList = (List) ((LinkedHashMap) map).get(oldKey);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        map.put(newKey, arrayList);
        map.put(oldKey, new ArrayList());
        SnsMethodCalculate.markEndTimeMs("updateKeyAndMoveEmotionSafeStrategyInfoList", "com.tencent.mm.plugin.sns.model.SnsPostSafeStrategyDataHelper");
    }
}
