package v94;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f380445d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f380446e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f380447f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f380448g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f380449h;

    /* renamed from: i, reason: collision with root package name */
    public static final i f380450i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ i[] f380451m;

    static {
        i iVar = new i(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f380445d = iVar;
        i iVar2 = new i("ON_CREATE", 1);
        f380446e = iVar2;
        i iVar3 = new i("ON_START", 2);
        i iVar4 = new i("ON_RESUME", 3);
        f380447f = iVar4;
        i iVar5 = new i("ON_PAUSE", 4);
        f380448g = iVar5;
        i iVar6 = new i("ON_STOP", 5);
        i iVar7 = new i("ON_DESTROY", 6);
        f380449h = iVar7;
        i iVar8 = new i("ON_NEW_INTENT", 7);
        f380450i = iVar8;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8};
        f380451m = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f380451m.clone();
    }
}
