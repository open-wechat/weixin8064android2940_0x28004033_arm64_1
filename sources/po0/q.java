package po0;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.MovieComposingMusicPickerComponentLayout;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class q extends nj3.h {

    /* renamed from: o, reason: collision with root package name */
    public final di5.l f329168o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, di5.l ignoreBackgroundTouchEvent) {
        super(context, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(ignoreBackgroundTouchEvent, "ignoreBackgroundTouchEvent");
        this.f329168o = ignoreBackgroundTouchEvent;
    }

    public static void f(q qVar, String videoPath, ArrayList imageList, long j16, long j17, boolean z16, int i16, Object obj) {
        boolean z17 = (i16 & 16) != 0 ? false : z16;
        qVar.getClass();
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(imageList, "imageList");
        m2.j("MicroMsg.MovieComposingMusicPickerDrawerImpl", "setup: ", null);
        ei3.k kVar = new ei3.k();
        kVar.f221642f = ei3.v.f221700h;
        kVar.f221638b = true;
        kVar.f221640d = true;
        qVar.e().s(new jj3.b(new jj3.a(10, true, videoPath, imageList, j16, j17, false, 64, null), false, kVar, false), z17);
    }

    @Override // nj3.c
    public gj3.c a() {
        return new p(this, this.f311867d);
    }

    @Override // nj3.c
    public void b() {
        e().p();
    }

    @Override // nj3.h
    public MusicPickerComponentLayout c() {
        MovieComposingMusicPickerComponentLayout movieComposingMusicPickerComponentLayout = new MovieComposingMusicPickerComponentLayout(this.f311867d, null);
        movieComposingMusicPickerComponentLayout.setMusicPickerDrawer(this);
        return movieComposingMusicPickerComponentLayout;
    }

    @Override // nj3.d
    public void close() throws Resources.NotFoundException {
        fj3.u uVar = this.f311869f;
        if (uVar != null) {
            MMCustomDraggableLayout.a(uVar, false, 1, null);
        }
    }

    public final MovieComposingMusicPickerComponentLayout e() {
        MusicPickerComponentLayout musicPickerComponentLayoutD = d();
        kotlin.jvm.internal.o.e(musicPickerComponentLayoutD, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.movie_composing.music.MovieComposingMusicPickerComponentLayout");
        return (MovieComposingMusicPickerComponentLayout) musicPickerComponentLayoutD;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void onSelectMusic(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        e().r(info);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setLocalAudioList(List audioList) {
        kotlin.jvm.internal.o.g(audioList, "audioList");
        e().setLocalAudioList(audioList);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setPlayMusicWhenSearchFinish(boolean z16) {
        e().setPlayFirstSongOnRecommendFinish(z16);
    }
}
