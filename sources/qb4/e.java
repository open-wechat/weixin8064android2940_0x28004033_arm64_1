package qb4;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.autogen.mmdata.rpt.TestKvReportStruct;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.LyricsInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class e extends fb4.c {

    /* renamed from: h */
    public final /* synthetic */ ui3.z f335262h;

    /* renamed from: i */
    public final /* synthetic */ k f335263i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ui3.z zVar, k kVar, Bundle bundle, com.tencent.mm.plugin.vlog.model.i0 i0Var) {
        super(bundle, i0Var);
        this.f335262h = zVar;
        this.f335263i = kVar;
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void a() {
        this.f335263i.D();
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void c(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        Bundle bundle = new Bundle();
        bundle.putParcelable("EDIT_VLOG_SEARCH_MUSIC_FINISH_PARCELABLE", info);
        this.f335262h.l(ui3.y.R1, bundle);
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void d(boolean z16, List lyricsInfos) {
        kotlin.jvm.internal.o.g(lyricsInfos, "lyricsInfos");
        Bundle bundle = new Bundle();
        if (lyricsInfos.isEmpty()) {
            bundle.putBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN", false);
        } else {
            bundle.putBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN", z16);
            bundle.putParcelable("EDIT_SELECT_MUSIC_LYRICS_LIST", new LyricsInfo(lyricsInfos));
        }
        this.f335262h.l(ui3.y.Z, bundle);
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void e() {
        ui3.z.p(this.f335262h, ui3.y.S1, null, 2, null);
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void g(boolean z16) {
        super.g(z16);
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_EDIT_ORIGIN_VOICE_MUTE_BOOLEAN", z16);
        this.f335262h.l(ui3.y.X, bundle);
    }

    @Override // fb4.c, com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void j(AudioCacheInfo audioCacheInfo) {
        super.j(audioCacheInfo);
        m2.j("MusicPickerReportCallback", "onAudioSelected:" + audioCacheInfo, null);
        k kVar = this.f335263i;
        if (kotlin.jvm.internal.o.b(kVar.f335321r, audioCacheInfo)) {
            if (kVar.f335321r != null) {
                kVar.G();
                return;
            }
            return;
        }
        ImageView imageView = kVar.f335315i;
        ui3.z zVar = this.f335262h;
        if (audioCacheInfo == null) {
            kVar.f335326w = 0L;
            kVar.f335321r = audioCacheInfo;
            m2.j("MicroMsg.EditAddMusicPlugin", "unSelectAudio: ", null);
            imageView.setVisibility(8);
            kVar.f335321r = null;
            kVar.D();
            kVar.M("");
            ui3.z.p(zVar, ui3.y.Y, null, 2, null);
            Bundle bundle = new Bundle();
            bundle.putBoolean("EDIT_SELECT_MUSIC_LYRICS_BOOLEAN", false);
            zVar.l(ui3.y.Z, bundle);
            zVar.l(ui3.y.f373256x, null);
            return;
        }
        if (audioCacheInfo.f146503o == 2) {
            ui3.z.p(zVar, ui3.y.U, null, 2, null);
            return;
        }
        m2.j("MusicPickerReportCallback", "play music:" + audioCacheInfo.f146497f + " cached:" + audioCacheInfo.f146501m + " cachePath:" + audioCacheInfo.f146500i + "  cacheFile:" + w6.k(audioCacheInfo.f146500i) + ", soundTrack=" + audioCacheInfo.f146504p, null);
        if ((audioCacheInfo.f146501m && TextUtils.isEmpty(audioCacheInfo.f146500i)) || (!audioCacheInfo.f146501m && TextUtils.isEmpty(audioCacheInfo.f146497f))) {
            TestKvReportStruct testKvReportStruct = new TestKvReportStruct();
            testKvReportStruct.f58163g = 2020;
            testKvReportStruct.f58162f = testKvReportStruct.b("MsgExt", "null music url", true);
            testKvReportStruct.k();
            return;
        }
        kVar.M(audioCacheInfo.f146508t);
        imageView.setVisibility(0);
        kVar.f335321r = audioCacheInfo;
        ui3.z.p(zVar, ui3.y.Y, null, 2, null);
        kVar.f335319p.b(audioCacheInfo);
        kVar.f335326w = audioCacheInfo.f146505q;
        Iterator it = ((ArrayList) kVar.f335327x).iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        yi3.h hVar = yi3.h.f437076a;
        hVar.n("KEY_MUSIC_INDEX_INT", Integer.valueOf(audioCacheInfo.f146504p == 4 ? 0 : audioCacheInfo.f146511w + 1));
        hVar.n("KEY_MUSIC_REQ_ID_INT", Long.valueOf(audioCacheInfo.f146512x));
        hVar.n("KEY_SEARCH_MUSIC_INT", Integer.valueOf(audioCacheInfo.f146504p == 4 ? 1 : 0));
        ii3.v vVar = ii3.v.f270415i;
        if (vVar != null) {
            vVar.d(audioCacheInfo.f146496e, audioCacheInfo.f146504p);
        }
    }
}
