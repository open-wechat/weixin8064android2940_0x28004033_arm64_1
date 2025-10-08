package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class xf {

    /* renamed from: d, reason: collision with root package name */
    public static final xf f125313d;

    /* renamed from: e, reason: collision with root package name */
    public static final xf f125314e;

    /* renamed from: f, reason: collision with root package name */
    public static final xf f125315f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ xf[] f125316g;

    static {
        xf xfVar = new xf("Card", 0);
        f125313d = xfVar;
        xf xfVar2 = new xf("Trans", 1);
        f125314e = xfVar2;
        xf xfVar3 = new xf("Capsule", 2);
        f125315f = xfVar3;
        xf[] xfVarArr = {xfVar, xfVar2, xfVar3};
        f125316g = xfVarArr;
        wh5.b.a(xfVarArr);
    }

    public xf(String str, int i16) {
    }

    public static xf valueOf(String str) {
        return (xf) Enum.valueOf(xf.class, str);
    }

    public static xf[] values() {
        return (xf[]) f125316g.clone();
    }
}
