package dw0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.k8;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f216765d;

    /* renamed from: e */
    public final /* synthetic */ w0 f216766e;

    public y0(z0 z0Var, k kVar, w0 w0Var) {
        this.f216765d = kVar;
        this.f216766e = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        w0 w0Var = this.f216766e;
        ((com.tencent.mm.ui.chatting.w0) this.f216765d).p(k8VarKa.H2(w0Var.f216735c, w0Var.f216737e));
    }
}
