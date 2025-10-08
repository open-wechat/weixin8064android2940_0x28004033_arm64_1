package ti1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.u6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.b2;
import nt0.g9;
import nt0.x1;
import r53.i3;
import wq4.j80;
import wq4.lq4;

/* loaded from: classes7.dex */
public class n implements op4.g, s53.v {

    /* renamed from: d */
    public final List f364719d = new ArrayList();

    public void a(String str, boolean z16) {
        m2.j("MicroMsg.DeleteContactService", "delete contact %s isClearRecord:%s", str, Boolean.valueOf(z16));
        ((lv0.f) ((u1) ((i3) rg0.j1.s(i3.class))).Fa()).b(new lv0.l(str, z16));
        ((lv0.f) ((u1) ((i3) rg0.j1.s(i3.class))).Fa()).a(4, this, false);
    }

    public final void b(String str, int i16, boolean z16) {
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
        m2.j("MicroMsg.DeleteContactService", "handel delete contact username:%s, getEncryptUsername:%s ret:%d, isClearRecord:%s", str, d3VarN.Q0(), Integer.valueOf(i16), Boolean.valueOf(z16));
        if (i16 != 0) {
            d3VarN.Q2();
            ((u1) ((i3) rg0.j1.s(i3.class))).fa().o0(str, d3VarN);
            return;
        }
        b2.D0(str);
        boolean zUpdateNotify = false;
        if (z16) {
            g9.h(str, null);
        } else {
            i8 i8Var = new i8();
            i8Var.G1(str);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            i8Var.g1(a3.f181960a.getString(R.string.o_7, x1.c(str)));
            i8Var.setType(10000);
            i8Var.C1(6);
            i8Var.p1(0);
            i8Var.h1(g9.o(str));
            m2.j("MicroMsg.DeleteContactService", "addDeleteContactSysMsg() called with: username = [" + str + "] insertMsgId:%s", Long.valueOf(((u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var)));
        }
        u6 u6VarDa = yv0.w.da();
        t6 t6VarG1 = u6VarDa.g1(d3VarN);
        if (t6VarG1 != null) {
            t6VarG1.field_isContactDeleted = 1;
            m2.j("MicroMsg.FMessageMsgInfoStorage", "onContactDelete() called with: talker = [%s %s]  set field_isContactDeleted", d3VarN.h1(), d3VarN.Q0());
            zUpdateNotify = u6VarDa.updateNotify(t6VarG1, false, new String[0]);
        }
        m2.j("MicroMsg.DeleteContactService", "handleDeleteContact: handleFMsgDelResult = " + zUpdateNotify, null);
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 15);
        if (z16) {
            ((u1) ((i3) rg0.j1.s(i3.class))).ga().k(str);
        }
    }

    public void c(op4.e eVar) {
        ((ArrayList) this.f364719d).remove(eVar);
    }

    @Override // s53.v
    public void z3(int i16, lq4 lq4Var, s53.i0 i0Var) {
        try {
            m2.j("MicroMsg.DeleteContactService", "ret %d, title %d, content %s", Integer.valueOf(i16), lq4Var.f404324e, lq4Var.f404323d);
            if (i0Var.b() == 4) {
                boolean z16 = i0Var instanceof lv0.l ? ((lv0.l) i0Var).f300840k : true;
                String strG = yy0.j1.g(((j80) new j80().parseFrom(i0Var.a())).f402159d);
                b(strG, i16, z16);
                Iterator it = ((ArrayList) this.f364719d).iterator();
                while (it.hasNext()) {
                    ((op4.e) it.next()).A0(strG, i16, lq4Var);
                }
                Iterator it5 = ((zq.c) zq.g.f(op4.f.class)).all().iterator();
                while (it5.hasNext()) {
                    ((op4.f) ((zq.q) it5.next()).get()).A0(strG, i16, lq4Var);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.DeleteContactService", e16, "BaseProtoBuf parseFrom error!", new Object[0]);
        }
    }
}
