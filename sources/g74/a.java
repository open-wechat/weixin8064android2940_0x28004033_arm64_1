package g74;

import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f236588e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f236589f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f236590g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f236591h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f236592i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f236593m;

    /* renamed from: n, reason: collision with root package name */
    public static final a f236594n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f236595o;

    /* renamed from: p, reason: collision with root package name */
    public static final a f236596p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ a[] f236597q;

    /* renamed from: d, reason: collision with root package name */
    public final int f236598d;

    static {
        a aVar = new a("Normal", 0, 0);
        f236588e = aVar;
        a aVar2 = new a("TingRadioChannel", 1, 1);
        f236589f = aVar2;
        a aVar3 = new a("TingChatRoom", 2, 2);
        f236590g = aVar3;
        a aVar4 = new a("BizAudio", 3, 3);
        f236591h = aVar4;
        a aVar5 = new a("FinderAudio", 4, 4);
        f236592i = aVar5;
        a aVar6 = new a("QuickPlay", 5, 5);
        f236593m = aVar6;
        a aVar7 = new a("TingMusic", 6, 6);
        f236594n = aVar7;
        a aVar8 = new a("StandAlone", 7, 7);
        f236595o = aVar8;
        a aVar9 = new a("NoPlatformPlayerPlayApp", 8, 8);
        f236596p = aVar9;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9};
        f236597q = aVarArr;
        b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f236598d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f236597q.clone();
    }
}
