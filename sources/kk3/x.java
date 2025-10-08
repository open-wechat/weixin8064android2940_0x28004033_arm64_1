package kk3;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.lj0;

/* loaded from: classes13.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lj0 f291014d;

    public x(lj0 lj0Var) {
        this.f291014d = lj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lj0 lj0Var = this.f291014d;
        if (!lj0Var.f404099i) {
            c0.f290904a.j(lj0Var.f404101n);
        }
        if (j1.u().d().o(y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, true)) {
            boolean z16 = lj0Var.f404097g;
            if (z16 || (!z16 && lj0Var.f404100m && lj0Var.f404098h)) {
                String strH = s63.d.h("mp4");
                if (!lj0Var.f404097g) {
                    strH = mt4.c.b("mp4");
                }
                ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).fa(a3.f181960a, lj0Var.f404102o, strH);
                mt4.c.f(strH, a3.f181960a);
            }
        }
    }
}
