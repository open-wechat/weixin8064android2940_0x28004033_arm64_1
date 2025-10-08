package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum z1 {
    IMG_SCENE_NONE,
    IMG_SCENE_SNSUSER;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$IMG_SCENE");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$IMG_SCENE");
    }

    public static z1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$IMG_SCENE");
        z1 z1Var = (z1) Enum.valueOf(z1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$IMG_SCENE");
        return z1Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static z1[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$IMG_SCENE");
        z1[] z1VarArr = (z1[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$IMG_SCENE");
        return z1VarArr;
    }
}
