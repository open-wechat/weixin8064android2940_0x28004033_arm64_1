package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o1[] f156350d;

    static {
        o1 o1Var = new o1("StringPag", 0);
        o1 o1Var2 = new o1("StringImage", 1);
        o1 o1Var3 = new o1("ClickAction", 2);
        o1 o1Var4 = new o1("MediaThumb", 3);
        o1 o1Var5 = new o1("MediaOnlineVideo", 4);
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.storage.PreloadType");
        o1[] o1VarArr = {o1Var, o1Var2, o1Var3, o1Var4, o1Var5};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.storage.PreloadType");
        f156350d = o1VarArr;
        wh5.b.a(o1VarArr);
    }

    public o1(String str, int i16) {
    }

    public static o1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.storage.PreloadType");
        o1 o1Var = (o1) Enum.valueOf(o1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.storage.PreloadType");
        return o1Var;
    }

    public static o1[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.storage.PreloadType");
        o1[] o1VarArr = (o1[]) f156350d.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.storage.PreloadType");
        return o1VarArr;
    }
}
