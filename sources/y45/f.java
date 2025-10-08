package y45;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f429823d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f429824e;

    static {
        f fVar = new f("CENTER", 0);
        f429823d = fVar;
        f[] fVarArr = {fVar, new f("LEFT", 1), new f("RIGHT", 2), new f("ALIGN_LEFT", 3), new f("ALIGN_RIGHT", 4)};
        f429824e = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f429824e.clone();
    }
}
