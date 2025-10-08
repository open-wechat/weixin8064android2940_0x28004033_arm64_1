package w92;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f389933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar) {
        super(1);
        this.f389933d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        RipperAnimateView ripperAnimateView = this.f389933d.F;
        if (ripperAnimateView != null) {
            ripperAnimateView.setColor(iIntValue);
        }
        return f0.f319900a;
    }
}
