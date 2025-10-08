package gv0;

import com.tencent.mm.autogen.events.SnsSyncEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.f2;
import dv0.w;
import java.lang.reflect.InvocationTargetException;
import java.util.Queue;
import ql3.f;
import rg0.j1;
import tq4.nh;
import wq4.d66;
import wq4.ml4;
import wq4.qk4;
import yy0.o1;
import yy0.q1;

/* loaded from: classes11.dex */
public class d implements w {

    /* renamed from: d, reason: collision with root package name */
    public final f2 f256375d;

    /* renamed from: e, reason: collision with root package name */
    public final int f256376e;

    /* renamed from: f, reason: collision with root package name */
    public final qk4 f256377f;

    /* renamed from: g, reason: collision with root package name */
    public final ml4 f256378g;

    public d(f2 f2Var, nh nhVar, int i16, ml4 ml4Var) {
        this.f256375d = f2Var;
        this.f256377f = nhVar == null ? null : nhVar.f366640a;
        this.f256378g = ml4Var;
        this.f256376e = i16;
    }

    public String toString() {
        return "NotifyData[" + hashCode() + "]";
    }

    @Override // dv0.w
    public boolean v(Queue queue) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        qk4 qk4Var = this.f256377f;
        if (qk4Var == null) {
            f.INSTANCE.idkeyStat(99L, 40L, 1L, false);
            m2.e("MicroMsg.SyncService", "%s run resp == null", this);
            return false;
        }
        if (10018 == o1.f440467q) {
            m2.e("MicroMsg.SyncService", "%s Give up for test", this);
            return false;
        }
        d66 d66Var = new d66();
        d66Var.f397199n = 1;
        d66Var.f397193e = true;
        d66Var.f397192d = qk4Var;
        d66Var.f397200o = this.f256376e;
        ml4 ml4Var = this.f256378g;
        d66Var.f397201p = ml4Var.f405007e;
        d66Var.f397202q = ml4Var;
        f2 f2Var = this.f256375d;
        f2Var.f216310h.b(d66Var, this);
        Runnable runnable = new Runnable() { // from class: gv0.d$$a
            @Override // java.lang.Runnable
            public final void run() {
                d dVar = this.f256379d;
                qk4 qk4Var2 = dVar.f256377f;
                m2.j("MicroMsg.SyncService", "%s onFinishCmd ContinueFlag[%s]", dVar, Integer.valueOf(qk4Var2.f408360f));
                j1.u().d().w(8196, Long.valueOf(qk4Var2.f408360f));
                if ((qk4Var2.f408360f & 256) != 0) {
                    SnsSyncEvent snsSyncEvent = new SnsSyncEvent();
                    snsSyncEvent.f52182g.f214506a = 2;
                    snsSyncEvent.e();
                    f.INSTANCE.idkeyStat(99L, 22L, 1L, false);
                }
            }
        };
        q1 q1Var = f2Var.f216303a;
        q1Var.getClass();
        q1Var.a(runnable, 100L, true);
        f.INSTANCE.idkeyStat(99L, 21L, 1L, false);
        return true;
    }
}
