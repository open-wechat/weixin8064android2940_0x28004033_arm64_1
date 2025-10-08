package wj3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.view.FinderMusicPickerComponentLayout;
import com.tencent.mm.sdk.platformtools.m2;
import ei3.k;
import java.util.ArrayList;
import java.util.List;
import jj3.b;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nj3.h;

/* loaded from: classes6.dex */
public final class a extends h {

    /* renamed from: o, reason: collision with root package name */
    public final String f392506o;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, int i16, int i17, i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        o.g(context, "context");
        super(context, i16);
        this.f392506o = "MicroMsg.Finder.MusicPickerDrawer";
    }

    @Override // nj3.c
    public void b() {
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        FinderMusicPickerComponentLayout finderMusicPickerComponentLayout = musicPickerComponentLayoutD instanceof FinderMusicPickerComponentLayout ? (FinderMusicPickerComponentLayout) musicPickerComponentLayoutD : null;
        if (finderMusicPickerComponentLayout != null) {
            finderMusicPickerComponentLayout.o();
        }
    }

    @Override // nj3.h
    public MusicPickerComponentLayout c() {
        return new FinderMusicPickerComponentLayout(this.f311867d, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setLocalAudioList(List audioList) {
        o.g(audioList, "audioList");
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        FinderMusicPickerComponentLayout finderMusicPickerComponentLayout = musicPickerComponentLayoutD instanceof FinderMusicPickerComponentLayout ? (FinderMusicPickerComponentLayout) musicPickerComponentLayoutD : null;
        if (finderMusicPickerComponentLayout != null) {
            finderMusicPickerComponentLayout.setLocalAudioList(audioList);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setPlayMusicWhenSearchFinish(boolean z16) {
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        FinderMusicPickerComponentLayout finderMusicPickerComponentLayout = musicPickerComponentLayoutD instanceof FinderMusicPickerComponentLayout ? (FinderMusicPickerComponentLayout) musicPickerComponentLayoutD : null;
        if (finderMusicPickerComponentLayout != null) {
            finderMusicPickerComponentLayout.setPlayFirstSongOnRecommendFinish(z16);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setup(String videoPath, ArrayList imageList, long j16, long j17, boolean z16, k config, boolean z17) {
        o.g(videoPath, "videoPath");
        o.g(imageList, "imageList");
        o.g(config, "config");
        m2.j(this.f392506o, "setup: ", null);
        b bVar = new b(new jj3.a(config.f221642f.ordinal(), false, videoPath, imageList, j16, j17, config.f221637a, 2, null), z16, config, z17);
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        FinderMusicPickerComponentLayout finderMusicPickerComponentLayout = musicPickerComponentLayoutD instanceof FinderMusicPickerComponentLayout ? (FinderMusicPickerComponentLayout) musicPickerComponentLayoutD : null;
        if (finderMusicPickerComponentLayout != null) {
            finderMusicPickerComponentLayout.setupConfig(bVar);
        }
    }
}
