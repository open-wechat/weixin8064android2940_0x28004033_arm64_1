package com.tencent.mm.plugin.finder.live.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class xj {

    /* renamed from: d, reason: collision with root package name */
    public static final xj f113635d;

    /* renamed from: e, reason: collision with root package name */
    public static final xj f113636e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ xj[] f113637f;

    static {
        xj xjVar = new xj("UP", 0);
        f113635d = xjVar;
        xj xjVar2 = new xj("DOWN", 1);
        f113636e = xjVar2;
        xj[] xjVarArr = {xjVar, xjVar2, new xj("LEFT", 2), new xj("RIGHT", 3)};
        f113637f = xjVarArr;
        wh5.b.a(xjVarArr);
    }

    public xj(String str, int i16) {
    }

    public static xj valueOf(String str) {
        return (xj) Enum.valueOf(xj.class, str);
    }

    public static xj[] values() {
        return (xj[]) f113637f.clone();
    }
}
