package rq0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.fragment.MusicPickerDataFragment;

/* loaded from: classes6.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w6 f348026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(w6 w6Var) {
        super(1);
        this.f348026d = w6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x xVar;
        MusicPickerDataFragment musicPickerDataFragment;
        w6 w6Var = this.f348026d;
        w6Var.U3((AudioCacheInfo) obj);
        pq0.a0 a0Var = w6Var.L3().f348262w;
        po0.l lVar = w6Var.C;
        int iO = 0;
        if (lVar != null && (xVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x) lVar.f329146a.e().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.x.class)) != null && (musicPickerDataFragment = xVar.f147006p) != null) {
            iO = musicPickerDataFragment.O();
        }
        if (a0Var != null) {
            a0Var.F = iO;
        }
        return oh5.f0.f319900a;
    }
}
