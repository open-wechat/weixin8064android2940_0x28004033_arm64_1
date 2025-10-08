package com.tencent.mm.plugin.finder.live.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class yb {

    /* renamed from: d, reason: collision with root package name */
    public static final yb f110421d;

    /* renamed from: e, reason: collision with root package name */
    public static final yb f110422e;

    /* renamed from: f, reason: collision with root package name */
    public static final yb f110423f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ yb[] f110424g;

    static {
        yb ybVar = new yb("Big", 0);
        f110421d = ybVar;
        yb ybVar2 = new yb("Mid", 1);
        f110422e = ybVar2;
        yb ybVar3 = new yb("Mini", 2);
        f110423f = ybVar3;
        yb[] ybVarArr = {ybVar, ybVar2, ybVar3};
        f110424g = ybVarArr;
        wh5.b.a(ybVarArr);
    }

    public yb(String str, int i16) {
    }

    public static yb valueOf(String str) {
        return (yb) Enum.valueOf(yb.class, str);
    }

    public static yb[] values() {
        return (yb[]) f110424g.clone();
    }
}
