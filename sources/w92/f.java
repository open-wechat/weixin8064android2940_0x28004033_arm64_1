package w92;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class f extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g f389927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f389927d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RipperAnimateView waveView = this.f389927d.getWaveView();
        if (waveView != null) {
            waveView.setColor(iIntValue);
        }
        return f0.f319900a;
    }
}
