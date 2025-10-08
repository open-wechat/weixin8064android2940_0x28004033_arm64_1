package vj;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class r9 {

    /* renamed from: d, reason: collision with root package name */
    public static final r9 f383293d;

    /* renamed from: e, reason: collision with root package name */
    public static final r9 f383294e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ r9[] f383295f;

    static {
        r9 r9Var = new r9(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f383293d = r9Var;
        r9 r9Var2 = new r9("BIZ_AUDIO", 1);
        f383294e = r9Var2;
        r9[] r9VarArr = {r9Var, r9Var2};
        f383295f = r9VarArr;
        wh5.b.a(r9VarArr);
    }

    public r9(String str, int i16) {
    }

    public static r9 valueOf(String str) {
        return (r9) Enum.valueOf(r9.class, str);
    }

    public static r9[] values() {
        return (r9[]) f383295f.clone();
    }
}
