package cp0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class t6 {

    /* renamed from: d, reason: collision with root package name */
    public static final t6 f205048d;

    /* renamed from: e, reason: collision with root package name */
    public static final t6 f205049e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ t6[] f205050f;

    static {
        t6 t6Var = new t6("USE_ALL", 0);
        t6 t6Var2 = new t6("USE_NO", 1);
        t6 t6Var3 = new t6("USE_ASSET_ASPECT_RATIO", 2);
        f205048d = t6Var3;
        t6 t6Var4 = new t6("USE_TIMELINE_VIDEO_SETTINGS", 3);
        f205049e = t6Var4;
        t6[] t6VarArr = {t6Var, t6Var2, t6Var3, t6Var4};
        f205050f = t6VarArr;
        wh5.b.a(t6VarArr);
    }

    public t6(String str, int i16) {
    }

    public static t6 valueOf(String str) {
        return (t6) Enum.valueOf(t6.class, str);
    }

    public static t6[] values() {
        return (t6[]) f205050f.clone();
    }
}
