package hi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f262024e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f262025f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f262026g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f[] f262027h;

    /* renamed from: d, reason: collision with root package name */
    public final int f262028d;

    static {
        f fVar = new f("EXPOSE", 0, 1);
        f262024e = fVar;
        f fVar2 = new f("CLICK", 1, 2);
        f262025f = fVar2;
        f fVar3 = new f("PULL", 2, 3);
        f262026g = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f262027h = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
        this.f262028d = i17;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f262027h.clone();
    }
}
