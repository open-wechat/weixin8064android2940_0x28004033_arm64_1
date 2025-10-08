package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f161241d;

    /* renamed from: e, reason: collision with root package name */
    public static final c1 f161242e;

    /* renamed from: f, reason: collision with root package name */
    public static final c1 f161243f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c1[] f161244g;

    static {
        c1 c1Var = new c1("Group", 0);
        f161241d = c1Var;
        c1 c1Var2 = new c1("Private", 1);
        f161242e = c1Var2;
        c1 c1Var3 = new c1("Error", 2);
        f161243f = c1Var3;
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView$State");
        c1[] c1VarArr = {c1Var, c1Var2, c1Var3};
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView$State");
        f161244g = c1VarArr;
        wh5.b.a(c1VarArr);
    }

    public c1(String str, int i16) {
    }

    public static c1 valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView$State");
        c1 c1Var = (c1) Enum.valueOf(c1.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView$State");
        return c1Var;
    }

    public static c1[] values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView$State");
        c1[] c1VarArr = (c1[]) f161244g.clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView$State");
        return c1VarArr;
    }
}
