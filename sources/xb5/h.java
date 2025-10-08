package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h[] f422277d;

    static {
        h[] hVarArr = {new h("FINDER_LIVE_MSG_EXT_FLAG_DISABLE_HORIZONTAL_MODE", 0, 1), new h("FINDER_LIVE_MSG_EXT_FLAG_SHOW_ASK_PRODUCT_QUESTION_SWITCH", 1, 2), new h("FINDER_LIVE_MSG_EXT_FLAG_ENABLE_SEND_EMOJI", 2, 4), new h("FINDER_LIVE_MSG_EXT_FLAG_DISABLE_SEND_EMOJI_SWITCH", 3, 8), new h("FINDER_LIVE_MSG_EXT_FLAG_ENABLE_SHOW_EMOJI_PANEL", 4, 16), new h("FINDER_LIVE_MSG_EXT_FLAG_GRAYOUT_SEND_EMOJI_SWITCH", 5, 32), new h("FINDER_LIVE_MSG_EXT_FLAG_ENABLE_AI_ASSISTANT_NOTIFICATION_SWITCH", 6, 64), new h("FINDER_LIVE_MSG_EXT_FLAG_ENABLE_SHOW_EMOJI_RECOMMEND_PANEL", 7, 128)};
        f422277d = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16, int i17) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f422277d.clone();
    }
}
