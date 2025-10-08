package com.tencent.mm.plugin.finder.live.plugin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ns {

    /* renamed from: e, reason: collision with root package name */
    public static final ns f107637e;

    /* renamed from: f, reason: collision with root package name */
    public static final ns f107638f;

    /* renamed from: g, reason: collision with root package name */
    public static final ns f107639g;

    /* renamed from: h, reason: collision with root package name */
    public static final ns f107640h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ ns[] f107641i;

    /* renamed from: d, reason: collision with root package name */
    public final int f107642d;

    static {
        ns nsVar = new ns("PURCHASE_COUNT", 0, 1);
        f107637e = nsVar;
        ns nsVar2 = new ns("REWARD_HEAT", 1, 2);
        f107638f = nsVar2;
        ns nsVar3 = new ns("PREVIEW_LIVE_COUNT", 2, 3);
        f107639g = nsVar3;
        ns nsVar4 = new ns("NO_GIFT", 3, 4);
        f107640h = nsVar4;
        ns[] nsVarArr = {nsVar, nsVar2, nsVar3, nsVar4};
        f107641i = nsVarArr;
        wh5.b.a(nsVarArr);
    }

    public ns(String str, int i16, int i17) {
        this.f107642d = i17;
    }

    public static ns valueOf(String str) {
        return (ns) Enum.valueOf(ns.class, str);
    }

    public static ns[] values() {
        return (ns[]) f107641i.clone();
    }
}
