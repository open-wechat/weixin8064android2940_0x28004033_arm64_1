package l43;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final v f295722d;

    /* renamed from: e, reason: collision with root package name */
    public static final v f295723e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ v[] f295724f;

    static {
        v vVar = new v(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f295722d = vVar;
        v vVar2 = new v("HD", 1);
        f295723e = vVar2;
        v[] vVarArr = {vVar, vVar2};
        f295724f = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16) {
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f295724f.clone();
    }
}
