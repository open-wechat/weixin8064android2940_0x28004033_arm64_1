package ki3;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c2 {

    /* renamed from: d, reason: collision with root package name */
    public static final c2 f289986d;

    /* renamed from: e, reason: collision with root package name */
    public static final c2 f289987e;

    /* renamed from: f, reason: collision with root package name */
    public static final c2 f289988f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c2[] f289989g;

    static {
        c2 c2Var = new c2("CROP_FUNC", 0);
        f289986d = c2Var;
        c2 c2Var2 = new c2("NORMAL_FUNC", 1);
        f289987e = c2Var2;
        c2 c2Var3 = new c2(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 2);
        f289988f = c2Var3;
        c2[] c2VarArr = {c2Var, c2Var2, c2Var3};
        f289989g = c2VarArr;
        wh5.b.a(c2VarArr);
    }

    public c2(String str, int i16) {
    }

    public static c2 valueOf(String str) {
        return (c2) Enum.valueOf(c2.class, str);
    }

    public static c2[] values() {
        return (c2[]) f289989g.clone();
    }
}
