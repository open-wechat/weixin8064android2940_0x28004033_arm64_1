package rj3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.drawer.SingleVideoEditMusicPickerComponentLayout;
import com.tencent.mm.sdk.platformtools.m2;
import ei3.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import nj3.h;

/* loaded from: classes6.dex */
public final class b extends h {

    /* renamed from: o, reason: collision with root package name */
    public final String f346603o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, int i16) {
        super(context, i16);
        o.g(context, "context");
        this.f346603o = "MicroMsg.Finder.MusicPickerDrawer";
    }

    @Override // nj3.c
    public gj3.c a() {
        return new gj3.b(this.f311867d, 0, 2, null);
    }

    @Override // nj3.c
    public void b() {
        SingleVideoEditMusicPickerComponentLayout singleVideoEditMusicPickerComponentLayoutE = e();
        if (singleVideoEditMusicPickerComponentLayoutE != null) {
            singleVideoEditMusicPickerComponentLayoutE.o();
        }
    }

    @Override // nj3.h
    public MusicPickerComponentLayout c() {
        return new SingleVideoEditMusicPickerComponentLayout(this.f311867d, null);
    }

    public final SingleVideoEditMusicPickerComponentLayout e() {
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        if (musicPickerComponentLayoutD instanceof SingleVideoEditMusicPickerComponentLayout) {
            return (SingleVideoEditMusicPickerComponentLayout) musicPickerComponentLayoutD;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setLocalAudioList(List audioList) {
        o.g(audioList, "audioList");
        SingleVideoEditMusicPickerComponentLayout singleVideoEditMusicPickerComponentLayoutE = e();
        if (singleVideoEditMusicPickerComponentLayoutE != null) {
            singleVideoEditMusicPickerComponentLayoutE.setLocalAudioList(audioList);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setPlayMusicWhenSearchFinish(boolean z16) {
        SingleVideoEditMusicPickerComponentLayout singleVideoEditMusicPickerComponentLayoutE = e();
        if (singleVideoEditMusicPickerComponentLayoutE != null) {
            singleVideoEditMusicPickerComponentLayoutE.setPlayFirstSongOnRecommendFinish(z16);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setup(String videoPath, ArrayList imageList, long j16, long j17, boolean z16, k config, boolean z17) {
        o.g(videoPath, "videoPath");
        o.g(imageList, "imageList");
        o.g(config, "config");
        m2.j(this.f346603o, "setup: ", null);
        jj3.b bVar = new jj3.b(new jj3.a(config.f221642f.ordinal(), false, videoPath, imageList, j16, j17, config.f221637a, 2, null), z16, config, z17);
        SingleVideoEditMusicPickerComponentLayout singleVideoEditMusicPickerComponentLayoutE = e();
        if (singleVideoEditMusicPickerComponentLayoutE != null) {
            singleVideoEditMusicPickerComponentLayoutE.setupConfig(bVar);
        }
    }
}
