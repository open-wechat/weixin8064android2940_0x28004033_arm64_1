package as2;

import android.os.Vibrator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8945d;

    public i1(l1 l1Var) {
        this.f8945d = l1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bv4.m mVarC = bv4.n0.c(xr2.l0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (xr2.l0.Ba((xr2.l0) mVarC, null, 1, null)) {
            m2.j("ForceNotify.MsgWindow", "vibrator.vibrate", null);
            if (com.tencent.mm.app.x.INSTANCE.f51246n) {
                ((Vibrator) ((oh5.n) this.f8945d.f8967x).getValue()).vibrate(new long[]{1000, 1000, 1000, 1000, 1000, 1000}, -1);
            } else {
                ((Vibrator) ((oh5.n) this.f8945d.f8967x).getValue()).vibrate(new long[]{1000, 1000, 1000, 1000, 1000, 1000}, -1);
            }
        }
    }
}
