package fk2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a3 {

    /* renamed from: e, reason: collision with root package name */
    public static final a3 f230201e;

    /* renamed from: f, reason: collision with root package name */
    public static final a3 f230202f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a3[] f230203g;

    /* renamed from: d, reason: collision with root package name */
    public final int f230204d;

    static {
        a3 a3Var = new a3("VISIBLE", 0, 0);
        f230201e = a3Var;
        a3 a3Var2 = new a3("INVISIBLE", 1, 1);
        f230202f = a3Var2;
        a3[] a3VarArr = {a3Var, a3Var2};
        f230203g = a3VarArr;
        wh5.b.a(a3VarArr);
    }

    public a3(String str, int i16, int i17) {
        this.f230204d = i17;
    }

    public static a3 valueOf(String str) {
        return (a3) Enum.valueOf(a3.class, str);
    }

    public static a3[] values() {
        return (a3[]) f230203g.clone();
    }
}
