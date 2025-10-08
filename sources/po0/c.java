package po0;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes6.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f329120d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar) {
        super(0);
        this.f329120d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zG;
        gb4.b bVar = gb4.b.f237161a;
        l lVar = this.f329120d;
        int iJ = bVar.j(lVar.f329151f, lVar.f329149d);
        l lVar2 = this.f329120d;
        AudioCacheInfo audioCacheInfo = lVar2.f329149d;
        if (audioCacheInfo != null) {
            Bundle bundleA = lVar2.a();
            b bVar2 = lVar2.f329147b.f329122b;
            bVar.d(audioCacheInfo, "bgm_panel_song", "bgm_play_end", bundleA, iJ, bVar2 != null ? bVar2.o() : 0L);
        }
        l lVar3 = this.f329120d;
        di5.q qVar = lVar3.f329152g;
        if (qVar != null) {
            AudioCacheInfo audioCacheInfo2 = lVar3.f329149d;
            com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u uVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u) lVar3.f329146a.e().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.u.class);
            if (uVar != null) {
                int i16 = com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a0.f146897a;
                zG = uVar.g(3);
            } else {
                zG = false;
            }
            qVar.invoke(audioCacheInfo2, Boolean.valueOf(zG), Boolean.valueOf(this.f329120d.f329150e));
        }
        return oh5.f0.f319900a;
    }
}
