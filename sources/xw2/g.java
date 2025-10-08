package xw2;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g[] f427963d;

    static {
        g[] gVarArr = {new g(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, -1), new g("PAGE_EVENT", 1, 0), new g("SESSION_EVENT", 2, 1), new g("ALL_EVENT", 3, 2)};
        f427963d = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16, int i17) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f427963d.clone();
    }
}
