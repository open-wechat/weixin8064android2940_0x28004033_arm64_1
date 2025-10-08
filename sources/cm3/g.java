package cm3;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final f f25269d;

    /* renamed from: e, reason: collision with root package name */
    public static final g[] f25270e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f25271f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f25272g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f25273h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f25274i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ g[] f25275m;

    static {
        g gVar = new g("UNKNOWN", 0);
        f25271f = gVar;
        g gVar2 = new g(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 1);
        f25272g = gVar2;
        g gVar3 = new g("GLOBAL", 2);
        f25273h = gVar3;
        g gVar4 = new g("EXCLUSIVE", 3);
        f25274i = gVar4;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4};
        f25275m = gVarArr;
        wh5.b.a(gVarArr);
        f25269d = new f(null);
        f25270e = values();
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f25275m.clone();
    }
}
