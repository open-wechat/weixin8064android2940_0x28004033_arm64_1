package u75;

/* loaded from: classes12.dex */
public final class n0 implements u2 {

    /* renamed from: a */
    public final /* synthetic */ r0 f371061a;

    public n0(r0 r0Var) {
        this.f371061a = r0Var;
    }

    public void a(int i16, int i17, int i18, int i19) {
        m0 m0Var;
        boolean z16 = false;
        if (i17 == 0 || i18 == 0) {
            n85.c.f309425a.e("MicroMsg.ILinkVoIP.FlutterTextureManager", "updateMemberSize, new size is zero", new Object[0]);
            return;
        }
        r0 r0Var = this.f371061a;
        o0 o0Var = (o0) r0Var.f371147e.get(i16);
        if (o0Var == null) {
            r0Var.f371147e.put(i16, new o0(i16, i17, i18, i19));
            n85.c.f309425a.i("MicroMsg.ILinkVoIP.FlutterTextureManager", "onUpdate() initial called with: memberId = " + i16 + ", width = " + i17 + ", height = " + i18 + ", rotate = " + i19, new Object[0]);
        } else {
            if (i17 == o0Var.f371069b && i18 == o0Var.f371070c && i19 == o0Var.f371071d) {
                return;
            }
            n85.c.f309425a.i("MicroMsg.ILinkVoIP.FlutterTextureManager", "onUpdate() update called with: memberId = " + i16 + ", width = " + i17 + ", height = " + i18 + ", rotate = " + i19, new Object[0]);
            r0Var.f371147e.put(i16, new o0(i16, i17, i18, i19));
        }
        if (!(r0Var.f371146d.indexOfKey(i16) >= 0) || (m0Var = (m0) r0Var.f371146d.get(i16)) == null) {
            return;
        }
        if (m0Var.f371047e.getWidth() != i17 && m0Var.f371047e.getHeight() != i18) {
            z16 = true;
        }
        if (!z16) {
            m0Var = null;
        }
        if (m0Var != null) {
            Object obj = r0Var.f371147e.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            o0 o0Var2 = (o0) obj;
            r0Var.getClass();
            m0Var.a(o0Var2.f371069b, o0Var2.f371070c);
            kotlinx.coroutines.l.d(r0Var.f371145c.f370886h, null, null, new q0(r0Var, o0Var2, null), 3, null);
        }
    }
}
