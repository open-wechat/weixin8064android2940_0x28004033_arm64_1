package com.tencent.mm.plugin.finder.viewmodel.component;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class js {

    /* renamed from: d, reason: collision with root package name */
    public static final js f126801d;

    /* renamed from: e, reason: collision with root package name */
    public static final js f126802e;

    /* renamed from: f, reason: collision with root package name */
    public static final js f126803f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ js[] f126804g;

    static {
        js jsVar = new js("Exposuer", 0);
        f126801d = jsVar;
        js jsVar2 = new js("Click", 1);
        f126802e = jsVar2;
        js jsVar3 = new js("EndExposuer", 2);
        f126803f = jsVar3;
        js[] jsVarArr = {jsVar, jsVar2, jsVar3};
        f126804g = jsVarArr;
        wh5.b.a(jsVarArr);
    }

    public js(String str, int i16) {
    }

    public static js valueOf(String str) {
        return (js) Enum.valueOf(js.class, str);
    }

    public static js[] values() {
        return (js[]) f126804g.clone();
    }
}
