package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes11.dex */
public final class v1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y1 f268867d;

    /* renamed from: e */
    public final /* synthetic */ p1 f268868e;

    public v1(y1 y1Var, p1 p1Var) {
        this.f268867d = y1Var;
        this.f268868e = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CopyOnWriteArraySet copyOnWriteArraySet = this.f268867d.f268893a;
        p1 p1Var = this.f268868e;
        if (copyOnWriteArraySet.remove(p1Var)) {
            m2.j("MicroMsg.NetworkProvider", "provide, timeout", null);
            p1Var.a(null);
        }
    }
}
