package f92;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ d f227500d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(1);
        this.f227500d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RipperAnimateView waveView = this.f227500d.getWaveView();
        if (waveView != null) {
            waveView.setColor(iIntValue);
        }
        return f0.f319900a;
    }
}
