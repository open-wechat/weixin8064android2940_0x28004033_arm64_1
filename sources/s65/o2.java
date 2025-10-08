package s65;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o2 {

    /* renamed from: d, reason: collision with root package name */
    public static final o2 f352573d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ o2[] f352574e;

    static {
        o2 o2Var = new o2("BOTTOM", 0);
        f352573d = o2Var;
        o2[] o2VarArr = {o2Var, new o2("INSIDE", 1), new o2("NONE", 2)};
        f352574e = o2VarArr;
        wh5.b.a(o2VarArr);
    }

    public o2(String str, int i16) {
    }

    public static o2 valueOf(String str) {
        return (o2) Enum.valueOf(o2.class, str);
    }

    public static o2[] values() {
        return (o2[]) f352574e.clone();
    }
}
