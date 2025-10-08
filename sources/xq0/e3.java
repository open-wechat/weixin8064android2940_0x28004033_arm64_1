package xq0;

import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class e3 implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g3 f426326a;

    public e3(g3 g3Var) {
        this.f426326a = g3Var;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordButtonPlugin", "onLongPressFinish", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        g3 g3Var = this.f426326a;
        g3Var.f426379p = jElapsedRealtime;
        ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) g3Var.f426371e;
        if (shootComposingPluginLayout.m0()) {
            return;
        }
        RecordButton recordButton = g3Var.f426373g;
        recordButton.setTouchEnable(false);
        shootComposingPluginLayout.J0(false);
        recordButton.announceForAccessibility(is4.a.r(recordButton.getContext(), R.string.f45940h2));
    }
}
