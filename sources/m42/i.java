package m42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final i f302310e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f302311f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f302312g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f302313h;

    /* renamed from: i, reason: collision with root package name */
    public static final i f302314i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ i[] f302315m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f302316n;

    /* renamed from: d, reason: collision with root package name */
    public final long f302317d;

    static {
        i iVar = new i("_5MIN", 0, 300L);
        i iVar2 = new i("_10MIN", 1, 600L);
        i iVar3 = new i("_15MIN", 2, 900L);
        i iVar4 = new i("_30MIN", 3, 1800L);
        i iVar5 = new i("ONE_HOUR", 4, 3600L);
        i iVar6 = new i("TWO_HOUR", 5, 7200L);
        i iVar7 = new i("THREE_HOUR", 6, 10800L);
        i iVar8 = new i("FOUR_HOUR", 7, 14400L);
        i iVar9 = new i("FIVE_HOUR", 8, 18000L);
        i iVar10 = new i("SIX_HOUR", 9, 21600L);
        i iVar11 = new i("SEVEN_HOUR", 10, 25200L);
        i iVar12 = new i("EIGHT_HOUR", 11, 28800L);
        i iVar13 = new i("NINE_HOUR", 12, 32400L);
        i iVar14 = new i("TEN_HOUR", 13, 36000L);
        i iVar15 = new i("ELEVEN_HOUR", 14, 39600L);
        i iVar16 = new i("TWELVE_HOUR", 15, 43200L);
        i iVar17 = new i("ONE_DAY", 16, 86400L);
        i iVar18 = new i("THREE_DAYS", 17, 259200L);
        f302310e = iVar18;
        i iVar19 = new i("WEEK", 18, 604800L);
        f302311f = iVar19;
        i iVar20 = new i("TWO_WEAK", 19, 1209600L);
        f302312g = iVar20;
        i iVar21 = new i("MONTH", 20, 2592000L);
        f302313h = iVar21;
        i iVar22 = new i("TWO_MONTH", 21, 5184000L);
        f302314i = iVar22;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, iVar10, iVar11, iVar12, iVar13, iVar14, iVar15, iVar16, iVar17, iVar18, iVar19, iVar20, iVar21, iVar22};
        f302315m = iVarArr;
        f302316n = wh5.b.a(iVarArr);
    }

    public i(String str, int i16, long j16) {
        this.f302317d = j16;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f302315m.clone();
    }
}
