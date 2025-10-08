package ou;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f322386d;

    public f0(o0 o0Var) {
        this.f322386d = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o0 o0Var = this.f322386d;
        boolean zIa = o0Var.Ia();
        m2.j(o0Var.Ra(), "onEnterBackground biz flutter isDestroyed:" + zIa, null);
        if (zIa) {
            o0Var.ma(2);
        }
    }
}
