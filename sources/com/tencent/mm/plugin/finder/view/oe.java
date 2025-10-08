package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class oe {

    /* renamed from: e, reason: collision with root package name */
    public static final oe f124734e;

    /* renamed from: f, reason: collision with root package name */
    public static final oe f124735f;

    /* renamed from: g, reason: collision with root package name */
    public static final oe f124736g;

    /* renamed from: h, reason: collision with root package name */
    public static final oe f124737h;

    /* renamed from: i, reason: collision with root package name */
    public static final oe f124738i;

    /* renamed from: m, reason: collision with root package name */
    public static final oe f124739m;

    /* renamed from: n, reason: collision with root package name */
    public static final oe f124740n;

    /* renamed from: o, reason: collision with root package name */
    public static final oe f124741o;

    /* renamed from: p, reason: collision with root package name */
    public static final oe f124742p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ oe[] f124743q;

    /* renamed from: d, reason: collision with root package name */
    public final int f124744d;

    static {
        oe oeVar = new oe("TakePlace", 0, 0);
        f124734e = oeVar;
        oe oeVar2 = new oe("Consumption", 1, 1);
        f124735f = oeVar2;
        oe oeVar3 = new oe("TimeOut", 2, 2);
        f124736g = oeVar3;
        oe oeVar4 = new oe("PageChange", 3, 3);
        f124737h = oeVar4;
        oe oeVar5 = new oe("PageOut", 4, 4);
        f124738i = oeVar5;
        oe oeVar6 = new oe("ServerRevoke", 5, 5);
        f124739m = oeVar6;
        oe oeVar7 = new oe("FeedDuplicated", 6, 6);
        f124740n = oeVar7;
        oe oeVar8 = new oe("OverQuota", 7, 7);
        f124741o = oeVar8;
        oe oeVar9 = new oe("DisplayFreqLimit", 8, 8);
        f124742p = oeVar9;
        oe[] oeVarArr = {oeVar, oeVar2, oeVar3, oeVar4, oeVar5, oeVar6, oeVar7, oeVar8, oeVar9};
        f124743q = oeVarArr;
        wh5.b.a(oeVarArr);
    }

    public oe(String str, int i16, int i17) {
        this.f124744d = i17;
    }

    public static oe valueOf(String str) {
        return (oe) Enum.valueOf(oe.class, str);
    }

    public static oe[] values() {
        return (oe[]) f124743q.clone();
    }
}
