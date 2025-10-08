package cn2;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes12.dex */
public final class c implements EditorAudioView.a {

    /* renamed from: a */
    public final /* synthetic */ e f25427a;

    public c(e eVar) {
        this.f25427a = eVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void a() {
        this.f25427a.b();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void c(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        Bundle bundle = new Bundle();
        bundle.putParcelable("EDIT_VLOG_SEARCH_MUSIC_FINISH_PARCELABLE", info);
        this.f25427a.f25433e.l(ui3.y.R1, bundle);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void d(boolean z16, List lyricsInfos) {
        kotlin.jvm.internal.o.g(lyricsInfos, "lyricsInfos");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void e() {
        ui3.z.p(this.f25427a.f25433e, ui3.y.S1, null, 2, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void g(boolean z16) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_EDIT_ORIGIN_VOICE_MUTE_BOOLEAN", z16);
        this.f25427a.f25433e.l(ui3.y.X, bundle);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void j(AudioCacheInfo audioCacheInfo) {
        e eVar = this.f25427a;
        if (kotlin.jvm.internal.o.b(eVar.f25439n, audioCacheInfo)) {
            if (eVar.f25439n != null) {
                eVar.c();
                return;
            }
            return;
        }
        ui3.z zVar = eVar.f25433e;
        if (audioCacheInfo == null) {
            eVar.f25439n = audioCacheInfo;
            ti3.h hVar = eVar.f25434f;
            if (hVar != null) {
                m2.j(hVar.f364782b, "reset music", null);
                y64.v vVar = hVar.f364783c;
                if (vVar != null) {
                    vVar.stop();
                }
                y64.v vVar2 = hVar.f364783c;
                if (vVar2 != null) {
                    vVar2.recycle();
                }
                hVar.f364783c = null;
            }
            ui3.z.p(zVar, ui3.y.Y, null, 2, null);
            Bundle bundle = new Bundle();
            bundle.putBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN", false);
            zVar.l(ui3.y.Z, bundle);
            zVar.l(ui3.y.f373256x, null);
            return;
        }
        if (audioCacheInfo.f146503o == 2) {
            eVar.b();
            ui3.z.p(zVar, ui3.y.U, null, 2, null);
            return;
        }
        eVar.f25439n = audioCacheInfo;
        ui3.z.p(zVar, ui3.y.Y, null, 2, null);
        if (eVar.f25441p) {
            eVar.f25441p = false;
            EditorAudioView editorAudioView = eVar.f25435g;
            if (editorAudioView != null) {
                editorAudioView.postDelayed(eVar.f25444s, eVar.f25442q);
            }
        } else if (eVar.f25440o) {
            ti3.h hVar2 = eVar.f25434f;
            if (hVar2 != null) {
                hVar2.b(eVar.f25439n);
            }
        } else {
            ti3.h hVar3 = eVar.f25434f;
            if (hVar3 != null) {
                hVar3.c(eVar.f25439n);
            }
        }
        ii3.v vVar3 = ii3.v.f270415i;
        if (vVar3 != null) {
            vVar3.d(audioCacheInfo.f146496e, audioCacheInfo.f146504p);
        }
    }
}
