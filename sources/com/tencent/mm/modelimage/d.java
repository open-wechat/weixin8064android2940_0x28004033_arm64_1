package com.tencent.mm.modelimage;

import android.net.TrafficStats;
import android.os.Looper;
import android.os.Process;
import android.text.format.DateFormat;
import com.tencent.mm.autogen.events.AutoGetBigImgOccChangedEvent;
import com.tencent.mm.autogen.events.PauseAutoGetBigImgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Stack;

/* loaded from: classes7.dex */
public class d implements d30.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final c f66855d;

    /* renamed from: e, reason: collision with root package name */
    public final Stack f66856e;

    /* renamed from: m, reason: collision with root package name */
    public final int f66861m;

    /* renamed from: n, reason: collision with root package name */
    public int f66862n;

    /* renamed from: p, reason: collision with root package name */
    public final IListener f66864p;

    /* renamed from: q, reason: collision with root package name */
    public final IListener f66865q;

    /* renamed from: f, reason: collision with root package name */
    public int f66857f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f66858g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f66859h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f66860i = 0;

    /* renamed from: o, reason: collision with root package name */
    public final e4 f66863o = new e4(new b(this), false);

    public d(Looper looper) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<PauseAutoGetBigImgEvent> iListener = new IListener<PauseAutoGetBigImgEvent>(b0Var) { // from class: com.tencent.mm.modelimage.AutoGetBigImgLogic$2
            {
                this.__eventId = -27874186;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = (PauseAutoGetBigImgEvent) iEvent;
                int i16 = pauseAutoGetBigImgEvent.f51955g.f212506a ? 1 : -1;
                d dVar = this.f66807d;
                int i17 = dVar.f66858g + i16;
                dVar.f66858g = i17;
                if (i17 < 0) {
                    dVar.f66858g = 0;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoGetBigImgLogic", "mPauseCnt < 0", null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoGetBigImgLogic", "req pause: " + pauseAutoGetBigImgEvent.f51955g.f212506a + " count:" + dVar.f66858g, null);
                dVar.f66855d.sendEmptyMessage(1);
                return false;
            }
        };
        this.f66864p = iListener;
        IListener<AutoGetBigImgOccChangedEvent> iListener2 = new IListener<AutoGetBigImgOccChangedEvent>(b0Var) { // from class: com.tencent.mm.modelimage.AutoGetBigImgLogic$3
            {
                this.__eventId = 180423451;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                d dVar = this.f66808d;
                ((AutoGetBigImgOccChangedEvent) iEvent).f51337g.getClass();
                dVar.f66862n = 0;
                int i16 = this.f66808d.f66862n;
                if (!mu0.o.da().fa()) {
                    synchronized (this.f66808d.f66856e) {
                        this.f66808d.f66856e.clear();
                    }
                }
                return false;
            }
        };
        this.f66865q = iListener2;
        this.f66855d = new c(this, looper);
        this.f66856e = new Stack();
        this.f66861m = Process.myUid();
        Integer num = (Integer) rg0.j1.u().d().l(327681, null);
        this.f66862n = (num == null || 3 == num.intValue()) ? 1 : num.intValue();
        iListener.alive();
        iListener2.alive();
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, com.tencent.mm.modelbase.n1 n1Var) {
        if (i18 == 0 && i19 == 0) {
            if (!w4.y(a3.f181960a)) {
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                y2 y2Var = y2.USERINFO_AUTOGETBIG_IMG_CURRENT_LONG;
                long jK1 = x8.k1((Long) r2VarD.m(y2Var, null), 0L);
                long jE1 = x8.E1((String) DateFormat.format("M", System.currentTimeMillis()));
                rg0.j1.u().d().x(y2Var, Long.valueOf(jK1 + 1));
                rg0.j1.u().d().x(y2.USERINFO_AUTOGETBIG_IMG_CURRENT_DATE_LONG, Long.valueOf(jE1));
            }
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).fa(j17, str, true, false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoGetBigImgLogic", "img " + j16 + "msgLocalId " + j17 + " download failed", null);
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).fa(j17, str, false, false);
        }
        if (mu0.o.da().fa()) {
            this.f66859h = TrafficStats.getUidRxBytes(this.f66861m);
            this.f66860i = TrafficStats.getUidTxBytes(this.f66861m);
            this.f66863o.c(1000L, 1000L);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoGetBigImgLogic", "don't allow auto download, clear task list", null);
            synchronized (this.f66856e) {
                this.f66856e.clear();
            }
        }
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoGetBigImgLogic", "img " + j16 + " has been canceled", null);
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).fa(j17, str, false, true);
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
