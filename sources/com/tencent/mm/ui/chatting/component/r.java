package com.tencent.mm.ui.chatting.component;

import com.tencent.liteav.TXLiteAVCode;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class r {

    /* renamed from: f, reason: collision with root package name */
    public static final r f188022f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f188023g;

    /* renamed from: h, reason: collision with root package name */
    public static final r f188024h;

    /* renamed from: i, reason: collision with root package name */
    public static final r f188025i;

    /* renamed from: m, reason: collision with root package name */
    public static final r f188026m;

    /* renamed from: n, reason: collision with root package name */
    public static final r f188027n;

    /* renamed from: o, reason: collision with root package name */
    public static final r f188028o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ r[] f188029p;

    /* renamed from: d, reason: collision with root package name */
    public final int f188030d;

    /* renamed from: e, reason: collision with root package name */
    public final int f188031e;

    static {
        r rVar = new r("Update", 0, 1007, 1008);
        f188022f = rVar;
        r rVar2 = new r("Dynamic", 1, 1007, 1008);
        f188023g = rVar2;
        r rVar3 = new r("Finder", 2, TXLiteAVCode.WARNING_MICROPHONE_IS_OCCUPIED, TXLiteAVCode.WARNING_MICROPHONE_IS_OCCUPIED);
        f188024h = rVar3;
        r rVar4 = new r("OpenSdk", 3, 1036, 1036);
        f188025i = rVar4;
        r rVar5 = new r("WithShareTicket", 4, 1044, 1044);
        f188026m = rVar5;
        r rVar6 = new r("Normal", 5, 1007, 1008);
        f188027n = rVar6;
        r rVar7 = new r("Profile", 6, 1000, 1000);
        f188028o = rVar7;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7};
        f188029p = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16, int i17, int i18) {
        this.f188030d = i17;
        this.f188031e = i18;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f188029p.clone();
    }
}
