package com.tencent.mm.plugin.finder.live.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class lc {

    /* renamed from: d, reason: collision with root package name */
    public static final lc f110104d;

    /* renamed from: e, reason: collision with root package name */
    public static final lc f110105e;

    /* renamed from: f, reason: collision with root package name */
    public static final lc f110106f;

    /* renamed from: g, reason: collision with root package name */
    public static final lc f110107g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ lc[] f110108h;

    static {
        lc lcVar = new lc("DISABLE", 0);
        f110104d = lcVar;
        lc lcVar2 = new lc("DOING", 1);
        f110105e = lcVar2;
        lc lcVar3 = new lc("FORBIDDEN", 2);
        f110106f = lcVar3;
        lc lcVar4 = new lc("DONE", 3);
        f110107g = lcVar4;
        lc[] lcVarArr = {lcVar, lcVar2, lcVar3, lcVar4};
        f110108h = lcVarArr;
        wh5.b.a(lcVarArr);
    }

    public lc(String str, int i16) {
    }

    public static lc valueOf(String str) {
        return (lc) Enum.valueOf(lc.class, str);
    }

    public static lc[] values() {
        return (lc[]) f110108h.clone();
    }
}
