package ou;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes8.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f322430d;

    public q(c0 c0Var) {
        this.f322430d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zR0 = x8.R0(a3.f181960a, z9.f182655g);
        c0 c0Var = this.f322430d;
        c0Var.C = zR0;
        boolean z16 = c0Var.C;
    }
}
