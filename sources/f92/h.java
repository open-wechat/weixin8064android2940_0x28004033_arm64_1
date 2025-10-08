package f92;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f227507d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f227507d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RipperAnimateView waveView = this.f227507d.getWaveView();
        if (waveView != null) {
            waveView.setColor(iIntValue);
        }
        return f0.f319900a;
    }
}
