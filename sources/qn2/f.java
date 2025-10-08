package qn2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f338183d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f338184e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f338185f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f338186g;

    static {
        f fVar = new f("OneInterceptorPerHolder", 0);
        f338183d = fVar;
        f fVar2 = new f("OncePerHolder", 1);
        f338184e = fVar2;
        f fVar3 = new f("Unlimited", 2);
        f338185f = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f338186g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f338186g.clone();
    }
}
