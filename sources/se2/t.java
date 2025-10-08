package se2;

import qe2.z2;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class t implements rb2.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f355107a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f355108b;

    public t(z zVar, di5.a aVar) {
        this.f355107a = zVar;
        this.f355108b = aVar;
    }

    @Override // rb2.r0
    public void a(int i16, int i17, String str, mm1 resp) {
        xd2.x xVar;
        tr1 tr1Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        if (i16 == 0 && i17 == 0) {
            z zVar = this.f355107a;
            ((z2) zVar.P0(z2.class)).U3((tr1) resp.getCustom(1));
            ((z2) zVar.P0(z2.class)).L3(resp);
            tr1 tr1Var2 = (tr1) resp.getCustom(1);
            String string = null;
            if ((tr1Var2 != null ? tr1Var2.getString(0) : null) != null) {
                tr1 tr1Var3 = (tr1) resp.getCustom(1);
                String string2 = tr1Var3 != null ? tr1Var3.getString(0) : null;
                xd2.x xVar2 = ((z2) zVar.P0(z2.class)).f336339m;
                if (xVar2 != null && (tr1Var = xVar2.f422778d) != null) {
                    string = tr1Var.getString(0);
                }
                if (kotlin.jvm.internal.o.b(string2, string) && (xVar = ((z2) zVar.P0(z2.class)).f336339m) != null) {
                    xVar.f422778d = (tr1) resp.getCustom(1);
                }
            }
        }
        this.f355108b.invoke();
    }
}
