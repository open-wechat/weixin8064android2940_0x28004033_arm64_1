package ki3;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f290198d;

    /* renamed from: e, reason: collision with root package name */
    public static final q0 f290199e;

    /* renamed from: f, reason: collision with root package name */
    public static final q0 f290200f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ q0[] f290201g;

    static {
        q0 q0Var = new q0("CROP_FUNC", 0);
        f290198d = q0Var;
        q0 q0Var2 = new q0("NORMAL_FUNC", 1);
        f290199e = q0Var2;
        q0 q0Var3 = new q0(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 2);
        f290200f = q0Var3;
        q0[] q0VarArr = {q0Var, q0Var2, q0Var3};
        f290201g = q0VarArr;
        wh5.b.a(q0VarArr);
    }

    public q0(String str, int i16) {
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) f290201g.clone();
    }
}
