package nl1;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final g f312651e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f312652f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f312653g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f312654h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f312655i;

    /* renamed from: m, reason: collision with root package name */
    public static final g f312656m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ g[] f312657n;

    /* renamed from: d, reason: collision with root package name */
    public final int f312658d;

    static {
        g gVar = new g(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        g gVar2 = new g("AUTO_AUTH", 1, 1);
        f312651e = gVar2;
        g gVar3 = new g("NEW_SYNC", 2, 2);
        f312652f = gVar3;
        g gVar4 = new g("NOTIFY", 3, 3);
        f312653g = gVar4;
        g gVar5 = new g("CONTINUE", 4, 4);
        f312654h = gVar5;
        g gVar6 = new g("RETRY", 5, 5);
        f312655i = gVar6;
        g gVar7 = new g("CONFIG_DELAY", 6, 6);
        f312656m = gVar7;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7};
        f312657n = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16, int i17) {
        this.f312658d = i17;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f312657n.clone();
    }
}
