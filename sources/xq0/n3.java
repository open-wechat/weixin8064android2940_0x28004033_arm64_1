package xq0;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment;
import java.util.List;

/* loaded from: classes6.dex */
public final class n3 extends fb4.c {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s3 f426576h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(s3 s3Var, Bundle bundle, com.tencent.mm.plugin.vlog.model.i0 i0Var) {
        super(bundle, i0Var);
        this.f426576h = s3Var;
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void a() {
        po0.c0.d(this.f426576h.f426698b, false, null, 3, null);
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void b(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = info.G == 5;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingMusicPicker", "[onClickEdit] isVideo:" + z16, null);
        di5.l lVar = this.f426576h.f426704h;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void d(boolean z16, List lyricsInfos) {
        kotlin.jvm.internal.o.g(lyricsInfos, "lyricsInfos");
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void j(AudioCacheInfo audioCacheInfo) {
        MusicPickerDataFragment musicPickerDataFragment;
        super.j(audioCacheInfo);
        s3 s3Var = this.f426576h;
        AudioCacheInfo audioCacheInfo2 = s3Var.f426700d;
        if (audioCacheInfo2 != null) {
            gb4.b bVar = gb4.b.f237161a;
            int iJ = bVar.j(s3Var.f426701e, audioCacheInfo2);
            Bundle bundleA = s3Var.a();
            po0.b bVar2 = s3Var.f426698b.f329122b;
            bVar.d(audioCacheInfo2, "bgm_panel_song", "bgm_play_end", bundleA, iJ, bVar2 != null ? bVar2.o() : 0L);
        }
        s3 s3Var2 = this.f426576h;
        s3Var2.f426700d = audioCacheInfo;
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x xVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x) s3Var2.f426697a.e().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x.class);
        s3Var2.f426701e = (xVar == null || (musicPickerDataFragment = xVar.f147006p) == null) ? 0 : musicPickerDataFragment.O();
        if (this.f426576h.f426699c) {
            this.f426576h.f426698b.e(audioCacheInfo, this.f426576h.f426705i, new m3(audioCacheInfo));
        } else if (audioCacheInfo != null) {
            zj3.n.f445315a.a(com.tencent.mm.plugin.vlog.model.i0.f165542e, audioCacheInfo);
        }
        s3 s3Var3 = this.f426576h;
        di5.l lVar = s3Var3.f426703g;
        if (lVar != null) {
            lVar.invoke(s3Var3.f426700d);
        }
    }
}
