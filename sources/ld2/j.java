package ld2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f297680d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f297681e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f297682f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f297683g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j[] f297684h;

    static {
        j jVar = new j("NORMAL", 0);
        f297680d = jVar;
        j jVar2 = new j("SINGLE_CLICK", 1);
        f297681e = jVar2;
        j jVar3 = new j("CONTINUOUS_CLICKING", 2);
        f297682f = jVar3;
        j jVar4 = new j("LONG_CLICK", 3);
        f297683g = jVar4;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4};
        f297684h = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f297684h.clone();
    }
}
