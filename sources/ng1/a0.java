package ng1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import rd5.t0;
import wq4.hc;

/* loaded from: classes7.dex */
public class a0 extends pg1.j {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d0 f311049h;

    public a0(d0 d0Var) {
        this.f311049h = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        d0 d0Var = this.f311049h;
        int size = 0;
        for (qg1.w wVar : d0Var.f311062d) {
            try {
                size += ((hc) new hc().parseFrom(w6.O(kg1.a.b() + "backupItem/" + kg1.a.c(wVar.f336866d) + wVar.f336866d, 0, -1))).f400722e.size();
            } catch (Exception e16) {
                m2.n("MicroMsg.RecoverPCServer", e16, "", new Object[0]);
            }
        }
        m2.j("MicroMsg.RecoverPCServer", "all msg item Count : " + size, null);
        ((t0) t0.f344539d).p(new c0(d0Var, size));
    }
}
