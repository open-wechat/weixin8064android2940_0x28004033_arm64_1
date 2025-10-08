package dh3;

import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarTipsView;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RadarTipsView f211536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(RadarTipsView radarTipsView) {
        super(0);
        this.f211536d = radarTipsView;
    }

    @Override // di5.a
    public Object invoke() {
        return AnimationUtils.loadAnimation(this.f211536d.getContext(), R.anim.dm);
    }
}
