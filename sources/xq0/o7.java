package xq0;

import android.os.SystemClock;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class o7 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f426606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426607b;

    public o7(boolean z16, ShootComposingPluginLayout shootComposingPluginLayout) {
        this.f426606a = z16;
        this.f426607b = shootComposingPluginLayout;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        if (!bool.booleanValue() || this.f426606a) {
            return;
        }
        int i16 = ShootComposingPluginLayout.T1;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426607b;
        shootComposingPluginLayout.getClass();
        try {
            shootComposingPluginLayout.f65457n.f(androidx.lifecycle.m.ON_RESUME);
            shootComposingPluginLayout.M = SystemClock.elapsedRealtime();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ShootComposingPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
        }
    }
}
