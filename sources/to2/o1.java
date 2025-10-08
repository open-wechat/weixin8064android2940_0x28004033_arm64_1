package to2;

import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import wq4.kr2;
import wq4.lk2;
import wq4.sa5;
import wq4.wa5;

/* loaded from: classes2.dex */
public final class o1 extends d05.o0 {

    /* renamed from: e, reason: collision with root package name */
    public r2 f366317e;

    /* renamed from: f, reason: collision with root package name */
    public wa5 f366318f;

    /* renamed from: g, reason: collision with root package name */
    public sa5 f366319g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f366320h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f366321i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f366322m;

    public o1() {
        this.f366320h = rg0.j1.u().d().r(y2.USERINFO_FINDER_SYNC_RED_DOT_SESSION_REPORT_SWITCH_INT, 0) > 0;
        ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(new h1(this));
    }

    public final r2 A3() {
        if (this.f366317e == null) {
            r2 r2Var = new r2(null, 1, null);
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            r2Var.f366347a.set(1, fx1.b.c());
            this.f366317e = r2Var;
        }
        r2 r2Var2 = this.f366317e;
        kotlin.jvm.internal.o.d(r2Var2);
        return r2Var2;
    }

    public final sa5 B3(sa5 sa5Var) {
        if (sa5Var == null) {
            return null;
        }
        sa5 sa5Var2 = new sa5();
        sa5Var2.set(2, sa5Var.getByteString(2));
        sa5Var2.set(1, Integer.valueOf(sa5Var.getInteger(1)));
        sa5Var2.set(3, Long.valueOf(sa5Var.getLong(3)));
        sa5Var2.set(0, Long.valueOf(sa5Var.getLong(0)));
        return sa5Var2;
    }

