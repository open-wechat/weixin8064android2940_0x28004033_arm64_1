package pr2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f330191d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f330192e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f330193f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f330194g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f330195h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f330196i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f330197m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ b[] f330198n;

    static {
        b bVar = new b("InviteTimeout", 0);
        f330191d = bVar;
        b bVar2 = new b("Canceled", 1);
        f330192e = bVar2;
        b bVar3 = new b("Rejected", 2);
        f330193f = bVar3;
        b bVar4 = new b("SelfHangup", 3);
        f330194g = bVar4;
        b bVar5 = new b("AnotherHangup", 4);
        f330195h = bVar5;
        b bVar6 = new b("Ignored", 5);
        f330196i = bVar6;
        b bVar7 = new b("PhoneComing", 6);
        f330197m = bVar7;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, new b("Killed", 7)};
        f330198n = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f330198n.clone();
    }
}
