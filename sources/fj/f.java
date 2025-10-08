package fj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f229617d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f229618e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f229619f;

    static {
        f fVar = new f("Report", 0);
        f229617d = fVar;
        f fVar2 = new f("Pull", 1);
        f229618e = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f229619f = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f229619f.clone();
    }
}
