package p31;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class x implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f324074a;

    public x(y yVar) {
        this.f324074a = yVar;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) {
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.GameRecorderMgr", "hy: start record failed!", null);
            this.f324074a.f324075d.f323980d.a(i16, i17, str, "");
            return;
        }
        a0 a0Var = this.f324074a.f324075d;
        q0 q0Var = a0Var.f323984h;
        q0Var.f324049d = o0.Running;
        s0 s0Var = a0Var.f323981e;
        q0Var.f324050e = s0Var.f324058c;
        q0Var.f324051f = s0Var.f324059d;
        f fVar = (f) q0Var.f324047b;
        synchronized (fVar) {
            fVar.f323996d = null;
        }
        a0 a0Var2 = this.f324074a.f324075d;
        b bVar = a0Var2.f323984h.f324047b;
        l0 l0Var = a0Var2.f323982f;
        f fVar2 = (f) bVar;
        synchronized (fVar2) {
            fVar2.f323996d = l0Var;
        }
        this.f324074a.f324075d.f323980d.a(0, 0, "ok", null);
    }
}
