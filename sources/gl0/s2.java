package gl0;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.List;

/* loaded from: classes11.dex */
public final class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t2 f254208d;

    /* renamed from: e */
    public final /* synthetic */ boolean f254209e;

    /* renamed from: f */
    public final /* synthetic */ List f254210f;

    public s2(t2 t2Var, boolean z16, List list) {
        this.f254208d = t2Var;
        this.f254209e = z16;
        this.f254210f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t2 t2Var = this.f254208d;
        if (t2Var.a()) {
            a3.c(a3.f254075d.a());
            t2Var.c();
            x0.f254243a.b("recycle-" + t2Var.f254224a, "abort", "4");
            return;
        }
        boolean z16 = this.f254209e;
        boolean z17 = !z16;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "ipc postCheckAlive: " + z17, null);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182650b, new IPCBoolean(z17), d1.class, new r2(t2Var, this.f254210f, z16));
    }
}
