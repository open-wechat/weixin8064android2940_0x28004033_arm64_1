package tf2;

import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class x implements vp2.b {

    /* renamed from: d */
    public final /* synthetic */ FinderImgFeedMusicTag f364239d;

    public x(FinderImgFeedMusicTag finderImgFeedMusicTag) {
        this.f364239d = finderImgFeedMusicTag;
    }

    @Override // vp2.b
    public void X3(boolean z16) {
        StringBuilder sb6 = new StringBuilder("onHeadsetStateChange on:");
        sb6.append(z16);
        sb6.append(" isPlaying:");
        FinderImgFeedMusicTag finderImgFeedMusicTag = this.f364239d;
        uf2.h hVar = finderImgFeedMusicTag.player;
        sb6.append(hVar != null ? hVar.isPlaying() : false);
        m2.j("FinderImgFeedMusicTag", sb6.toString(), null);
        if (z16) {
            return;
        }
        uf2.h hVar2 = finderImgFeedMusicTag.player;
        if (hVar2 != null ? hVar2.isPlaying() : false) {
            finderImgFeedMusicTag.getOnHeadsetStateChangePauseMusicTag().invoke();
        }
    }
}