    public final r2 C3(int i16) {
        wa5 wa5Var;
        wa5 wa5Var2;
        if (!this.f366320h) {
            return null;
        }
        r2 r2Var = this.f366317e;
        if (r2Var != null && (wa5Var2 = r2Var.f366347a) != null) {
            wa5Var2.set(0, Integer.valueOf(i16));
        }
        StringBuilder sb6 = new StringBuilder("[consumeRedDotSession] ");
        sb6.append((r2Var == null || (wa5Var = r2Var.f366347a) == null) ? null : p1.b(wa5Var));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb6.toString(), null);
        this.f366317e = null;
        return r2Var;
    }

    public final void D3() {
        lk2 lk2Var;
        r2 r2VarA3 = A3();
        if (r2VarA3.f366353g) {
            LinkedList list = r2VarA3.f366347a.getList(6);
            sa5 sa5Var = new sa5();
            ra raVar = r2VarA3.f366355i;
            sa5Var.set(2, (raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? null : lk2Var.f404150w);
            ra raVar2 = r2VarA3.f366355i;
            sa5Var.set(1, Integer.valueOf(raVar2 != null ? raVar2.field_ctrType : 0));
            sa5Var.set(3, Long.valueOf(r2VarA3.f366356j));
            sa5Var.set(0, Long.valueOf((System.currentTimeMillis() - r2VarA3.f366354h) / 1000));
            list.add(sa5Var);
            r2VarA3.f366353g = false;
            StringBuilder sb6 = new StringBuilder("[dismissLeft] tipsId=");
            ra raVar3 = r2VarA3.f366355i;
            sb6.append(raVar3 != null ? raVar3.field_tipsId : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb6.toString(), null);
        }
    }

    public final void E3(int i16) {
        lk2 lk2Var;
        r2 r2VarA3 = A3();
        if (r2VarA3.f366349c) {
            r2VarA3.f366349c = false;
            sa5 sa5Var = new sa5();
            ra raVar = r2VarA3.f366351e;
            sa5Var.set(2, (raVar == null || (lk2Var = raVar.field_ctrInfo) == null) ? null : lk2Var.f404150w);
            ra raVar2 = r2VarA3.f366351e;
            sa5Var.set(1, Integer.valueOf(raVar2 != null ? raVar2.field_ctrType : 0));
            sa5Var.set(0, Long.valueOf((System.currentTimeMillis() - r2VarA3.f366350d) / 1000));
            r2VarA3.f366347a.getList(7).add(sa5Var);
            if (i16 == 2) {
                J3(B3(sa5Var));
            }
            StringBuilder sb6 = new StringBuilder("[dismissRight] scene=");
            sb6.append(i16);
            sb6.append(", tipsId=");
            ra raVar3 = r2VarA3.f366351e;
            sb6.append(raVar3 != null ? raVar3.field_tipsId : null);
            sb6.append('}');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb6.toString(), null);
        }
    }

    public final void F3(r2 r2Var) {
        wa5 wa5Var;
        wa5 wa5Var2;
        if (this.f366320h) {
            StringBuilder sb6 = new StringBuilder("[doSync] pendingClickSceneRedDot=");
            sa5 sa5Var = this.f366319g;
            boolean z16 = false;
            sb6.append(sa5Var != null ? sa5Var.hashCode() : 0);
            sb6.append(' ');
            sb6.append((r2Var == null || (wa5Var2 = r2Var.f366347a) == null) ? null : p1.b(wa5Var2));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb6.toString(), null);
            if (r2Var != null && (wa5Var = r2Var.f366347a) != null && wa5Var.getInteger(0) == 3) {
                z16 = true;
            }
            if (z16) {
                sa5 sa5Var2 = this.f366319g;
                if (sa5Var2 != null) {
                    r2Var.f366347a.getList(7).add(B3(sa5Var2));
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", "[FinderReddotDoSync] insert right_reddot_info=" + p1.a(sa5Var2), null);
                }
                J3(null);
            }
            wa5 wa5Var3 = r2Var != null ? r2Var.f366347a : null;
            this.f366318f = wa5Var3;
            if (wa5Var3 != null) {
                ((rd5.t0) rd5.t0.f344539d).B(n1.f366307d);
            }
        }
    }

    public final void G3(int i16) {
        if (this.f366320h) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", "[fallback] scene=" + i16, null);
            if (i16 != 1) {
                k9 k9Var = k9.f99846a;
                j9 j9Var = (j9) k9.Q.getValue();
                if (j9Var != null && j9Var.f99559c != null && j9Var.f99557a) {
                    K3(j9Var);
                }
                j9 j9Var2 = (j9) k9.f99852d.getValue();
                if (j9Var2 != null && j9Var2.f99559c != null && j9Var2.f99557a) {
                    L3("[fallback] scene=" + i16, j9Var2);
                }
            }
            E3(i16);
            D3();
        }
    }

    public final wa5 I3(int i16) {
        if (!this.f366320h) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("[getRedDotSession] syncLocalScene=");
        sb6.append(i16);
        sb6.append(' ');
        wa5 wa5Var = this.f366318f;
        sb6.append(wa5Var != null ? p1.b(wa5Var) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb6.toString(), null);
        wa5 wa5Var2 = this.f366318f;
        this.f366318f = null;
        return wa5Var2;
    }

    public final void J3(sa5 sa5Var) {
        StringBuilder sb6 = new StringBuilder("[FinderReddotDoSync] save clickScenePendingRedDot=");
        sb6.append(sa5Var != null ? p1.a(sa5Var) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb6.toString(), null);
        this.f366319g = sa5Var;
    }

    public final void K3(j9 j9Var) {
        r2 r2VarA3 = A3();
        if (r2VarA3.f366353g) {
            return;
        }
        r2VarA3.f366353g = true;
        r2VarA3.f366354h = System.currentTimeMillis();
        r2VarA3.f366355i = j9Var.f99559c;
        kr2 kr2Var = j9Var.f99558b;
        r2VarA3.f366356j = kr2Var != null ? kr2Var.f403373e : 0;
        StringBuilder sb6 = new StringBuilder("[showLeft] tipsId=");
        ra raVar = r2VarA3.f366355i;
        sb6.append(raVar != null ? raVar.field_tipsId : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb6.toString(), null);
    }

    public final void L3(String str, j9 j9Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", str + " showRight (" + j9Var.hashCode() + ") " + j9Var + ",pendingRedDotSessionEx=" + this.f366317e, null);
        r2 r2VarA3 = A3();
        ra raVar = r2VarA3.f366351e;
        String str2 = raVar != null ? raVar.field_tipsId : null;
        ra raVar2 = j9Var.f99559c;
        if (!kotlin.jvm.internal.o.b(str2, raVar2 != null ? raVar2.field_tipsId : null)) {
            StringBuilder sb6 = new StringBuilder("[showLeft] change ");
            ra raVar3 = r2VarA3.f366351e;
            sb6.append(raVar3 != null ? raVar3.field_tipsId : null);
            sb6.append(" -> ");
            sb6.append(raVar2 != null ? raVar2.field_tipsId : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb6.toString(), null);
            E3(-1);
        }
        if (r2VarA3.f366349c) {
            return;
        }
        r2VarA3.f366349c = true;
        r2VarA3.f366350d = System.currentTimeMillis();
        r2VarA3.f366351e = raVar2;
        StringBuilder sb7 = new StringBuilder("[showRight] tipsId=");
        ra raVar4 = r2VarA3.f366351e;
        sb7.append(raVar4 != null ? raVar4.field_tipsId : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", sb7.toString(), null);
    }
}
