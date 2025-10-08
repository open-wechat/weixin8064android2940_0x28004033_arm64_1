package p62;

import android.os.Message;

/* loaded from: classes8.dex */
public final class f2 implements v21.a {

    /* renamed from: a */
    public final /* synthetic */ k2 f324746a;

    public f2(k2 k2Var) {
        this.f324746a = k2Var;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        k2 k2Var = this.f324746a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("play new fail ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : null);
        com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        Message messageObtainMessage = k2Var.f324883m.obtainMessage(k2Var.f324879f);
        messageObtainMessage.arg1 = eVar != null ? eVar.f388634c : 0;
        messageObtainMessage.sendToTarget();
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        t21.c cVar;
        t21.c cVar2;
        k2 k2Var = this.f324746a;
        String str = k2Var.f324878e;
        t21.h hVar = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Playing;
        }
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar2 != null) {
            hVar2.f();
        }
        t21.h hVar3 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar3 != null) {
            hVar3.g();
        }
        t21.h hVar4 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar4 != null) {
            hVar4.f360324h = k2Var.f324884n;
        }
        zd2.v0 v0Var = (zd2.v0) k2Var.f324877d.a(zd2.v0.class);
        t21.h hVar5 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        String str2 = null;
        String str3 = (hVar5 == null || (cVar2 = hVar5.f360317a) == null) ? null : cVar2.f360309g;
        t21.h hVar6 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar6 != null && (cVar = hVar6.f360317a) != null) {
            str2 = cVar.f360311i;
        }
        v0Var.f444230u4 = new xd2.m0(str3, str2);
        c2 c2Var = k2Var.f324882i;
        if (c2Var != null) {
            ah0.v.V(new u2((b3) c2Var, ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f));
        }
        k2Var.f324885o.d();
    }
}
