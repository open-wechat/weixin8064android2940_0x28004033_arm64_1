package ta2;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f362835d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f362836e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f362837f;

    static {
        b bVar = new b(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f362835d = bVar;
        b bVar2 = new b("SELECTED", 1);
        f362836e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f362837f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f362837f.clone();
    }
}
