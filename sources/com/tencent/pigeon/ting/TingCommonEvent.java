package com.tencent.pigeon.ting;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/pigeon/ting/TingCommonEvent;", "", ShareConstants.DEXMODE_RAW, "", "(Ljava/lang/String;II)V", "getRaw", "()I", "UNKNOWN", "CATEGORY_LIKE_STATUS_CHANGE", "CATEGORY_INFO_EDITED", "CATEGORY_PUBLIC_STATUS_CHANGE", "CATEGORY_DELETED", "CATEGORY_RELOAD", "LISTEN_ITEM_ADD_TO_LATER", "LISTEN_ITEM_STAR", "OPEN_FULL_SCREEN_PLAYER", "OPEN_PLAYING_TAPE_DETAIL", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TingCommonEvent {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ TingCommonEvent[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final TingCommonEvent UNKNOWN = new TingCommonEvent("UNKNOWN", 0, 0);
    public static final TingCommonEvent CATEGORY_LIKE_STATUS_CHANGE = new TingCommonEvent("CATEGORY_LIKE_STATUS_CHANGE", 1, 1);
    public static final TingCommonEvent CATEGORY_INFO_EDITED = new TingCommonEvent("CATEGORY_INFO_EDITED", 2, 2);
    public static final TingCommonEvent CATEGORY_PUBLIC_STATUS_CHANGE = new TingCommonEvent("CATEGORY_PUBLIC_STATUS_CHANGE", 3, 3);
    public static final TingCommonEvent CATEGORY_DELETED = new TingCommonEvent("CATEGORY_DELETED", 4, 4);
    public static final TingCommonEvent CATEGORY_RELOAD = new TingCommonEvent("CATEGORY_RELOAD", 5, 5);
    public static final TingCommonEvent LISTEN_ITEM_ADD_TO_LATER = new TingCommonEvent("LISTEN_ITEM_ADD_TO_LATER", 6, 6);
    public static final TingCommonEvent LISTEN_ITEM_STAR = new TingCommonEvent("LISTEN_ITEM_STAR", 7, 7);
    public static final TingCommonEvent OPEN_FULL_SCREEN_PLAYER = new TingCommonEvent("OPEN_FULL_SCREEN_PLAYER", 8, 8);
    public static final TingCommonEvent OPEN_PLAYING_TAPE_DETAIL = new TingCommonEvent("OPEN_PLAYING_TAPE_DETAIL", 9, 9);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/TingCommonEvent$Companion;", "", "()V", "ofRaw", "Lcom/tencent/pigeon/ting/TingCommonEvent;", ShareConstants.DEXMODE_RAW, "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TingCommonEvent ofRaw(int raw) {
            for (TingCommonEvent tingCommonEvent : TingCommonEvent.values()) {
                if (tingCommonEvent.getRaw() == raw) {
                    return tingCommonEvent;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ TingCommonEvent[] $values() {
        return new TingCommonEvent[]{UNKNOWN, CATEGORY_LIKE_STATUS_CHANGE, CATEGORY_INFO_EDITED, CATEGORY_PUBLIC_STATUS_CHANGE, CATEGORY_DELETED, CATEGORY_RELOAD, LISTEN_ITEM_ADD_TO_LATER, LISTEN_ITEM_STAR, OPEN_FULL_SCREEN_PLAYER, OPEN_PLAYING_TAPE_DETAIL};
    }

    static {
        TingCommonEvent[] tingCommonEventArr$values = $values();
        $VALUES = tingCommonEventArr$values;
        $ENTRIES = b.a(tingCommonEventArr$values);
        INSTANCE = new Companion(null);
    }

    private TingCommonEvent(String str, int i16, int i17) {
        this.raw = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static TingCommonEvent valueOf(String str) {
        return (TingCommonEvent) Enum.valueOf(TingCommonEvent.class, str);
    }

    public static TingCommonEvent[] values() {
        return (TingCommonEvent[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
