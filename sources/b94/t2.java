package b94;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class t2 {

    /* renamed from: e, reason: collision with root package name */
    public static final s2 f13503e;

    /* renamed from: f, reason: collision with root package name */
    public static final t2 f13504f;

    /* renamed from: g, reason: collision with root package name */
    public static final t2 f13505g;

    /* renamed from: h, reason: collision with root package name */
    public static final t2 f13506h;

    /* renamed from: i, reason: collision with root package name */
    public static final t2 f13507i;

    /* renamed from: m, reason: collision with root package name */
    public static final t2 f13508m;

    /* renamed from: n, reason: collision with root package name */
    public static final t2 f13509n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ t2[] f13510o;

    /* renamed from: d, reason: collision with root package name */
    public final int f13511d;

    static {
        t2 t2Var = new t2("BASE", 0, 0);
        f13504f = t2Var;
        t2 t2Var2 = new t2(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 1, 1);
        f13505g = t2Var2;
        t2 t2Var3 = new t2("LIVE", 2, 2);
        f13506h = t2Var3;
        t2 t2Var4 = new t2("CHAT_ROOM", 3, 3);
        f13507i = t2Var4;
        t2 t2Var5 = new t2("BASIC", 4, 4);
        f13508m = t2Var5;
        t2 t2Var6 = new t2("MAX", 5, 4);
        t2 t2Var7 = new t2("MIN", 6, 0);
        f13509n = t2Var7;
        t2[] t2VarArr = {t2Var, t2Var2, t2Var3, t2Var4, t2Var5, t2Var6, t2Var7, new t2("COUNT", 7, 5)};
        f13510o = t2VarArr;
        wh5.b.a(t2VarArr);
        f13503e = new s2(null);
    }

    public t2(String str, int i16, int i17) {
        this.f13511d = i17;
    }

    public static t2 valueOf(String str) {
        return (t2) Enum.valueOf(t2.class, str);
    }

    public static t2[] values() {
        return (t2[]) f13510o.clone();
    }
}
