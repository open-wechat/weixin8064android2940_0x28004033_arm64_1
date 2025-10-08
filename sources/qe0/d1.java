package qe0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f335859d;

    /* renamed from: e, reason: collision with root package name */
    public static final d1 f335860e;

    /* renamed from: f, reason: collision with root package name */
    public static final d1 f335861f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d1[] f335862g;

    static {
        d1 d1Var = new d1("UNDO", 0);
        f335859d = d1Var;
        d1 d1Var2 = new d1("FORWARD", 1);
        f335860e = d1Var2;
        d1 d1Var3 = new d1("EDIT", 2);
        f335861f = d1Var3;
        d1[] d1VarArr = {d1Var, d1Var2, d1Var3};
        f335862g = d1VarArr;
        wh5.b.a(d1VarArr);
    }

    public d1(String str, int i16) {
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f335862g.clone();
    }
}
