package v82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f380203e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f380204f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f380205g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f380206h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f380207i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f380208m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f380209n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f380210o;

    /* renamed from: p, reason: collision with root package name */
    public static final b f380211p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ b[] f380212q;

    /* renamed from: d, reason: collision with root package name */
    public final int f380213d;

    static {
        b bVar = new b("Success", 0, 0);
        f380203e = bVar;
        b bVar2 = new b("NoteFail", 1, 1);
        f380204f = bVar2;
        b bVar3 = new b("QrcFail", 2, 2);
        f380205g = bVar3;
        b bVar4 = new b("BgmDownloadFail", 3, 3);
        f380206h = bVar4;
        b bVar5 = new b("BgmParseFail", 4, 4);
        f380207i = bVar5;
        b bVar6 = new b("ConfirmPlayFail", 5, 5);
        f380208m = bVar6;
        b bVar7 = new b("BgmPlayFail", 6, 6);
        f380209n = bVar7;
        b bVar8 = new b("ScoreEngineInitFail", 7, 7);
        f380210o = bVar8;
        b bVar9 = new b("OtherFail", 8, -1);
        f380211p = bVar9;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9};
        f380212q = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f380213d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f380212q.clone();
    }
}
