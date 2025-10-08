package xq2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b[] f426967e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f426968f;

    /* renamed from: d, reason: collision with root package name */
    public final int f426969d;

    static {
        b[] bVarArr = {new b("UNKNOWN", 0, 0), new b("FORWARD", 1, 1), new b("FORWARD_TO_MOMENT", 2, 2), new b("COLLECTION", 3, 3), new b("DISLIKE", 4, 4), new b("FEEDBACK", 5, 5), new b("DELETE", 6, 6), new b("COMMENT_OFF", 7, 7), new b("PRIVATE", 8, 8), new b("DEBUG", 9, 9), new b("FLOAT", 10, 10), new b("MOD_MENTIONED", 11, 12), new b("STICKY_TOP", 12, 13), new b("PAT_MUSIC", 13, 14), new b("CLOSE_EVENT", 14, 15), new b("REMOVE_FROM_EVENT", 15, 16), new b("FULL_SCREEN", 16, 17), new b("BULLET_OFF", 17, 18), new b("PLAY_RATE", 18, 19), new b("MIAO_JIAN", 19, 20), new b("TEXT_STATE", 20, 21), new b("INTERNAL_FEEDBACK", 21, 22), new b("MULTI_SCENE", 22, 23), new b("RING_TONE", 23, 24), new b("TEMPLATE_VIDEO", 24, 25), new b("PROMOTE", 25, 26), new b("BULLET_AUTHOR", 26, 27), new b("BULLET_BROWSER", 27, 28), new b("AUTO_PLAY_NEXT_FEED", 28, 29), new b("COPY_ID", 29, 30), new b("MINIMIZE", 30, 31), new b("POST_MUSIC", 31, 34), new b("FORWARD_MINI_PROGRAMER", 32, 35), new b("SET_TO_SNS_COVER", 33, 36), new b("AIR_PLAY", 34, 37), new b("SUMMARY", 35, 38), new b("LISTEN_LATER", 36, 39), new b("ORIGIN_STATE", 37, 40), new b("ADD_WARNING_TIPS", 38, 41), new b("HIDE_LIVE_NOTICE", 39, 42), new b("BROWSE_SEE_LATER", 40, 43)};
        f426967e = bVarArr;
        f426968f = wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f426969d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f426967e.clone();
    }
}
