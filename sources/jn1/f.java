package jn1;

import com.tencent.mm.feature_api.recordvideo.INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo;
import com.tencent.mm.plugin.cast.ui.CastUIC;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wq4.u54;

/* loaded from: classes12.dex */
public final class f implements EditorAudioView.a {

    /* renamed from: a */
    public final /* synthetic */ CastUIC f281393a;

    public f(CastUIC castUIC) {
        this.f281393a = castUIC;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void a() {
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void c(AudioCacheInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void d(boolean z16, List lyricsInfos) {
        kotlin.jvm.internal.o.g(lyricsInfos, "lyricsInfos");
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void e() {
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void g(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView.a
    public void j(AudioCacheInfo audioCacheInfo) {
        INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo;
        String strValueOf;
        Map map = dk3.e.f212159a;
        String str = (String) this.f281393a.f90102g.getValue();
        kotlin.jvm.internal.o.f(str, "access$getActivityCallbackId(...)");
        if (audioCacheInfo != null) {
            u54 u54Var = audioCacheInfo.A;
            if (u54Var == null || (strValueOf = u54Var.f411343d) == null) {
                strValueOf = String.valueOf(audioCacheInfo.f146496e);
            }
            String str2 = strValueOf;
            String str3 = audioCacheInfo.f146497f;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = str3;
            String str5 = audioCacheInfo.f146508t;
            ArrayList arrayList = audioCacheInfo.f146499h;
            String str6 = audioCacheInfo.f146510v;
            int i16 = audioCacheInfo.f146505q;
            u54 u54Var2 = audioCacheInfo.A;
            iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo = new INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo(str2, str4, str5, arrayList, str6, i16, (u54Var2 != null ? u54Var2.f411343d : null) == null ? 0 : 1);
        } else {
            iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo = null;
        }
        m2.j("MicroMsg.NewLifeMusicPanelFeatureService", "callRet " + str + ", " + iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo + ", true", null);
        di5.p pVar = (di5.p) ((LinkedHashMap) dk3.e.f212159a).get(str);
        if (pVar != null) {
            pVar.invoke(iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo, Boolean.TRUE);
        }
    }
}
