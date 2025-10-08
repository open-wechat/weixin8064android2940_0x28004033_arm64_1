package o80;

import com.tencent.mm.feature.revoke.RevokeChattingLandingPageUIC;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a */
    public final WeakReference f317291a;

    public c(WeakReference weakUIC) {
        o.g(weakUIC, "weakUIC");
        this.f317291a = weakUIC;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        RevokeChattingLandingPageUIC revokeChattingLandingPageUIC = (RevokeChattingLandingPageUIC) this.f317291a.get();
        if (revokeChattingLandingPageUIC == null) {
            return;
        }
        m2.j("MRevokeChat.LandingPageUIC", "onEnterForeground() called isNeedGoHome:" + revokeChattingLandingPageUIC + ".isNeedGoHomeAfterEnter [" + revokeChattingLandingPageUIC + ']', null);
        if (revokeChattingLandingPageUIC.f63853n) {
            revokeChattingLandingPageUIC.K3();
        }
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        RevokeChattingLandingPageUIC revokeChattingLandingPageUIC = (RevokeChattingLandingPageUIC) this.f317291a.get();
        if (revokeChattingLandingPageUIC == null) {
            return;
        }
        m2.j("MRevokeChat.LandingPageUIC", "onExitForeground() called [" + revokeChattingLandingPageUIC + ']', null);
    }
}
