package qw2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ v[] f340648d;

    static {
        v[] vVarArr = {new v("FinderLiveControlActionStartGameLive", 0), new v("FinderLiveControlActionShowCountDownActivity", 1), new v("FinderLiveControlActionShareToSNS", 2), new v("FinderLiveControlActionShareToFriend", 3), new v("FinderLiveControlActionStopGameLive", 4), new v("FinderLiveControlActionEnterGameLiveRoom", 5)};
        f340648d = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16) {
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f340648d.clone();
    }
}
