package com.tencent.mm.plugin.finder.live.plugin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class sn {

    /* renamed from: d, reason: collision with root package name */
    public static final sn f108302d;

    /* renamed from: e, reason: collision with root package name */
    public static final sn f108303e;

    /* renamed from: f, reason: collision with root package name */
    public static final sn f108304f;

    /* renamed from: g, reason: collision with root package name */
    public static final sn f108305g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ sn[] f108306h;

    static {
        sn snVar = new sn("OK", 0);
        f108302d = snVar;
        sn snVar2 = new sn("NETWORK", 1);
        f108303e = snVar2;
        sn snVar3 = new sn("WECOIN", 2);
        f108304f = snVar3;
        sn snVar4 = new sn("COMBO_ERR", 3);
        f108305g = snVar4;
        sn[] snVarArr = {snVar, snVar2, snVar3, snVar4};
        f108306h = snVarArr;
        wh5.b.a(snVarArr);
    }

    public sn(String str, int i16) {
    }

    public static sn valueOf(String str) {
        return (sn) Enum.valueOf(sn.class, str);
    }

    public static sn[] values() {
        return (sn[]) f108306h.clone();
    }
}
