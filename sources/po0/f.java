package po0;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import js0.m7;
import js0.t3;
import js0.u3;

/* loaded from: classes6.dex */
public final class f extends fb4.c {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l f329128h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, Bundle bundle, com.tencent.mm.plugin.vlog.model.i0 i0Var) {
        super(bundle, i0Var);
        this.f329128h = lVar;
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void a() {
        c0.d(this.f329128h.f329147b, false, null, 3, null);
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void b(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = info.G == 5;
        m2.j("MicroMsg.MovieComposingMusicPicker", "[onClickEdit] isVideo:" + z16, null);
        di5.l lVar = this.f329128h.f329154i;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void c(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        info.toString();
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void d(boolean z16, List lyricsInfos) {
        kotlin.jvm.internal.o.g(lyricsInfos, "lyricsInfos");
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new t3(m7Var, null), 3, null);
        l lVar = this.f329128h;
        AudioCacheInfo audioCacheInfo = lVar.f329149d;
        AudioCacheInfo audioCacheInfo2 = lVar.f329149d;
        if (z16 && audioCacheInfo2 == null) {
            lVar.f329146a.toggleLyrics(false);
        }
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void e() {
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void g(boolean z16) {
        super.g(z16);
        this.f329128h.f329150e = z16;
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void j(AudioCacheInfo audioCacheInfo) {
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u uVar;
        MusicPickerDataFragment musicPickerDataFragment;
        super.j(audioCacheInfo);
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new u3(m7Var, null), 3, null);
        l lVar = this.f329128h;
        AudioCacheInfo audioCacheInfo2 = lVar.f329149d;
        if (audioCacheInfo2 != null) {
            gb4.b bVar = gb4.b.f237161a;
            int iJ = bVar.j(lVar.f329151f, audioCacheInfo2);
            Bundle bundleA = lVar.a();
            b bVar2 = lVar.f329147b.f329122b;
            bVar.d(audioCacheInfo2, "bgm_panel_song", "bgm_play_end", bundleA, iJ, bVar2 != null ? bVar2.o() : 0L);
        }
        l lVar2 = this.f329128h;
        lVar2.f329149d = audioCacheInfo;
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x xVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x) lVar2.f329146a.e().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x.class);
        lVar2.f329151f = (xVar == null || (musicPickerDataFragment = xVar.f147006p) == null) ? 0 : musicPickerDataFragment.O();
        if (this.f329128h.f329148c) {
            this.f329128h.f329147b.e(audioCacheInfo, this.f329128h.f329155j, new e(audioCacheInfo));
        } else if (audioCacheInfo != null) {
            zj3.n.f445315a.a(com.tencent.mm.plugin.vlog.model.i0.f165543f, audioCacheInfo);
        }
        l lVar3 = this.f329128h;
        di5.l lVar4 = lVar3.f329153h;
        if (lVar4 != null) {
            lVar4.invoke(lVar3.f329149d);
        }
        if (audioCacheInfo != null || (uVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u) this.f329128h.f329146a.e().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.class)) == null) {
            return;
        }
        uVar.c();
    }
}
