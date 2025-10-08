package vj5;

import java.util.ArrayList;
import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class b0 {

    /* renamed from: e, reason: collision with root package name */
    public static final Set f383564e;

    /* renamed from: f, reason: collision with root package name */
    public static final Set f383565f;

    /* renamed from: g, reason: collision with root package name */
    public static final b0 f383566g;

    /* renamed from: h, reason: collision with root package name */
    public static final b0 f383567h;

    /* renamed from: i, reason: collision with root package name */
    public static final b0 f383568i;

    /* renamed from: m, reason: collision with root package name */
    public static final b0 f383569m;

    /* renamed from: n, reason: collision with root package name */
    public static final b0 f383570n;

    /* renamed from: o, reason: collision with root package name */
    public static final b0 f383571o;

    /* renamed from: p, reason: collision with root package name */
    public static final b0 f383572p;

    /* renamed from: q, reason: collision with root package name */
    public static final b0 f383573q;

    /* renamed from: r, reason: collision with root package name */
    public static final b0 f383574r;

    /* renamed from: s, reason: collision with root package name */
    public static final b0 f383575s;

    /* renamed from: t, reason: collision with root package name */
    public static final b0 f383576t;

    /* renamed from: u, reason: collision with root package name */
    public static final b0 f383577u;

    /* renamed from: v, reason: collision with root package name */
    public static final b0 f383578v;

    /* renamed from: w, reason: collision with root package name */
    public static final b0 f383579w;

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ b0[] f383580x;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f383581d;

    static {
        b0 b0Var = new b0("VISIBILITY", 0, true);
        f383566g = b0Var;
        b0 b0Var2 = new b0("MODALITY", 1, true);
        f383567h = b0Var2;
        b0 b0Var3 = new b0("OVERRIDE", 2, true);
        f383568i = b0Var3;
        b0 b0Var4 = new b0("ANNOTATIONS", 3, false);
        f383569m = b0Var4;
        b0 b0Var5 = new b0("INNER", 4, true);
        f383570n = b0Var5;
        b0 b0Var6 = new b0("MEMBER_KIND", 5, true);
        f383571o = b0Var6;
        b0 b0Var7 = new b0("DATA", 6, true);
        f383572p = b0Var7;
        b0 b0Var8 = new b0("INLINE", 7, true);
        f383573q = b0Var8;
        b0 b0Var9 = new b0("EXPECT", 8, true);
        f383574r = b0Var9;
        b0 b0Var10 = new b0("ACTUAL", 9, true);
        f383575s = b0Var10;
        b0 b0Var11 = new b0("CONST", 10, true);
        f383576t = b0Var11;
        b0 b0Var12 = new b0("LATEINIT", 11, true);
        f383577u = b0Var12;
        b0 b0Var13 = new b0("FUN", 12, true);
        f383578v = b0Var13;
        b0 b0Var14 = new b0("VALUE", 13, true);
        f383579w = b0Var14;
        b0[] b0VarArr = {b0Var, b0Var2, b0Var3, b0Var4, b0Var5, b0Var6, b0Var7, b0Var8, b0Var9, b0Var10, b0Var11, b0Var12, b0Var13, b0Var14};
        f383580x = b0VarArr;
        wh5.b.a(b0VarArr);
        b0[] b0VarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (b0 b0Var15 : b0VarArrValues) {
            if (b0Var15.f383581d) {
                arrayList.add(b0Var15);
            }
        }
        f383564e = ph5.n0.V0(arrayList);
        f383565f = ph5.z.y0(values());
    }

    public b0(String str, int i16, boolean z16) {
        this.f383581d = z16;
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f383580x.clone();
    }
}
