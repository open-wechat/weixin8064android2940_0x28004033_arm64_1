package ae2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class k {

    /* renamed from: g, reason: collision with root package name */
    public static final k f2647g;

    /* renamed from: h, reason: collision with root package name */
    public static final k f2648h;

    /* renamed from: i, reason: collision with root package name */
    public static final k f2649i;

    /* renamed from: m, reason: collision with root package name */
    public static final k f2650m;

    /* renamed from: n, reason: collision with root package name */
    public static final k f2651n;

    /* renamed from: o, reason: collision with root package name */
    public static final k f2652o;

    /* renamed from: p, reason: collision with root package name */
    public static final k f2653p;

    /* renamed from: q, reason: collision with root package name */
    public static final k f2654q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ k[] f2655r;

    /* renamed from: d, reason: collision with root package name */
    public final int f2656d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2657e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2658f;

    static {
        k kVar = new k("reverbNone", 0, 0, "\u5f55\u97f3\u68da", 0, 4, null);
        f2647g = kVar;
        k kVar2 = new k("reverbTheater", 1, 9, "\u5267\u573a", 0, 4, null);
        f2648h = kVar2;
        k kVar3 = new k("reverChurch", 2, 10, "\u6559\u5802", 0, 4, null);
        f2649i = kVar3;
        k kVar4 = new k("reverbConcertHall", 3, 11, "\u97f3\u4e50\u5385", 0, 4, null);
        f2650m = kVar4;
        k kVar5 = new k("reverbPianoRoom", 4, 12, "\u7434\u623f", 0, 4, null);
        f2651n = kVar5;
        k kVar6 = new k("reverbOriginalSound", 5, 13, "\u539f\u58f0", 0, 4, null);
        f2652o = kVar6;
        k kVar7 = new k("reverbCD", 6, 14, "CD", 0, 4, null);
        f2653p = kVar7;
        k kVar8 = new k("reverbSinger", 7, 15, "\u5531\u5c06", 0, 4, null);
        f2654q = kVar8;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8};
        f2655r = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17, String str2, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i18 = (i19 & 4) != 0 ? -1 : i18;
        this.f2656d = i17;
        this.f2657e = str2;
        this.f2658f = i18;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f2655r.clone();
    }
}
