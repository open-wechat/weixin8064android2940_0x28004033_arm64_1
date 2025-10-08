package as2;

import android.os.Vibrator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyShowUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y5;
import com.tencent.mm.sdk.platformtools.z5;

/* loaded from: classes7.dex */
public final class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyShowUI f8937d;

    public g0(ForceNotifyShowUI forceNotifyShowUI) {
        this.f8937d = forceNotifyShowUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ForceNotifyShowUI.f129146t;
        ForceNotifyShowUI forceNotifyShowUI = this.f8937d;
        forceNotifyShowUI.getWindow().getDecorView().setKeepScreenOn(true);
        forceNotifyShowUI.getWindow().addFlags(128);
        boolean z16 = forceNotifyShowUI.f129154q;
        String str = forceNotifyShowUI.f129131e;
        if (z16) {
            bv4.m mVarC = bv4.n0.c(xr2.l0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (!xr2.l0.ya((xr2.l0) mVarC, null, 1, null)) {
                m2.j(str, "PlaySound.playRoot", null);
                forceNotifyShowUI.f129149i = z5.d(forceNotifyShowUI.getContext(), R.string.ff0, y5.NOTSET, 2, true, null);
            }
        }
        if (forceNotifyShowUI.f129155r) {
            bv4.m mVarC2 = bv4.n0.c(xr2.l0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            if (xr2.l0.Ba((xr2.l0) mVarC2, null, 1, null)) {
                m2.j(str, "vibrator.vibrate", null);
                ((Vibrator) ((oh5.n) forceNotifyShowUI.f129148h).getValue()).vibrate(new long[]{1000, 1000, 1000, 1000}, 0);
            }
        }
        forceNotifyShowUI.f129156s = true;
    }
}
