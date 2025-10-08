package em0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f222058d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f222059e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f222060f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f222061g;

    static {
        f fVar = new f("RATIO_16_9", 0);
        f222058d = fVar;
        f fVar2 = new f("RATIO_4_3", 1);
        f222059e = fVar2;
        f fVar3 = new f("RATIO_1_1", 2);
        f222060f = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f222061g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f222061g.clone();
    }
}
