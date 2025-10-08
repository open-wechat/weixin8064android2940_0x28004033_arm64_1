package com.tencent.mm.plugin.appbrand.service;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a0 f83452e;

    /* renamed from: f, reason: collision with root package name */
    public static final a0 f83453f;

    /* renamed from: g, reason: collision with root package name */
    public static final a0 f83454g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a0[] f83455h;

    /* renamed from: d, reason: collision with root package name */
    public final int f83456d;

    static {
        a0 a0Var = new a0("ForwardButton", 0, 1);
        a0 a0Var2 = new a0("ImgMsgBadge", 1, 2);
        a0 a0Var3 = new a0("ImageGalleryLaunchButton", 2, 3);
        f83452e = a0Var3;
        a0 a0Var4 = new a0("ImageGalleryLaunchButtonBubble", 3, 4);
        f83453f = a0Var4;
        a0 a0Var5 = new a0("ImageGalleryActionSheetMenu", 4, 5);
        f83454g = a0Var5;
        a0[] a0VarArr = {a0Var, a0Var2, a0Var3, a0Var4, a0Var5};
        f83455h = a0VarArr;
        wh5.b.a(a0VarArr);
    }

    public a0(String str, int i16, int i17) {
        this.f83456d = i17;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f83455h.clone();
    }
}
