package ch3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final r f23866d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f23867e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f23868f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ r[] f23869g;

    static {
        r rVar = new r("SEARCHING", 0);
        f23866d = rVar;
        r rVar2 = new r("SEARCH_RETRUN", 1);
        f23867e = rVar2;
        r rVar3 = new r("RALATIONCHAIN", 2);
        r rVar4 = new r("RALATIONCHAIN_RETRUN", 3);
        f23868f = rVar4;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4, new r("CREATING_CHAT", 4)};
        f23869g = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16) {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f23869g.clone();
    }
}
