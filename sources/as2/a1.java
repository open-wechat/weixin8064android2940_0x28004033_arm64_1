package as2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y5;
import com.tencent.mm.sdk.platformtools.z5;

/* loaded from: classes7.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8913d;

    public a1(l1 l1Var) {
        this.f8913d = l1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bv4.m mVarC = bv4.n0.c(xr2.l0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (xr2.l0.ya((xr2.l0) mVarC, null, 1, null)) {
            return;
        }
        m2.j("ForceNotify.MsgWindow", "PlaySound.playRoot", null);
        l1 l1Var = this.f8913d;
        l1Var.f8968y = z5.d(l1Var.b(), R.string.f48000ff0, y5.NOTSET, 2, true, null);
    }
}
