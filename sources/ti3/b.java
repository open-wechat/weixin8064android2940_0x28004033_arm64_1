package ti3;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.LyricsInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import ii3.u;
import ii3.v;
import java.util.List;
import kotlin.jvm.internal.o;
import ui3.y;
import ui3.z;

/* loaded from: classes12.dex */
public final class b implements EditorAudioView.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f364762a;

    public b(e eVar) {
        this.f364762a = eVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void a() {
        this.f364762a.f364773m.a();
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void c(AudioCacheInfo info) {
        o.g(info, "info");
        Bundle bundle = new Bundle();
        bundle.putParcelable("EDIT_VLOG_SEARCH_MUSIC_FINISH_PARCELABLE", info);
        this.f364762a.f364768e.l(y.R1, bundle);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void d(boolean z16, List lyricsInfos) {
        o.g(lyricsInfos, "lyricsInfos");
        if (lyricsInfos.isEmpty()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("EDIT_SELECT_MUSIC_LYRICS_LIST", new LyricsInfo(lyricsInfos));
        bundle.putBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN", z16);
        this.f364762a.f364768e.l(y.Z, bundle);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void e() {
        z.p(this.f364762a.f364768e, y.S1, null, 2, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void g(boolean z16) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_EDIT_ORIGIN_VOICE_MUTE_BOOLEAN", z16);
        this.f364762a.f364768e.l(y.X, bundle);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void i(AudioCacheInfo audioCacheInfo, String sourceTabType, View view, boolean z16, boolean z17, Bundle bundle) {
        o.g(sourceTabType, "sourceTabType");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void j(AudioCacheInfo audioCacheInfo) {
        e eVar = this.f364762a;
        if (audioCacheInfo == null) {
            eVar.f364770g.setVisibility(8);
            eVar.f364774n = null;
            eVar.f364773m.a();
            View view = eVar.f364771h;
            o.g(view, "view");
            view.setTag(R.id.f39513nl, is4.a.r(view.getContext(), R.string.f45938h0));
            Bundle bundle = new Bundle();
            bundle.putBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN", false);
            eVar.f364768e.l(y.Z, bundle);
            eVar.f364768e.l(y.f373256x, null);
            return;
        }
        if (audioCacheInfo.f146503o == 2) {
            eVar.f364773m.a();
            return;
        }
        eVar.f364770g.setVisibility(0);
        eVar.f364774n = audioCacheInfo;
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("EDIT_SELECT_MUSIC_PARCELABLE", audioCacheInfo);
        eVar.f364768e.l(y.Y, bundle2);
        eVar.f364773m.b(audioCacheInfo);
        yi3.h hVar = yi3.h.f437076a;
        hVar.n("KEY_MUSIC_ID_STRING", audioCacheInfo.b());
        hVar.n("KEY_MUSIC_INDEX_INT", Integer.valueOf(audioCacheInfo.f146504p == 4 ? 0 : audioCacheInfo.f146511w + 1));
        hVar.n("KEY_MUSIC_REQ_ID_INT", Long.valueOf(audioCacheInfo.f146512x));
        hVar.n("KEY_SEARCH_MUSIC_INT", Integer.valueOf(audioCacheInfo.f146504p == 4 ? 1 : 0));
        String str = audioCacheInfo.D;
        if (str == null) {
            str = "";
        }
        hVar.n("KEY_MUSIC_SESSION_BUFFER", str);
        View view2 = eVar.f364771h;
        o.g(view2, "view");
        view2.setTag(R.id.f39513nl, is4.a.r(view2.getContext(), R.string.f45937gz));
        u uVar = v.f270414h;
        v vVar = v.f270415i;
        if (vVar != null) {
            vVar.d(audioCacheInfo.f146496e, audioCacheInfo.f146504p);
        }
    }
}
