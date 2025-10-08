package ga2;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f236966d;

    /* renamed from: e, reason: collision with root package name */
    public static final h f236967e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f236968f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h[] f236969g;

    static {
        h hVar = new h(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f236966d = hVar;
        h hVar2 = new h("LOADING", 1);
        f236967e = hVar2;
        h hVar3 = new h("INVITED", 2);
        f236968f = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        f236969g = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f236969g.clone();
    }
}
