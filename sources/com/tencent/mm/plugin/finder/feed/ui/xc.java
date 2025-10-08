package com.tencent.mm.plugin.finder.feed.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class xc {

    /* renamed from: d, reason: collision with root package name */
    public static final xc f104885d;

    /* renamed from: e, reason: collision with root package name */
    public static final xc f104886e;

    /* renamed from: f, reason: collision with root package name */
    public static final xc f104887f;

    /* renamed from: g, reason: collision with root package name */
    public static final xc f104888g;

    /* renamed from: h, reason: collision with root package name */
    public static final xc f104889h;

    /* renamed from: i, reason: collision with root package name */
    public static final xc f104890i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ xc[] f104891m;

    static {
        xc xcVar = new xc("PUBLIC", 0, 1);
        f104885d = xcVar;
        xc xcVar2 = new xc("PARTIAL", 1, 2);
        f104886e = xcVar2;
        xc xcVar3 = new xc("CHARGE", 2, 3);
        f104887f = xcVar3;
        xc xcVar4 = new xc("PREHEARSAL", 3, 4);
        f104888g = xcVar4;
        xc xcVar5 = new xc("VIP_AND_SUPER_FANS", 4, 5);
        f104889h = xcVar5;
        xc xcVar6 = new xc("UNSELECTED", 5, 6);
        f104890i = xcVar6;
        xc[] xcVarArr = {xcVar, xcVar2, xcVar3, xcVar4, xcVar5, xcVar6};
        f104891m = xcVarArr;
        wh5.b.a(xcVarArr);
    }

    public xc(String str, int i16, int i17) {
    }

    public static xc valueOf(String str) {
        return (xc) Enum.valueOf(xc.class, str);
    }

    public static xc[] values() {
        return (xc[]) f104891m.clone();
    }
}
