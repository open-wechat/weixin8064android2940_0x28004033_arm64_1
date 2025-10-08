package sp2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f357890d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f357891e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f357892f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f357893g;

    static {
        f fVar = new f("Default", 0);
        f357890d = fVar;
        f fVar2 = new f("Enable", 1);
        f357891e = fVar2;
        f fVar3 = new f("Disable", 2);
        f357892f = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f357893g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f357893g.clone();
    }
}
