package j61;

import com.tencent.mm.plugin.appbrand.utils.n4;

/* loaded from: classes6.dex */
public final class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f277596d;

    public v1(n4 n4Var) {
        this.f277596d = n4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4 n4Var = this.f277596d;
        if (n4Var.a()) {
            n4Var.c(false);
        }
    }
}
