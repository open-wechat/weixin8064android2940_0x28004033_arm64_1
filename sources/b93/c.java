package b93;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f13400d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f13401e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f13402f;

    static {
        c cVar = new c(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f13400d = cVar;
        c cVar2 = new c("ITEM", 1);
        f13401e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f13402f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f13402f.clone();
    }
}
