package bg3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f15696d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f15697e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f15698f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f15699g;

    static {
        f fVar = new f("AlwaysShow", 0);
        f15696d = fVar;
        f fVar2 = new f("AutoHide", 1);
        f15697e = fVar2;
        f fVar3 = new f("AlwaysHide", 2);
        f15698f = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f15699g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f15699g.clone();
    }
}
