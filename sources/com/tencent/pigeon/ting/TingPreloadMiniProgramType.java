package com.tencent.pigeon.ting;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\f"}, d2 = {"Lcom/tencent/pigeon/ting/TingPreloadMiniProgramType;", "", ShareConstants.DEXMODE_RAW, "", "(Ljava/lang/String;II)V", "getRaw", "()I", "NONE", "MINI_PROGRAM", "MINI_GAME", "NATIVE_MINI_PROGRAM", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TingPreloadMiniProgramType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ TingPreloadMiniProgramType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final TingPreloadMiniProgramType NONE = new TingPreloadMiniProgramType("NONE", 0, 0);
    public static final TingPreloadMiniProgramType MINI_PROGRAM = new TingPreloadMiniProgramType("MINI_PROGRAM", 1, 1);
    public static final TingPreloadMiniProgramType MINI_GAME = new TingPreloadMiniProgramType("MINI_GAME", 2, 2);
    public static final TingPreloadMiniProgramType NATIVE_MINI_PROGRAM = new TingPreloadMiniProgramType("NATIVE_MINI_PROGRAM", 3, 3);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/TingPreloadMiniProgramType$Companion;", "", "()V", "ofRaw", "Lcom/tencent/pigeon/ting/TingPreloadMiniProgramType;", ShareConstants.DEXMODE_RAW, "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TingPreloadMiniProgramType ofRaw(int raw) {
            for (TingPreloadMiniProgramType tingPreloadMiniProgramType : TingPreloadMiniProgramType.values()) {
                if (tingPreloadMiniProgramType.getRaw() == raw) {
                    return tingPreloadMiniProgramType;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ TingPreloadMiniProgramType[] $values() {
        return new TingPreloadMiniProgramType[]{NONE, MINI_PROGRAM, MINI_GAME, NATIVE_MINI_PROGRAM};
    }

    static {
        TingPreloadMiniProgramType[] tingPreloadMiniProgramTypeArr$values = $values();
        $VALUES = tingPreloadMiniProgramTypeArr$values;
        $ENTRIES = b.a(tingPreloadMiniProgramTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private TingPreloadMiniProgramType(String str, int i16, int i17) {
        this.raw = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static TingPreloadMiniProgramType valueOf(String str) {
        return (TingPreloadMiniProgramType) Enum.valueOf(TingPreloadMiniProgramType.class, str);
    }

    public static TingPreloadMiniProgramType[] values() {
        return (TingPreloadMiniProgramType[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
