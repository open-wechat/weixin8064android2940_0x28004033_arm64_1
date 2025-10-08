package com.tencent.pigeon.finder;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/finder/FinderFlutterParamKey;", "", ShareConstants.DEXMODE_RAW, "", "(Ljava/lang/String;II)V", "getRaw", "()I", "FEED_ID", "SESSION_BUFFER", "COMMENT_SCENE", "HALF_SCREEN_MAX_HEIGHT", "POI_INFO", "POI_FAV_SELECTED", "POI_IS_FINDER_HALF_SCREEN", "POI_SHOW_TAKE_CAR_BTN", "POI_DATA_REPORT_JSON", "POI_DATA_REPORT_JSON_FOR_PAGE", "DISLIKE_V2ENABLED", "POI_ENABLE_SHOW_ETA", "POI_AUTH_SCENE", "POI_DETAIL_REPORT_MODEL", "POI_ETAREPORT_MODEL", "POI_DETAIL_SHOW_FINDER_STREAM_CONTENT", "TING_ENTRY_TYPE", "TING_ENTRY_TEENAGER_REST_WATCHED_MINUTES", "FINDER_CONTEXT_ID", "FINDER_TAB_CONTEXT_ID", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class FinderFlutterParamKey {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FinderFlutterParamKey[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final FinderFlutterParamKey FEED_ID = new FinderFlutterParamKey("FEED_ID", 0, 0);
    public static final FinderFlutterParamKey SESSION_BUFFER = new FinderFlutterParamKey("SESSION_BUFFER", 1, 1);
    public static final FinderFlutterParamKey COMMENT_SCENE = new FinderFlutterParamKey("COMMENT_SCENE", 2, 2);
    public static final FinderFlutterParamKey HALF_SCREEN_MAX_HEIGHT = new FinderFlutterParamKey("HALF_SCREEN_MAX_HEIGHT", 3, 3);
    public static final FinderFlutterParamKey POI_INFO = new FinderFlutterParamKey("POI_INFO", 4, 4);
    public static final FinderFlutterParamKey POI_FAV_SELECTED = new FinderFlutterParamKey("POI_FAV_SELECTED", 5, 5);
    public static final FinderFlutterParamKey POI_IS_FINDER_HALF_SCREEN = new FinderFlutterParamKey("POI_IS_FINDER_HALF_SCREEN", 6, 6);
    public static final FinderFlutterParamKey POI_SHOW_TAKE_CAR_BTN = new FinderFlutterParamKey("POI_SHOW_TAKE_CAR_BTN", 7, 7);
    public static final FinderFlutterParamKey POI_DATA_REPORT_JSON = new FinderFlutterParamKey("POI_DATA_REPORT_JSON", 8, 8);
    public static final FinderFlutterParamKey POI_DATA_REPORT_JSON_FOR_PAGE = new FinderFlutterParamKey("POI_DATA_REPORT_JSON_FOR_PAGE", 9, 9);
    public static final FinderFlutterParamKey DISLIKE_V2ENABLED = new FinderFlutterParamKey("DISLIKE_V2ENABLED", 10, 10);
    public static final FinderFlutterParamKey POI_ENABLE_SHOW_ETA = new FinderFlutterParamKey("POI_ENABLE_SHOW_ETA", 11, 11);
    public static final FinderFlutterParamKey POI_AUTH_SCENE = new FinderFlutterParamKey("POI_AUTH_SCENE", 12, 12);
    public static final FinderFlutterParamKey POI_DETAIL_REPORT_MODEL = new FinderFlutterParamKey("POI_DETAIL_REPORT_MODEL", 13, 13);
    public static final FinderFlutterParamKey POI_ETAREPORT_MODEL = new FinderFlutterParamKey("POI_ETAREPORT_MODEL", 14, 14);
    public static final FinderFlutterParamKey POI_DETAIL_SHOW_FINDER_STREAM_CONTENT = new FinderFlutterParamKey("POI_DETAIL_SHOW_FINDER_STREAM_CONTENT", 15, 15);
    public static final FinderFlutterParamKey TING_ENTRY_TYPE = new FinderFlutterParamKey("TING_ENTRY_TYPE", 16, 16);
    public static final FinderFlutterParamKey TING_ENTRY_TEENAGER_REST_WATCHED_MINUTES = new FinderFlutterParamKey("TING_ENTRY_TEENAGER_REST_WATCHED_MINUTES", 17, 17);
    public static final FinderFlutterParamKey FINDER_CONTEXT_ID = new FinderFlutterParamKey("FINDER_CONTEXT_ID", 18, 18);
    public static final FinderFlutterParamKey FINDER_TAB_CONTEXT_ID = new FinderFlutterParamKey("FINDER_TAB_CONTEXT_ID", 19, 19);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/finder/FinderFlutterParamKey$Companion;", "", "()V", "ofRaw", "Lcom/tencent/pigeon/finder/FinderFlutterParamKey;", ShareConstants.DEXMODE_RAW, "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FinderFlutterParamKey ofRaw(int raw) {
            for (FinderFlutterParamKey finderFlutterParamKey : FinderFlutterParamKey.values()) {
                if (finderFlutterParamKey.getRaw() == raw) {
                    return finderFlutterParamKey;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ FinderFlutterParamKey[] $values() {
        return new FinderFlutterParamKey[]{FEED_ID, SESSION_BUFFER, COMMENT_SCENE, HALF_SCREEN_MAX_HEIGHT, POI_INFO, POI_FAV_SELECTED, POI_IS_FINDER_HALF_SCREEN, POI_SHOW_TAKE_CAR_BTN, POI_DATA_REPORT_JSON, POI_DATA_REPORT_JSON_FOR_PAGE, DISLIKE_V2ENABLED, POI_ENABLE_SHOW_ETA, POI_AUTH_SCENE, POI_DETAIL_REPORT_MODEL, POI_ETAREPORT_MODEL, POI_DETAIL_SHOW_FINDER_STREAM_CONTENT, TING_ENTRY_TYPE, TING_ENTRY_TEENAGER_REST_WATCHED_MINUTES, FINDER_CONTEXT_ID, FINDER_TAB_CONTEXT_ID};
    }

    static {
        FinderFlutterParamKey[] finderFlutterParamKeyArr$values = $values();
        $VALUES = finderFlutterParamKeyArr$values;
        $ENTRIES = b.a(finderFlutterParamKeyArr$values);
        INSTANCE = new Companion(null);
    }

    private FinderFlutterParamKey(String str, int i16, int i17) {
        this.raw = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static FinderFlutterParamKey valueOf(String str) {
        return (FinderFlutterParamKey) Enum.valueOf(FinderFlutterParamKey.class, str);
    }

    public static FinderFlutterParamKey[] values() {
        return (FinderFlutterParamKey[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
