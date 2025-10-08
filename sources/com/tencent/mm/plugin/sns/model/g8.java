package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum g8 {
    STATE_ERROR,
    STATE_OK,
    STATE_FALSE;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.model.UploadManager$MediaState");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.model.UploadManager$MediaState");
    }

    public static g8 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.UploadManager$MediaState");
        g8 g8Var = (g8) Enum.valueOf(g8.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.model.UploadManager$MediaState");
        return g8Var;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static g8[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.model.UploadManager$MediaState");
        g8[] g8VarArr = (g8[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.model.UploadManager$MediaState");
        return g8VarArr;
    }
}
