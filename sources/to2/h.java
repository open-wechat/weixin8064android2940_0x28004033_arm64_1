package to2;

import com.tencent.mm.plugin.finder.extension.reddot.k9;
import dz0.w6;
import java.util.LinkedList;
import pp2.f5;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class h extends d05.o0 {

    /* renamed from: e */
    public int f366236e;

    /* renamed from: f */
    public int f366237f;

    /* renamed from: g */
    public lk2 f366238g;

    /* renamed from: h */
    public lk2 f366239h;

    public h() {
        k9 k9Var = k9.f99846a;
        k9.f99852d.observeForever(g.f366217d);
    }

    public final void A3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlternateRedDotVM", "[doSync] needScene=" + this.f366237f, null);
        try {
            b32.m1 m1Var = new b32.m1(null, null, null, null, null, 31, null);
            lk2 lk2Var = this.f366239h;
            if (lk2Var != null) {
                m1Var.f11580e.add(lk2Var);
            }
            lk2 lk2Var2 = this.f366238g;
            if (lk2Var2 != null) {
                String str = lk2Var2.f404138h;
                if (str == null) {
                    str = "";
                }
                m1Var.f11576a = str;
                m1Var.f11577b.add(lk2Var2);
                this.f366236e = this.f366237f;
            }
            ((w6) bv4.n0.c(w6.class)).N.f(289389053, this.f366237f, null, m1Var);
        } finally {
            this.f366237f = 0;
            this.f366239h = null;
            this.f366238g = null;
        }
    }

    public final void B3() {
        if (this.f366236e > 0) {
            kr2 kr2VarG0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().G0("FinderEntrance");
            StringBuilder sb6 = new StringBuilder("[exposeFindMoreUI] hasEntranceRedDot=");
            sb6.append(kr2VarG0 != null);
            sb6.append(" scene=");
            sb6.append(this.f366236e);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AlternateRedDotVM", sb6.toString(), null);
            if (kr2VarG0 == null) {
                if (this.f366236e == 22) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(2017L, 0L, 1L);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(2017L, 1L, 1L);
                }
            }
            this.f366236e = 0;
        }
        if (this.f366237f != 0) {
            A3();
        }
    }

    public final void C3(lk2 lk2Var) {
        oh5.f0 f0Var;
        LinkedList linkedList;
        StringBuilder sb6 = new StringBuilder("[markEntranceCtrlInfo] ctrlInfo=");
        sb6.append(lk2Var != null ? lk2Var.f404138h : null);
        sb6.append(" show_infos=");
        sb6.append((lk2Var == null || (linkedList = lk2Var.f404137g) == null) ? null : Integer.valueOf(linkedList.size()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AlternateRedDotVM", sb6.toString(), null);
        if (lk2Var != null) {
            lk2 lk2Var2 = new lk2();
            lk2Var2.parseFrom(lk2Var.toByteArray());
            this.f366238g = lk2Var2;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            this.f366238g = null;
        }
    }
}
