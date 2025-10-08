package hz4;

import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.plugin.report.service.f0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.eb;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import ix4.c0;
import ix4.k0;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public abstract class e implements z, hy4.j {

    /* renamed from: a, reason: collision with root package name */
    public final hy4.q f265890a;

    /* renamed from: b, reason: collision with root package name */
    public final nx4.c f265891b;

    /* renamed from: c, reason: collision with root package name */
    public final String f265892c;

    /* renamed from: d, reason: collision with root package name */
    public int f265893d;

    /* renamed from: e, reason: collision with root package name */
    public y f265894e = null;

    /* renamed from: f, reason: collision with root package name */
    public int f265895f = 3;

    /* renamed from: g, reason: collision with root package name */
    public Runnable f265896g;

    public e(nx4.c cVar, hy4.q qVar) {
        this.f265891b = cVar;
        this.f265892c = cVar.v();
        this.f265890a = qVar;
    }

    @Override // hz4.z
    public void a(hy4.m mVar, boolean z16, Bundle bundle) {
        nx4.c cVar = this.f265891b;
        ((c0) ((k0) cVar.f315255c.a(k0.class))).i0("onLoadStart", mVar);
        boolean zF = cVar.F();
        m2.j("MicroMsg.ChattingLoader.AbstractDataPresenter", "[onLoad] action:" + mVar + " isBlock:" + z16 + " username:" + cVar.v() + "readOnly:" + zF, null);
        hy4.m mVar2 = hy4.m.ACTION_ENTER;
        if (!zF || mVar == mVar2 || mVar == hy4.m.ACTION_TOP) {
            if (x8.K0(cVar.v())) {
                m2.s("MicroMsg.ChattingLoader.AbstractDataPresenter", "[onLoad] username is null!", null);
                return;
            }
            f0.a(13);
            com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class));
            m2.j("MicroMsg.ChattingDataAdapterV3", "[lockNotify] isLockNotify:%s notifyCountWhileLock:%s", Boolean.valueOf(kVar.f186789x0), Integer.valueOf(kVar.f186791y0));
            boolean z17 = true;
            if (!kVar.f186789x0) {
                kVar.f186789x0 = true;
                kVar.f186791y0 = 0;
            }
            if (mVar == mVar2 && z16 && cVar.f315264l != null) {
                oh5.g gVar = com.tencent.mm.ui.chatting.adapter.m.f186799a;
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            } else {
                z17 = false;
            }
            a aVar = new a(this, bundle, mVar);
            hy4.u uVar = (hy4.u) this.f265890a;
            uVar.getClass();
            m2.j("MicroMsg.ChattingLoader.ListDataLoader", "[load] mode:%s isBlock:%s thread:%s optBlock:%s", mVar, Boolean.valueOf(z16), Long.valueOf(Thread.currentThread().getId()), Boolean.valueOf(z17));
            if (mVar == mVar2 && z16 && z17) {
                hy4.i iVar = (hy4.i) uVar.f265768e;
                iVar.a();
                nx4.c cVar2 = iVar.f265727c;
                cVar2.p().postDelayed(iVar.f265731g, 1000L);
                cVar2.o().d().setVisibility(8);
                z16 = false;
            }
            hy4.s sVar = new hy4.s(uVar, mVar, z16, aVar, uVar.f265765b);
            if (z16) {
                sVar.run();
            } else {
                uVar.f265764a.post(sVar);
            }
        }
    }

    @Override // hz4.z
    public void b(hy4.m mVar, boolean z16) {
        a(mVar, z16, null);
    }

    @Override // hy4.j
    public void c(MMChattingListView mMChattingListView, hy4.p pVar) {
        z zVar;
        nx4.c cVar = this.f265891b;
        ((c0) ((k0) cVar.f315255c.a(k0.class))).i0("onViewUpdate", pVar.f265745b);
        if (pVar.f265745b == hy4.m.ACTION_TOP) {
            mMChattingListView.post(new b(this));
        }
        f0.b(13);
        mMChattingListView.getBaseAdapter().h(pVar);
        if (Looper.getMainLooper().isCurrentThread()) {
            mMChattingListView.f190305v1 = true;
        }
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class));
        m2.j("MicroMsg.ChattingDataAdapterV3", "[unLockNotify] isLockNotify:%s notifyCountWhileLock:%s", Boolean.valueOf(kVar.f186789x0), Integer.valueOf(kVar.f186791y0));
        if (kVar.f186789x0) {
            kVar.f186789x0 = false;
            if (kVar.f186791y0 > 0 && (zVar = kVar.X) != null) {
                zVar.b(hy4.m.ACTION_UPDATE, false);
            }
            kVar.f186791y0 = 0;
        }
    }

    public abstract fz4.n d(hy4.m mVar, Bundle bundle, hy4.p pVar);

    public void e(MMChattingListView mMChattingListView, int i16, long j16, boolean z16, int i17, boolean z17) {
        f(mMChattingListView, i16, j16, z16, i17, z17, null);
    }

    public void f(MMChattingListView mMChattingListView, int i16, long j16, boolean z16, int i17, boolean z17, wn4.d dVar) {
        m2.j("MicroMsg.ChattingLoader.AbstractDataPresenter", "[matteHighLightItem] position:%s", Integer.valueOf(i16));
        x3.l(this.f265896g);
        d dVar2 = new d(this, i16, z16, i17, z17, mMChattingListView, dVar);
        this.f265896g = dVar2;
        x3.i(dVar2, 300L);
    }

    public void g(int i16, boolean z16, int i17, boolean z17) {
        this.f265895f = 3;
        nx4.c cVar = this.f265891b;
        if (cVar.f315268p) {
            cVar.Q(i16, is4.a.b(cVar.g(), 120), z17, z16);
        } else {
            cVar.P(i16, z17, z16, i17);
        }
        cVar.o().postDelayed(new c(this, i16, i17, z17, z16), 200L);
    }

    @Override // hz4.z
    public void onCancel() {
        hy4.u uVar = (hy4.u) this.f265890a;
        synchronized (uVar) {
            m2.j("MicroMsg.ChattingLoader.ListDataLoader", "[cancel]", null);
            uVar.f265765b.set(true);
            uVar.f265765b = new AtomicBoolean(false);
            uVar.f265764a.removeCallbacksAndMessages(null);
            uVar.f265766c.removeCallbacksAndMessages(null);
            hy4.i iVar = (hy4.i) uVar.f265768e;
            iVar.a();
            nx4.k kVar = iVar.f265727c.f315273u;
            if (!kotlin.jvm.internal.o.b(kVar.f315287a, kVar.f315288b)) {
                kVar.f315287a = kVar.f315288b;
            }
        }
        y yVar = this.f265894e;
        if (yVar != null) {
            m2.j("MicroMsg.MMChattingListView", "initResetLoadStateListener onCancel", null);
            int i16 = MMChattingListView.f190296x1;
            MMChattingListView mMChattingListView = ((com.tencent.mm.ui.chatting.view.m) yVar).f190384a;
            mMChattingListView.f185938q = false;
            mMChattingListView.f185939r = true;
            eb ebVar = mMChattingListView.f190297l1;
            if (ebVar != null) {
                ebVar.b();
                mMChattingListView.f190297l1 = null;
            }
        }
    }

    public String toString() {
        return getClass().getName();
    }
}
