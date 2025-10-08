package rw;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class x {

    /* renamed from: e, reason: collision with root package name */
    public static final x f350250e;

    /* renamed from: f, reason: collision with root package name */
    public static final x f350251f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ x[] f350252g;

    /* renamed from: d, reason: collision with root package name */
    public final String f350253d;

    static {
        x xVar = new x(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, "resource_downloader_2");
        f350250e = xVar;
        x xVar2 = new x("KTV_SONG", 1, "finder_live_ktv_song");
        f350251f = xVar2;
        x[] xVarArr = {xVar, xVar2};
        f350252g = xVarArr;
        wh5.b.a(xVarArr);
    }

    public x(String str, int i16, String str2) {
        this.f350253d = str2;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f350252g.clone();
    }
}
