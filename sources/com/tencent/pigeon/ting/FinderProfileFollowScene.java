package com.tencent.pigeon.ting;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/pigeon/ting/FinderProfileFollowScene;", "", ShareConstants.DEXMODE_RAW, "", "(Ljava/lang/String;II)V", "getRaw", "()I", "TYPE_DEFAULT", "TYPE_PLAYER_MUSIC", "TYPE_PLAYER_AUDIO", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes14.dex */
public final class FinderProfileFollowScene {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FinderProfileFollowScene[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final FinderProfileFollowScene TYPE_DEFAULT = new FinderProfileFollowScene("TYPE_DEFAULT", 0, 0);
    public static final FinderProfileFollowScene TYPE_PLAYER_MUSIC = new FinderProfileFollowScene("TYPE_PLAYER_MUSIC", 1, 1);
    public static final FinderProfileFollowScene TYPE_PLAYER_AUDIO = new FinderProfileFollowScene("TYPE_PLAYER_AUDIO", 2, 2);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/FinderProfileFollowScene$Companion;", "", "()V", "ofRaw", "Lcom/tencent/pigeon/ting/FinderProfileFollowScene;", ShareConstants.DEXMODE_RAW, "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FinderProfileFollowScene ofRaw(int raw) {
            for (FinderProfileFollowScene finderProfileFollowScene : FinderProfileFollowScene.values()) {
                if (finderProfileFollowScene.getRaw() == raw) {
                    return finderProfileFollowScene;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ FinderProfileFollowScene[] $values() {
        return new FinderProfileFollowScene[]{TYPE_DEFAULT, TYPE_PLAYER_MUSIC, TYPE_PLAYER_AUDIO};
    }

    static {
        FinderProfileFollowScene[] finderProfileFollowSceneArr$values = $values();
        $VALUES = finderProfileFollowSceneArr$values;
        $ENTRIES = b.a(finderProfileFollowSceneArr$values);
        INSTANCE = new Companion(null);
    }

    private FinderProfileFollowScene(String str, int i16, int i17) {
        this.raw = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static FinderProfileFollowScene valueOf(String str) {
        return (FinderProfileFollowScene) Enum.valueOf(FinderProfileFollowScene.class, str);
    }

    public static FinderProfileFollowScene[] values() {
        return (FinderProfileFollowScene[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
