package ig3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final e f269925e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f269926f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f269927g;

    /* renamed from: h, reason: collision with root package name */
    public static final f f269928h;

    /* renamed from: i, reason: collision with root package name */
    public static final f f269929i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ f[] f269930m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f269931n;

    /* renamed from: d, reason: collision with root package name */
    public final int f269932d;

    static {
        f fVar = new f("Default", 0, 0);
        f269926f = fVar;
        f fVar2 = new f("Failed", 1, 1);
        f269927g = fVar2;
        f fVar3 = new f("Sending", 2, 2);
        f269928h = fVar3;
        f fVar4 = new f("Success", 3, 3);
        f269929i = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f269930m = fVarArr;
        f269931n = wh5.b.a(fVarArr);
        f269925e = new e(null);
    }

    public f(String str, int i16, int i17) {
        this.f269932d = i17;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f269930m.clone();
    }
}
