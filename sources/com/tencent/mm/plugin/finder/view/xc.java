package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class xc {

    /* renamed from: d, reason: collision with root package name */
    public static final xc f125307d;

    /* renamed from: e, reason: collision with root package name */
    public static final xc f125308e;

    /* renamed from: f, reason: collision with root package name */
    public static final xc f125309f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ xc[] f125310g;

    static {
        xc xcVar = new xc("Invalid", 0);
        f125307d = xcVar;
        xc xcVar2 = new xc("Idle", 1);
        f125308e = xcVar2;
        xc xcVar3 = new xc("Processing", 2);
        f125309f = xcVar3;
        xc[] xcVarArr = {xcVar, xcVar2, xcVar3};
        f125310g = xcVarArr;
        wh5.b.a(xcVarArr);
    }

    public xc(String str, int i16) {
    }

    public static xc valueOf(String str) {
        return (xc) Enum.valueOf(xc.class, str);
    }

    public static xc[] values() {
        return (xc[]) f125310g.clone();
    }
}
