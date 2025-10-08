package vi0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final l f382052e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f382053f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f382054g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ l[] f382055h;

    /* renamed from: d, reason: collision with root package name */
    public final String f382056d;

    static {
        l lVar = new l("LiveAnchorTRTCCore", 0, "LiveAnchorTRTCCore");
        l lVar2 = new l("FinderLiveAnchorCameraOptPanelPlugin", 1, "FinderLiveAnchorCameraOptPanelPlugin");
        l lVar3 = new l("FinderLiveVisitorCameraOptPanelPlugin", 2, "FinderLiveVisitorCameraOptPanelPlugin");
        l lVar4 = new l("FinderLiveVisitorPollService", 3, "FinderLiveVisitorPollService");
        f382052e = lVar4;
        l lVar5 = new l("PluginLive", 4, "PluginLive");
        f382053f = lVar5;
        l lVar6 = new l("PluginInit", 5, "PluginInit");
        f382054g = lVar6;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6};
        f382055h = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, String str2) {
        this.f382056d = str2;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f382055h.clone();
    }
}
