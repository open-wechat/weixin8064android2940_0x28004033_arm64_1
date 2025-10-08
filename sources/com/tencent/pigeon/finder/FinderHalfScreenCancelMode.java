package com.tencent.pigeon.finder;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r"}, d2 = {"Lcom/tencent/pigeon/finder/FinderHalfScreenCancelMode;", "", ShareConstants.DEXMODE_RAW, "", "(Ljava/lang/String;II)V", "getRaw", "()I", "UNKNOWN", "DRAG", "CLICK_BG", "BACK_PRESSED", "CLOSE_BTN", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class FinderHalfScreenCancelMode {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FinderHalfScreenCancelMode[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final FinderHalfScreenCancelMode UNKNOWN = new FinderHalfScreenCancelMode("UNKNOWN", 0, 0);
    public static final FinderHalfScreenCancelMode DRAG = new FinderHalfScreenCancelMode("DRAG", 1, 1);
    public static final FinderHalfScreenCancelMode CLICK_BG = new FinderHalfScreenCancelMode("CLICK_BG", 2, 2);
    public static final FinderHalfScreenCancelMode BACK_PRESSED = new FinderHalfScreenCancelMode("BACK_PRESSED", 3, 3);
    public static final FinderHalfScreenCancelMode CLOSE_BTN = new FinderHalfScreenCancelMode("CLOSE_BTN", 4, 4);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/finder/FinderHalfScreenCancelMode$Companion;", "", "()V", "ofRaw", "Lcom/tencent/pigeon/finder/FinderHalfScreenCancelMode;", ShareConstants.DEXMODE_RAW, "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FinderHalfScreenCancelMode ofRaw(int raw) {
            for (FinderHalfScreenCancelMode finderHalfScreenCancelMode : FinderHalfScreenCancelMode.values()) {
                if (finderHalfScreenCancelMode.getRaw() == raw) {
                    return finderHalfScreenCancelMode;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ FinderHalfScreenCancelMode[] $values() {
        return new FinderHalfScreenCancelMode[]{UNKNOWN, DRAG, CLICK_BG, BACK_PRESSED, CLOSE_BTN};
    }

    static {
        FinderHalfScreenCancelMode[] finderHalfScreenCancelModeArr$values = $values();
        $VALUES = finderHalfScreenCancelModeArr$values;
        $ENTRIES = b.a(finderHalfScreenCancelModeArr$values);
        INSTANCE = new Companion(null);
    }

    private FinderHalfScreenCancelMode(String str, int i16, int i17) {
        this.raw = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static FinderHalfScreenCancelMode valueOf(String str) {
        return (FinderHalfScreenCancelMode) Enum.valueOf(FinderHalfScreenCancelMode.class, str);
    }

    public static FinderHalfScreenCancelMode[] values() {
        return (FinderHalfScreenCancelMode[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
