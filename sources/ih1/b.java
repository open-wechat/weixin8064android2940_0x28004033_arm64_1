package ih1;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f270015d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f270016e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f270017f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f270018g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f270019h;

    static {
        b bVar = new b(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 0);
        f270015d = bVar;
        b bVar2 = new b("SPECIFIC", 1);
        f270016e = bVar2;
        b bVar3 = new b("ALL_BUT_FOLD", 2);
        f270017f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f270018g = bVarArr;
        f270019h = wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f270018g.clone();
    }
}
