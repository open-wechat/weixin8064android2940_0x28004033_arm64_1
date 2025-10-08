package p62;

import android.os.Message;

/* loaded from: classes8.dex */
public final class h2 implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2 f324801a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f324802b;

    public h2(k2 k2Var, String str) {
        this.f324801a = k2Var;
        this.f324802b = str;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        k2 k2Var = this.f324801a;
        String str = k2Var.f324878e;
        StringBuilder sb6 = new StringBuilder("stop fail before play new ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : null);
        com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        Message messageObtainMessage = k2Var.f324883m.obtainMessage(k2Var.f324879f);
        messageObtainMessage.arg1 = eVar != null ? eVar.f388634c : 0;
        messageObtainMessage.sendToTarget();
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        k2 k2Var = this.f324801a;
        t21.h hVar = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Stopped;
        }
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar2 != null) {
            hVar2.d(this.f324802b, new g2(k2Var));
        }
    }
}
