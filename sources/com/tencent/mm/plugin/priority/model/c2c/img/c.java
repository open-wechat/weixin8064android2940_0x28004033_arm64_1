package com.tencent.mm.plugin.priority.model.c2c.img;

import android.net.TrafficStats;
import android.os.Process;
import android.text.format.DateFormat;
import bf3.l;
import bv4.n0;
import c30.i;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.PauseAutoGetBigImgEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.modelimage.m;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import d30.a0;
import d30.c0;
import dl.co;
import ff3.k;
import java.util.Calendar;
import jp1.t;
import rg0.j1;
import we3.n;
import we3.x;

/* loaded from: classes7.dex */
public class c implements a0 {

    /* renamed from: e, reason: collision with root package name */
    public final int f144371e;

    /* renamed from: n, reason: collision with root package name */
    public final int f144377n;

    /* renamed from: o, reason: collision with root package name */
    public final IListener f144378o;

    /* renamed from: d, reason: collision with root package name */
    public long f144370d = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f144372f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f144373g = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f144374h = false;

    /* renamed from: i, reason: collision with root package name */
    public long f144375i = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f144376m = 0;

    public c() {
        this.f144371e = 0;
        final b0 b0Var = b0.f50648d;
        IListener<PauseAutoGetBigImgEvent> iListener = new IListener<PauseAutoGetBigImgEvent>(b0Var) { // from class: com.tencent.mm.plugin.priority.model.c2c.img.C2CImgAutoDownloader$1
            {
                this.__eventId = -27874186;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                PauseAutoGetBigImgEvent pauseAutoGetBigImgEvent = (PauseAutoGetBigImgEvent) iEvent;
                if (k.f228714a.c(1, pauseAutoGetBigImgEvent.f51955g.f212507b) == 0) {
                    co coVar = pauseAutoGetBigImgEvent.f51955g;
                    int i16 = coVar.f212506a ? 1 : -1;
                    c cVar = this.f144367d;
                    int i17 = cVar.f144372f + i16;
                    cVar.f144372f = i17;
                    if (i17 < 0) {
                        cVar.f144372f = 0;
                        m2.e("MicroMsg.Priority.C2CImgAutoDownloader", "pauseCnt < 0", null);
                    }
                    if (cVar.f144372f == 0) {
                        cVar.f144373g = "";
                    } else {
                        if (coVar.f212506a) {
                            str = coVar.f212507b;
                            String str2 = cVar.f144373g;
                            boolean z16 = x8.f182599a;
                            if (str == null) {
                                str = str2;
                            }
                        } else {
                            str = cVar.f144373g;
                        }
                        cVar.f144373g = str;
                    }
                    m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "req pause: %b count: %d talker %s", Boolean.valueOf(coVar.f212506a), Integer.valueOf(cVar.f144372f), cVar.f144373g);
                    cVar.d();
                }
                return false;
            }
        };
        this.f144378o = iListener;
        this.f144377n = Process.myUid();
        iListener.alive();
        this.f144371e = R.drawable.bzt;
    }

    public void a(long j16, long j17, boolean z16) {
        if (!z16) {
            m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "imglocalId " + j16 + " msglocalid " + j17 + " false", null);
            return;
        }
        if (w4.y(a3.f181960a)) {
            return;
        }
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_AUTOGETBIG_IMG_CURRENT_LONG;
        long jK1 = x8.k1((Long) r2VarD.m(y2Var, null), 0L);
        long jE1 = x8.E1((String) DateFormat.format("M", System.currentTimeMillis()));
        j1.u().d().x(y2Var, Long.valueOf(jK1 + 1));
        j1.u().d().x(y2.USERINFO_AUTOGETBIG_IMG_CURRENT_DATE_LONG, Long.valueOf(jE1));
    }

    public boolean b() {
        if (!w4.y(a3.f181960a)) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        int i16 = calendar.get(11);
        return i16 == 1 ? calendar.get(12) >= Math.abs(j1.b().h()) % 30 : i16 >= 2 && i16 <= 6;
    }

    public boolean c() {
        if (this.f144370d != 0) {
            ((i) ((c0) n0.c(c0.class))).getClass();
            e0 e0VarD2 = c2.ya().D2(this.f144373g, this.f144370d);
            if (e0VarD2 != null) {
                ((i) ((c0) n0.c(c0.class))).getClass();
                m mVarGa = c2.ga();
                long j16 = e0VarD2.f66876a;
                long j17 = this.f144370d;
                String str = this.f144373g;
                int i16 = e0VarD2.f66883h;
                mVarGa.getClass();
                if (str == null) {
                    str = "";
                }
                com.tencent.mm.modelimage.k kVar = new com.tencent.mm.modelimage.k(j16, j17, str, i16);
                com.tencent.mm.modelimage.k kVar2 = mVarGa.f66981f;
                if ((kVar2 != null && kVar2.equals(kVar)) || mVarGa.f66979d.indexOf(kVar) >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public void d() {
        if (this.f144370d != 0) {
            ((i) ((c0) n0.c(c0.class))).getClass();
            e0 e0VarD2 = c2.ya().D2(this.f144373g, this.f144370d);
            if (e0VarD2 != null) {
                ((i) ((c0) n0.c(c0.class))).getClass();
                m mVarGa = c2.ga();
                long j16 = e0VarD2.f66876a;
                long j17 = this.f144370d;
                String str = this.f144373g;
                int i16 = e0VarD2.f66883h;
                mVarGa.getClass();
                if (str == null) {
                    str = "";
                }
                com.tencent.mm.modelimage.k kVar = new com.tencent.mm.modelimage.k(j16, j17, str, i16);
                com.tencent.mm.modelimage.k kVar2 = mVarGa.f66981f;
                if ((kVar2 != null && kVar2.equals(kVar)) || mVarGa.f66979d.indexOf(kVar) >= 0) {
                    m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "Downloading %d", Long.valueOf(this.f144370d));
                    return;
                }
            }
            this.f144370d = 0L;
            if (e0VarD2.f66896u == 1) {
                m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "Not In DownloadImgService Queue, Already Downloaded, Force Cancel curMsgId %d", 0L);
                n nVar = (n) n0.c(n.class);
                nVar.requireAccountInitialized();
                nVar.f391478o.f(this.f144370d, 5);
            } else {
                m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "Not In DownloadImgService Queue, Not Downloaded, Force Cancel curMsgId %d", 0L);
                n nVar2 = (n) n0.c(n.class);
                nVar2.requireAccountInitialized();
                nVar2.f391478o.f(this.f144370d, 1);
            }
        }
        n nVar3 = (n) n0.c(n.class);
        nVar3.requireAccountInitialized();
        nVar3.f391484u.a(new a(this, null));
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, n1 n1Var) {
        if (i18 == 0 && i19 == 0) {
            a(j16, j17, true);
            ((x) ((t) n0.c(t.class))).fa(j17, str, true, false);
            ql3.f.INSTANCE.idkeyStat(957L, 54L, 1L, false);
        } else {
            m2.e("MicroMsg.Priority.C2CImgAutoDownloader", "img " + j16 + "msgLocalId " + j17 + " download failed", null);
            ((x) ((t) n0.c(t.class))).fa(j17, str, false, false);
            ql3.f.INSTANCE.idkeyStat(957L, 53L, 1L, false);
        }
        this.f144370d = 0L;
        m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "normal download mode check network stat", null);
        this.f144374h = true;
        int i26 = this.f144377n;
        this.f144375i = TrafficStats.getUidRxBytes(i26);
        this.f144376m = TrafficStats.getUidTxBytes(i26);
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        l lVar = nVar.f391484u;
        b bVar = new b(this);
        bf3.k kVar = lVar.f15070b;
        if (kVar != null) {
            lVar.f15070b.sendMessageDelayed(kVar.obtainMessage(1, bVar), 1000L);
        }
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        m2.j("MicroMsg.Priority.C2CImgAutoDownloader", "onImgTaskCanceled %d", Long.valueOf(j17));
        this.f144370d = 0L;
        ((x) ((t) n0.c(t.class))).fa(j17, str, false, true);
        ql3.f.INSTANCE.idkeyStat(957L, 57L, 1L, false);
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, n1 n1Var) {
    }
}
