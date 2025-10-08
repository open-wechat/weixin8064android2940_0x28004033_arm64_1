package vi0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class v0 {

    /* renamed from: e, reason: collision with root package name */
    public static final v0 f382097e;

    /* renamed from: f, reason: collision with root package name */
    public static final v0 f382098f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ v0[] f382099g;

    /* renamed from: d, reason: collision with root package name */
    public final String f382100d;

    static {
        v0 v0Var = new v0("LiveAnchorTRTCCore", 0, "LiveAnchorTRTCCore");
        v0 v0Var2 = new v0("FinderLiveAnchorCameraOptPanelPlugin", 1, "FinderLiveAnchorCameraOptPanelPlugin");
        f382097e = v0Var2;
        v0 v0Var3 = new v0("PluginLive", 2, "PluginLive");
        f382098f = v0Var3;
        v0[] v0VarArr = {v0Var, v0Var2, v0Var3};
        f382099g = v0VarArr;
        wh5.b.a(v0VarArr);
    }

    public v0(String str, int i16, String str2) {
        this.f382100d = str2;
    }

    public static v0 valueOf(String str) {
        return (v0) Enum.valueOf(v0.class, str);
    }

    public static v0[] values() {
        return (v0[]) f382099g.clone();
    }
}
