package x74;

import com.tencent.pigeon.ting.FinderProfileFollowScene;

/* loaded from: classes14.dex */
public abstract class c {
    public static final int a(long j16) {
        if (j16 == FinderProfileFollowScene.TYPE_PLAYER_AUDIO.ordinal()) {
            return 15;
        }
        return j16 == ((long) FinderProfileFollowScene.TYPE_PLAYER_MUSIC.ordinal()) ? 14 : 0;
    }
}
