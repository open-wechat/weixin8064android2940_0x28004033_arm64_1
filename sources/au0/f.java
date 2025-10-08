package au0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f9193d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f9194e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f9195f;

    static {
        f fVar = new f("Init", 0);
        f fVar2 = new f("DoScene", 1);
        f9193d = fVar2;
        f fVar3 = new f("OnEnd", 2);
        f9194e = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f9195f = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f9195f.clone();
    }
}
