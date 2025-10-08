package h93;

import com.tencent.mm.plugin.multitask.ui.MultiTaskFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f260170d;

    public i(l lVar) {
        this.f260170d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f260170d;
        e eVar = lVar.f260178d;
        if (eVar != null) {
            if (eVar != null) {
                MultiTaskFloatBallView multiTaskFloatBallView = eVar.f260161a;
                if (multiTaskFloatBallView != null && multiTaskFloatBallView.getVisibility() == 0) {
                    MultiTaskFloatBallView multiTaskFloatBallView2 = eVar.f260161a;
                    if (multiTaskFloatBallView2 != null && multiTaskFloatBallView2.getVisibility() == 0) {
                        MultiTaskFloatBallView multiTaskFloatBallView3 = eVar.f260161a;
                        Boolean boolValueOf = multiTaskFloatBallView3 != null ? Boolean.valueOf(multiTaskFloatBallView3.f141711u) : null;
                        m2.j("MicroMsg.FloatBallContainer", "detachFromWindow, hide floatBallView, needTranslateAnimation: %b", boolValueOf);
                        if (o.b(boolValueOf, Boolean.TRUE)) {
                            MultiTaskFloatBallView multiTaskFloatBallView4 = eVar.f260161a;
                            if (multiTaskFloatBallView4 != null) {
                                multiTaskFloatBallView4.m(new c(eVar));
                            }
                        } else {
                            MultiTaskFloatBallView multiTaskFloatBallView5 = eVar.f260161a;
                            if (multiTaskFloatBallView5 != null) {
                                multiTaskFloatBallView5.l(false, false, null);
                            }
                            eVar.a();
                        }
                    }
                } else {
                    eVar.a();
                }
            }
            lVar.f260178d = null;
        }
    }
}
