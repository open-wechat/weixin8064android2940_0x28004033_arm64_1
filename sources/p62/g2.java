package p62;

import android.os.Message;

/* loaded from: classes8.dex */
public final class g2 implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f324763a;

    public g2(k2 k2Var) {
        this.f324763a = k2Var;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        k2 k2Var = this.f324763a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("set AVTransportURI fail ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : null);
        com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        Message messageObtainMessage = k2Var.f324883m.obtainMessage(k2Var.f324879f);
        messageObtainMessage.arg1 = eVar != null ? eVar.f388634c : 0;
        messageObtainMessage.sendToTarget();
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        k2 k2Var = this.f324763a;
        t21.h hVar = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Transitioning;
        }
        c2 c2Var = k2Var.f324882i;
        if (c2Var != null) {
            ah0.v.V(new v2((b3) c2Var, ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f));
        }
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar2 != null) {
            hVar2.c(new f2(k2Var));
        }
    }
}
