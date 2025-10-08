package jc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final i f279068e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f279069f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f279070g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j[] f279071h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f279072i;

    /* renamed from: d, reason: collision with root package name */
    public final String f279073d;

    static {
        j jVar = new j("CN", 0, "cn");
        f279069f = jVar;
        j jVar2 = new j("HK", 1, "hk");
        f279070g = jVar2;
        j[] jVarArr = {jVar, jVar2};
        f279071h = jVarArr;
        f279072i = wh5.b.a(jVarArr);
        f279068e = new i(null);
    }

    public j(String str, int i16, String str2) {
        this.f279073d = str2;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f279071h.clone();
    }
}
