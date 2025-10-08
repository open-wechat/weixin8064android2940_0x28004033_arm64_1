package dv0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class r1 {

    /* renamed from: d, reason: collision with root package name */
    public static final r1 f216407d;

    /* renamed from: e, reason: collision with root package name */
    public static final r1 f216408e;

    /* renamed from: f, reason: collision with root package name */
    public static final r1 f216409f;

    /* renamed from: g, reason: collision with root package name */
    public static final r1 f216410g;

    /* renamed from: h, reason: collision with root package name */
    public static final r1 f216411h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ r1[] f216412i;

    static {
        r1 r1Var = new r1("TEXT", 0);
        f216407d = r1Var;
        r1 r1Var2 = new r1("IMAGE", 1);
        f216408e = r1Var2;
        r1 r1Var3 = new r1("VIDEO", 2);
        f216409f = r1Var3;
        r1 r1Var4 = new r1("CDN_IMAGE", 3);
        f216410g = r1Var4;
        r1 r1Var5 = new r1("EMOJI", 4);
        f216411h = r1Var5;
        r1[] r1VarArr = {r1Var, r1Var2, r1Var3, r1Var4, r1Var5, new r1("APPMSG", 5)};
        f216412i = r1VarArr;
        wh5.b.a(r1VarArr);
    }

    public r1(String str, int i16) {
    }

    public static r1 valueOf(String str) {
        return (r1) Enum.valueOf(r1.class, str);
    }

    public static r1[] values() {
        return (r1[]) f216412i.clone();
    }
}
