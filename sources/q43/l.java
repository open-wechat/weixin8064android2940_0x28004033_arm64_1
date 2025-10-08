package q43;

import com.eclipsesource.mmv8.Platform;
import com.tencent.tinker.loader.shareutil.ShareConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f333082d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f333083e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f333084f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f333085g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f333086h;

    /* renamed from: i, reason: collision with root package name */
    public static final l f333087i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ l[] f333088m;

    static {
        l lVar = new l("UNKNOWN", 0, Platform.UNKNOWN);
        f333082d = lVar;
        l lVar2 = new l("RAW", 1, ShareConstants.DEXMODE_RAW);
        f333083e = lVar2;
        l lVar3 = new l("MID", 2, "mid");
        f333084f = lVar3;
        l lVar4 = new l("MID_TRANSLATE", 3, "mid_translate");
        f333085g = lVar4;
        l lVar5 = new l("THUMB", 4, "thumb");
        f333086h = lVar5;
        l lVar6 = new l("THUMB_HD", 5, "thumb");
        f333087i = lVar6;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6, new l("HEVC_RAW", 6, "hevc_mid"), new l("HEVC_MID", 7, "hevc_raw")};
        f333088m = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, String str2) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f333088m.clone();
    }
}
