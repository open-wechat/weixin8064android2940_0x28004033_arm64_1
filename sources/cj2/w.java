package cj2;

import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.autogen.events.FinderNextTabPreloadEvent;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import fk2.f3;
import g32.i4;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import rg0.j1;
import wq4.al2;
import wq4.p11;
import wq4.q11;
import wq4.x71;

/* loaded from: classes2.dex */
public final class w extends i1 {
    public com.tencent.mm.protobuf.g A;
    public long B;
    public final int C;
    public final oh5.g D;
    public to2.v E;
    public volatile boolean F;

    /* renamed from: y */
    public com.tencent.mm.modelbase.i f24182y;

    /* renamed from: z */
    public com.tencent.mm.modelbase.f f24183z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FinderStreamTabPreloadCore core) {
        super(35, core);
        kotlin.jvm.internal.o.g(core, "core");
        a20 a20Var = a20.f118939a;
        this.C = ((Number) ((o32.g) ((oh5.n) a20.N).getValue()).p()).intValue();
        this.D = oh5.h.a(u.f24175d);
    }

    public static final void z(w wVar, com.tencent.mm.modelbase.f fVar, d0 d0Var) {
        wVar.f24183z = fVar;
        wVar.B = SystemClock.elapsedRealtime();
        wVar.A = ((q11) fVar.f66523d).getByteString(2);
        wVar.F = true;
        if (d0Var == d0.f24052o) {
            FinderNextTabPreloadEvent finderNextTabPreloadEvent = new FinderNextTabPreloadEvent();
            finderNextTabPreloadEvent.f51659g.f214083a = wVar.f24094a;
            finderNextTabPreloadEvent.e();
            a20 a20Var = a20.f118939a;
            ((Boolean) ((o32.g) ((oh5.n) a20.f119086jc).getValue()).p()).booleanValue();
        }
    }

    public final com.tencent.mm.modelbase.f A() {
        if (this.B <= 0 || SystemClock.elapsedRealtime() - this.B >= this.C * 1000) {
            return null;
        }
        return this.f24183z;
    }

    @Override // cj2.i1
    public void b() {
        m2.j(this.f24096c, "cancel resp=" + this.f24183z, null);
        ReentrantLock reentrantLock = this.f24110q;
        reentrantLock.lock();
        try {
            com.tencent.mm.modelbase.i iVar = this.f24182y;
            if (iVar != null) {
                iVar.e();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cj2.i1
    public boolean e(boolean z16, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j(this.f24096c, "clear source=" + source + ",resp=" + this.f24183z, null);
        ReentrantLock reentrantLock = this.f24110q;
        reentrantLock.lock();
        try {
            boolean z17 = this.f24183z != null;
            this.f24183z = null;
            this.B = 0L;
            this.A = null;
            return z17;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cj2.i1
    public void q(d0 source, Intent intent, di5.l call) throws Throwable {
        boolean z16;
        ReentrantLock reentrantLock;
        String strJe;
        String stringExtra;
        String stringExtra2;
        q11 q11Var;
        LinkedList list;
        int i16 = this.f24094a;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(call, "call");
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        oh5.g gVar = this.D;
        String str = this.f24096c;
        if (zIsTeenMode) {
            z16 = false;
        } else {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) a20.L).getValue()).p()).booleanValue() && (j1.u().d().r(y2.USERINFO_FINDER_LBS_SAMECITY_SWITCH_CONFIG_INT_SYNC, 0) == 1)) {
                oh5.l lVarC3 = ((to2.c0) ((oh5.n) gVar).getValue()).C3();
                to2.v vVarB3 = ((to2.c0) ((oh5.n) gVar).getValue()).B3();
                if (((Number) lVarC3.f319907d).floatValue() == 0.0f) {
                    if (((Number) lVarC3.f319908e).floatValue() == 0.0f) {
                        if (vVarB3.f366386b == 0.0f) {
                            if (vVarB3.f366385a == 0.0f) {
                                m2.j(str, "enableLbsSameCity poi is 0!", null);
                            }
                        }
                    }
                }
                z16 = true;
            } else {
                m2.j(str, "enableLbsSameCity config forbidden", null);
            }
            z16 = false;
        }
        if (!z16) {
            m2.s(str, "isEnable=false for config, source=" + source, null);
            call.invoke(e0.f24064e);
            return;
        }
        if (!this.f24095b.I3(source)) {
            m2.s(str, "isEnable=false source=" + source, null);
            call.invoke(e0.f24064e);
            return;
        }
        if (!o(source, "")) {
            m2.s(str, "isValid=false source=" + source, null);
            call.invoke(e0.f24065f);
            return;
        }
        int i17 = i(source);
        if (i17 != 17) {
            m2.s(str, "pullType=" + i17 + " isEnable=false source=" + source, null);
            call.invoke(e0.f24064e);
            return;
        }
        if (A() != null) {
            m2.s(str, "last respTime=" + this.B + " resp=" + this.f24183z + " isEnable=false source=" + source, null);
            call.invoke(e0.f24064e);
            return;
        }
        ReentrantLock reentrantLock2 = this.f24110q;
        reentrantLock2.lock();
        try {
            c0 c0Var = this.f24114u;
            if (c0Var.f24042a) {
                m2.s(str, "isLoading=true source=" + source, null);
                call.invoke(e0.f24063d);
                reentrantLock2.unlock();
                return;
            }
            c0Var.f24042a = true;
            c0Var.f24043b = source;
            com.tencent.mm.modelbase.f fVar = this.f24183z;
            boolean z17 = fVar != null;
            com.tencent.mm.protobuf.g gVar2 = this.A;
            LinkedList linkedList = (fVar == null || (q11Var = (q11) fVar.f66523d) == null || (list = q11Var.getList(1)) == null) ? new LinkedList() : new LinkedList(list);
            if (e(true, "nextPreload") && source != d0.f24051n) {
                g.a(g.f24080a, 0, 0, 3, 2, false, 0, false, 115, null);
            }
            al2 al2Var = new al2();
            reentrantLock = reentrantLock2;
            try {
                al2Var.set(5, Integer.valueOf(((f3) bv4.n0.c(f3.class)).Jg(i16)));
                if (source == d0.f24051n) {
                    al2Var.set(2, jz.f126821y1.a(i16));
                    if (intent == null || (strJe = intent.getStringExtra("key_context_id")) == null) {
                        strJe = ((f3) bv4.n0.c(f3.class)).je();
                    }
                    al2Var.set(1, strJe);
                    String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                    if (strYa == null) {
                        strYa = "";
                    }
                    al2Var.set(0, strYa);
                    if (intent == null || (stringExtra = intent.getStringExtra("key_extra_info")) == null) {
                        stringExtra = "";
                    }
                    al2Var.set(11, stringExtra);
                    al2Var.set(12, (intent == null || (stringExtra2 = intent.getStringExtra("key_enter_source_info")) == null) ? "" : stringExtra2);
                }
                StringBuilder sb6 = new StringBuilder("preload: tabType=");
                sb6.append(i16);
                sb6.append(", hasCache=");
                sb6.append(z17);
                sb6.append(", consumeFlag=");
                sb6.append(z17 ? 0 : 1);
                sb6.append(", unread list size=");
                sb6.append(linkedList.size());
                sb6.append(", pullType=");
                sb6.append(i17);
                sb6.append(", source=");
                sb6.append(source);
                sb6.append(", cache=");
                sb6.append(this.f24112s);
                m2.j(str, sb6.toString(), null);
                ql3.f.INSTANCE.idkeyStat(1421L, k(i16) + 11, 1L, false);
                p11 p11Var = new p11();
                p11Var.set(1, i4.f235504a.b(16579, al2Var));
                p11Var.set(2, gVar2);
                p11Var.set(3, xm2.i4.f424949a.d());
                p11Var.set(4, Integer.valueOf(i17));
                oh5.l lVarC32 = ((to2.c0) ((oh5.n) gVar).getValue()).C3();
                long jD3 = ((to2.c0) ((oh5.n) gVar).getValue()).D3();
                to2.v vVarB32 = ((to2.c0) ((oh5.n) gVar).getValue()).B3();
                x71 x71Var = new x71();
                x71Var.set(0, Float.valueOf(vVarB32.f366385a));
                x71Var.set(1, Float.valueOf(vVarB32.f366386b));
                long j16 = 1000;
                x71Var.set(2, Integer.valueOf((int) (vVarB32.f366387c / j16)));
                p11Var.set(5, x71Var);
                x71 x71Var2 = new x71();
                x71Var2.set(0, Float.valueOf(((Number) lVarC32.f319907d).floatValue()));
                x71Var2.set(1, Float.valueOf(((Number) lVarC32.f319908e).floatValue()));
                x71Var2.set(2, Integer.valueOf((int) (jD3 / j16)));
                this.E = new to2.v(x71Var2.getFloat(0), x71Var2.getFloat(1), 0L, 4, null);
                p11Var.set(6, x71Var2);
                com.tencent.mm.modelbase.i iVarD = p11Var.d();
                this.f24182y = iVarD;
                ma5.g gVarJ = iVarD.j();
                if (gVarJ != null) {
                    gVarJ.K(new v(this, source, call));
                }
                reentrantLock.unlock();
            } catch (Throwable th6) {
                th = th6;
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            reentrantLock = reentrantLock2;
        }
    }
}
