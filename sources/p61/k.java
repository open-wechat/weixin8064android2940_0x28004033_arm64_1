package p61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final j f324588e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f324589f;

    /* renamed from: d, reason: collision with root package name */
    public final int f324590d;

    static {
        k[] kVarArr = {new k("REMOVE_FROM_RECENT_USAGE_LIST", 0, 0), new k("ADD_TO_MY_COLLECTION", 1, 1), new k("REMOVE_FROM_MY_COLLECTION", 2, 2)};
        f324589f = kVarArr;
        wh5.b.a(kVarArr);
        f324588e = new j(null);
    }

    public k(String str, int i16, int i17) {
        this.f324590d = i17;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f324589f.clone();
    }
}
