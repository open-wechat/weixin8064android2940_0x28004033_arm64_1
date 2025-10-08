package ki3;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f1 {

    /* renamed from: d, reason: collision with root package name */
    public static final f1 f290035d;

    /* renamed from: e, reason: collision with root package name */
    public static final f1 f290036e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f1[] f290037f;

    static {
        f1 f1Var = new f1("CROP_FUNC", 0);
        f290035d = f1Var;
        f1 f1Var2 = new f1("NORMAL_FUNC", 1);
        f1 f1Var3 = new f1(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 2);
        f290036e = f1Var3;
        f1[] f1VarArr = {f1Var, f1Var2, f1Var3};
        f290037f = f1VarArr;
        wh5.b.a(f1VarArr);
    }

    public f1(String str, int i16) {
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) f290037f.clone();
    }
}
