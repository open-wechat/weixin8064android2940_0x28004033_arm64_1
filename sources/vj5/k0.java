package vj5;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f383625d;

    /* renamed from: e, reason: collision with root package name */
    public static final k0 f383626e;

    /* renamed from: f, reason: collision with root package name */
    public static final k0 f383627f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k0[] f383628g;

    static {
        k0 k0Var = new k0(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 0);
        f383625d = k0Var;
        k0 k0Var2 = new k0("ONLY_NON_SYNTHESIZED", 1);
        f383626e = k0Var2;
        k0 k0Var3 = new k0("NONE", 2);
        f383627f = k0Var3;
        k0[] k0VarArr = {k0Var, k0Var2, k0Var3};
        f383628g = k0VarArr;
        wh5.b.a(k0VarArr);
    }

    public k0(String str, int i16) {
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) f383628g.clone();
    }
}
