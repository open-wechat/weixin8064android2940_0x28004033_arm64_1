package i73;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import oh5.f0;

/* loaded from: classes7.dex */
public abstract class c implements k, Comparable {

    /* renamed from: h */
    public static volatile AtomicInteger f268036h = new AtomicInteger();

    /* renamed from: d */
    public final oh5.g f268037d = oh5.h.a(b.f268035d);

    /* renamed from: e */
    public final long f268038e = SystemClock.elapsedRealtime();

    /* renamed from: f */
    public o f268039f;

    /* renamed from: g */
    public h2 f268040g;

    public c() {
        m2.j("MicroMsg.MsgSend", j() + " init ", null);
        this.f268039f = o.f268061d;
    }

    public static /* synthetic */ Integer h(c cVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkMsgSendStop");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return cVar.g(z16);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        c other = (c) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return j().compareTo(other.j());
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return kotlin.jvm.internal.o.b(j(), ((c) obj).j());
        }
        return false;
    }

    public Integer g(boolean z16) {
        if (!z16 || w4.s(a3.f181960a)) {
            return this.f268039f == o.f268068n ? -510001 : null;
        }
        return -520007;
    }

    public abstract m i();

    public final String j() {
        return (String) this.f268037d.getValue();
    }

    public void k() {
        m2.j("MicroMsg.MsgSend", j() + " cancel", null);
        o(o.f268068n);
    }

    public final Object l(Continuation continuation) {
        m2.j("MicroMsg.MsgSend", j() + " finish", null);
        o(o.f268067m);
        Object objB = b(continuation);
        return objB == uh5.a.f373049d ? objB : f0.f319900a;
    }

    public final void m() {
        m2.j("MicroMsg.MsgSend", j() + " prepare", null);
        o(o.f268062e);
    }

    public final void n() {
        m2.j("MicroMsg.MsgSend", j() + " sendCgi", null);
        o(o.f268065h);
    }

    public final void o(o sendStatus) {
        kotlin.jvm.internal.o.g(sendStatus, "sendStatus");
        m2.j("MicroMsg.MsgSend", j() + " setSendState current:" + this.f268039f + " target:" + sendStatus, null);
        this.f268039f = sendStatus;
    }

    public final void p() {
        m2.j("MicroMsg.MsgSend", j() + " updateMsg", null);
        o(o.f268066i);
    }

    public final void q() {
        m2.j("MicroMsg.MsgSend", j() + " uploadAttach", null);
        o(o.f268064g);
    }

    public void r() {
        g73.a aVar;
        g73.a aVar2;
        m mVarI = i();
        m2.j("MicroMsg.MsgSend", "submitTaskEvent " + mVarI, null);
        o oVar = mVarI.f268052a;
        o oVar2 = o.f268067m;
        h hVar = h.f268044a;
        if (oVar == oVar2 && (aVar2 = mVarI.f268057f) != null) {
            hVar.c(aVar2);
        }
        if (mVarI.f268052a == o.f268068n && (aVar = mVarI.f268057f) != null) {
            hVar.c(aVar);
        }
        us4.i.d((LifecycleScope) ((oh5.n) ((ll.o) ((i) n0.c(i.class))).f298665m).getValue(), null, new a(this, mVarI, null), 1, null);
        ll.o oVar3 = (ll.o) ((i) n0.c(i.class));
        oVar3.getClass();
        us4.i.d((LifecycleScope) ((oh5.n) oVar3.f298665m).getValue(), null, new ll.i(mVarI, oVar3, null), 1, null);
    }
}
