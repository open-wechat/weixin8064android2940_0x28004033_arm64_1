package tc1;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f363482d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f363483e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f363484f;

    static {
        a aVar = new a(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f363482d = aVar;
        a aVar2 = new a("WITH_TITLE", 1);
        f363483e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f363484f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f363484f.clone();
    }
}
