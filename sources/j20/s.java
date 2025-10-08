package j20;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class s {

    /* renamed from: e, reason: collision with root package name */
    public static final r f276163e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f276164f;

    /* renamed from: g, reason: collision with root package name */
    public static final s f276165g;

    /* renamed from: h, reason: collision with root package name */
    public static final s f276166h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ s[] f276167i;

    /* renamed from: d, reason: collision with root package name */
    public final int f276168d;

    static {
        s sVar = new s("PrePareScene_Origin", 0, 0);
        f276164f = sVar;
        s sVar2 = new s("PrePareScene_GameStart", 1, 1);
        f276165g = sVar2;
        s sVar3 = new s("PrePareScene_FinderStart", 2, 2);
        f276166h = sVar3;
        s[] sVarArr = {sVar, sVar2, sVar3};
        f276167i = sVarArr;
        wh5.b.a(sVarArr);
        f276163e = new r(null);
    }

    public s(String str, int i16, int i17) {
        this.f276168d = i17;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f276167i.clone();
    }
}
