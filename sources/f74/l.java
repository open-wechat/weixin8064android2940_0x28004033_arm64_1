package f74;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final l f226807e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f226808f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f226809g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ l[] f226810h;

    /* renamed from: d, reason: collision with root package name */
    public final int f226811d;

    static {
        l lVar = new l(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        f226807e = lVar;
        l lVar2 = new l("MUSIC_AUDIO_ICON_WITH_RECENT", 1, 4);
        f226808f = lVar2;
        l lVar3 = new l("RECOMMEND_MUSIC_LIST", 2, 5);
        f226809g = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f226810h = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, int i17) {
        this.f226811d = i17;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f226810h.clone();
    }
}
