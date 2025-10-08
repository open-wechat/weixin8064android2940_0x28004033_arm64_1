package com.tencent.mm.plugin.finder.live.plugin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class tv {

    /* renamed from: e, reason: collision with root package name */
    public static final tv f108460e;

    /* renamed from: f, reason: collision with root package name */
    public static final tv f108461f;

    /* renamed from: g, reason: collision with root package name */
    public static final tv f108462g;

    /* renamed from: h, reason: collision with root package name */
    public static final tv f108463h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ tv[] f108464i;

    /* renamed from: d, reason: collision with root package name */
    public final int f108465d;

    static {
        tv tvVar = new tv("PURCHASE_COUNT", 0, 1);
        f108460e = tvVar;
        tv tvVar2 = new tv("REWARD_HEAT", 1, 2);
        f108461f = tvVar2;
        tv tvVar3 = new tv("PREVIEW_LIVE_COUNT", 2, 3);
        f108462g = tvVar3;
        tv tvVar4 = new tv("NO_GIFT", 3, 4);
        f108463h = tvVar4;
        tv[] tvVarArr = {tvVar, tvVar2, tvVar3, tvVar4};
        f108464i = tvVarArr;
        wh5.b.a(tvVarArr);
    }

    public tv(String str, int i16, int i17) {
        this.f108465d = i17;
    }

    public static tv valueOf(String str) {
        return (tv) Enum.valueOf(tv.class, str);
    }

    public static tv[] values() {
        return (tv[]) f108464i.clone();
    }
}
