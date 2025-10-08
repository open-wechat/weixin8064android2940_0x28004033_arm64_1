package b93;

import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.w6;
import wq4.r30;
import wq4.yf4;

/* loaded from: classes9.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13422d;

    public q(v vVar) {
        this.f13422d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        yf4 yf4Var;
        l0 l0Var = (l0) n0.c(l0.class);
        r30 r30Var = this.f13422d.f13398b;
        ((p1) l0Var).getClass();
        if (a3.q()) {
            string = u0.f141695a.b("Home");
        } else {
            string = (r30Var == null || (yf4Var = (yf4) r30Var.getCustom(0)) == null) ? null : yf4Var.getString(3);
            if (string == null) {
                string = "";
            }
        }
        if (w6.k(string)) {
            w6.h(string);
        }
    }
}
