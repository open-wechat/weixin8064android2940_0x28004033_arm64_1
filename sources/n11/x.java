package n11;

import android.content.Context;
import android.util.Log;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import rg0.j1;

/* loaded from: classes8.dex */
public enum x implements z {
    _INSTANCE;


    /* renamed from: e */
    public volatile ma5.g f308190e;

    /* renamed from: d */
    public volatile boolean f308189d = false;

    /* renamed from: f */
    public final Set f308191f = new ConcurrentSkipListSet();

    x() {
    }

    public static void a(x xVar) {
        xVar.getClass();
        if (!w4.s(a3.f181960a)) {
            m2.e("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "retry but disconnected", null);
            e65.u.b().a(null);
            synchronized (xVar) {
                xVar.f308189d = false;
                ((ConcurrentSkipListSet) xVar.f308191f).clear();
            }
            return;
        }
        if (!j1.b().f345558p) {
            m2.e("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "retry but account not ready", null);
            e65.u.b().a(null);
            synchronized (xVar) {
                xVar.f308189d = false;
                ((ConcurrentSkipListSet) xVar.f308191f).clear();
            }
            return;
        }
        Context context = a3.f181960a;
        int i16 = w4.y(context) ? 1 : w4.o(context) ? 2 : w4.p(context) ? 4 : w4.q(context) ? 8 : -1;
        LinkedList<q11.c> linkedList = new LinkedList();
        q11.d dVar = (q11.d) h9.Ma(q11.d.class);
        dVar.getClass();
        linkedList.addAll(dVar.O0("networkType=?", String.valueOf(0)));
        q11.d dVar2 = (q11.d) h9.Ma(q11.d.class);
        dVar2.getClass();
        for (q11.c cVar : dVar2.O0("networkType<>?", String.valueOf(0))) {
            if ((cVar.field_networkType & i16) > 0) {
                linkedList.add(cVar);
            }
        }
        if (x8.L0(linkedList)) {
            m2.j("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "retry but records empty, interrupt", null);
            e65.u.b().a(null);
            synchronized (xVar) {
                xVar.f308189d = false;
                ((ConcurrentSkipListSet) xVar.f308191f).clear();
            }
            return;
        }
        boolean z16 = y.f308192a;
        for (q11.c cVar2 : linkedList) {
            if (!z16 || cVar2.field_type != 0) {
                xVar.f308190e.K(new u(xVar, cVar2));
            }
        }
        xVar.f308190e.K(new w(xVar));
    }

    @Override // n11.z
    public synchronized void h() {
        if (this.f308190e != null) {
            this.f308190e.B();
        }
        this.f308189d = false;
        ((ConcurrentSkipListSet) this.f308191f).clear();
    }

    @Override // n11.z
    public synchronized void j() {
        m2.j("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "triggerRetry stack:%s", Log.getStackTraceString(new Throwable()));
        if (!j1.b().f345558p) {
            m2.e("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "triggerRetry, account not ready", null);
            if (this.f308190e != null) {
                this.f308190e.B();
            }
            this.f308189d = false;
            ((ConcurrentSkipListSet) this.f308191f).clear();
            return;
        }
        if (this.f308189d) {
            return;
        }
        m2.j("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "triggerRetry, set flag queue running", null);
        this.f308189d = true;
        this.f308190e = ma5.h.a();
        this.f308190e.l(new t(this));
    }

    @Override // n11.z
    public boolean k(String str) {
        return !ym5.l.e(str) && ((ConcurrentSkipListSet) this.f308191f).contains(str);
    }
}
