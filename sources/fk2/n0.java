package fk2;

import org.json.JSONException;

/* loaded from: classes14.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f230493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o0 o0Var) {
        super(0);
        this.f230493d = o0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        o0 o0Var = this.f230493d;
        if (o0Var.f230519i != null) {
            com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            r53.e3 e3Var = o0Var.f230519i;
            com.tencent.mm.storage.t3 t3Var = q3VarGa.f183701f;
            t3Var.getClass();
            z55.b bVar = new z55.b(e3Var, t3Var);
            synchronized (t3Var) {
                t3Var.f442006d.remove(bVar);
            }
            o0Var.f230519i = null;
        }
        o0Var.f230522o.x();
        return oh5.f0.f319900a;
    }
}
