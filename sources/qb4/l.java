package qb4;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f335334d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f335335e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l[] f335336f;

    static {
        l lVar = new l(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        l lVar2 = new l("GLOBAL_EDIT", 1);
        f335334d = lVar2;
        l lVar3 = new l("SINGLE_EDIT", 2);
        f335335e = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f335336f = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f335336f.clone();
    }
}
