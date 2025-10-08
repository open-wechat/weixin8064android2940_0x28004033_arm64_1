package l23;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f295316d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f295317e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f295318f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f295319g;

    static {
        b bVar = new b(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f295316d = bVar;
        b bVar2 = new b("FORCE_USE_DEBUG", 1);
        f295317e = bVar2;
        b bVar3 = new b("FORCE_NOT_DEBUG", 2);
        f295318f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f295319g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f295319g.clone();
    }
}
