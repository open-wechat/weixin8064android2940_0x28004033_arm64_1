package j61;

import com.tencent.mm.plugin.appbrand.utils.n4;

/* loaded from: classes6.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f277589d;

    public u1(n4 n4Var) {
        this.f277589d = n4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var = this.f277589d;
        if (n4Var.b()) {
            n4Var.c(true);
        }
    }
}
