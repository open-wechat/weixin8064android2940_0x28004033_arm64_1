package kb2;

import android.view.animation.AccelerateInterpolator;
import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import v72.i0;

/* loaded from: classes3.dex */
public final class h implements k0 {

    /* renamed from: d */
    public final /* synthetic */ s f288111d;

    public h(s sVar) {
        this.f288111d = sVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        lb2.s sVarV1 = this.f288111d.v1();
        kotlin.jvm.internal.o.d((Integer) obj);
        float fIntValue = 1 - (r8.intValue() / 100.0f);
        int i16 = sVarV1.f297382n;
        float f16 = fIntValue * i16;
        i0 i0Var = sVarV1.f297379h;
        float translationY = i0Var.f379760d.getTranslationY();
        m2.j("LiveMicIntercomWindow", "onVolumeChange voiceOriginHeight: " + i16 + " volume: dvolume targetY: " + f16 + " currentY: " + translationY + " isVolumeChangeFinish: " + sVarV1.f297384p + " isPanelOpen: " + sVarV1.f297385q, null);
        if (sVarV1.f297384p) {
            if ((translationY == f16) || !sVarV1.f297385q) {
                return;
            }
            sVarV1.f297384p = false;
            i0Var.f379760d.animate().translationY(f16).setDuration(500L).setInterpolator(new AccelerateInterpolator()).setListener(new lb2.o(sVarV1)).start();
        }
    }
}
