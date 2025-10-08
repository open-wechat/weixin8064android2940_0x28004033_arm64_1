package u34;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL;
import com.tencent.mm.plugin.talkroom.component.TalkRoomService;
import com.tencent.mm.plugin.talkroom.model.TalkRoomReceiver;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w2;
import com.tencent.mm.sdk.platformtools.x2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.p3;
import com.tencent.wcdb.core.Database;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.m7;
import nt0.n8;
import nt0.x1;
import wq4.e76;
import wq4.f76;
import wq4.g76;
import wq4.oh5;
import x03.x0;

/* loaded from: classes15.dex */
public class f0 implements u0, wv0.a, m7, wv0.c {

    /* renamed from: h */
    public String f369599h;

    /* renamed from: i */
    public int f369600i;

    /* renamed from: m */
    public long f369601m;

    /* renamed from: n */
    public int f369602n;

    /* renamed from: o */
    public int f369603o;

    /* renamed from: p */
    public int f369604p;

    /* renamed from: r */
    public r34.c f369606r;

    /* renamed from: s */
    public ILiveConEngineCallback_AIDL f369607s;

    /* renamed from: t */
    public r34.n f369608t;

    /* renamed from: u */
    public r34.k f369609u;

    /* renamed from: v */
    public x2 f369610v;

    /* renamed from: w */
    public e4 f369611w;

    /* renamed from: d */
    public int f369595d = 0;

    /* renamed from: e */
    public int f369596e = 0;

    /* renamed from: f */
    public int f369597f = 0;

    /* renamed from: g */
    public boolean f369598g = false;

    /* renamed from: q */
    public LinkedList f369605q = new LinkedList();

    /* renamed from: x */
    public final t0 f369612x = new t0();

    /* renamed from: y */
    public final ServiceConnection f369613y = new x(this);

    /* renamed from: z */
    public boolean f369614z = false;

    public f0() {
        int i16 = TalkRoomReceiver.f162547a;
        u uVar = new u();
        x2.f182580i = true;
        x2.f182579h = uVar;
    }

    @Override // wv0.a
    public void V1(String str, String str2, String str3) {
        if (str.equals(this.f369599h)) {
            t0 t0Var = this.f369612x;
            t0Var.getClass();
            q0 q0Var = new q0(t0Var, str2, str3);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                q0Var.run();
            } else {
                t0Var.f369670b.post(q0Var);
            }
        }
    }

    public void a(wv0.d dVar) {
        t0 t0Var = this.f369612x;
        t0Var.getClass();
        synchronized (dVar) {
            if (!((LinkedList) t0Var.f369669a).contains(dVar)) {
                ((LinkedList) t0Var.f369669a).add(dVar);
            }
        }
        this.f369612x.a(j());
    }

    @Override // nt0.m7
    public void b() {
        if (!x8.K0(this.f369599h)) {
            g();
        }
        this.f369614z = false;
        t0 t0Var = this.f369612x;
        t0Var.getClass();
        i0 i0Var = new i0(t0Var);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            i0Var.run();
        } else {
            t0Var.f369670b.post(i0Var);
        }
    }

    @Override // nt0.m7
    public void c() {
        try {
            if (!x8.K0(this.f369599h)) {
                r34.k kVar = this.f369609u;
                if (kVar != null) {
                    kVar.Fd();
                }
                r34.n nVar = this.f369608t;
                if (nVar != null) {
                    nVar.P0();
                }
                this.f369597f = 2;
            }
        } catch (RemoteException e16) {
            m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
        }
        this.f369614z = true;
        t0 t0Var = this.f369612x;
        t0Var.getClass();
        h0 h0Var = new h0(t0Var);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            h0Var.run();
        } else {
            t0Var.f369670b.post(h0Var);
        }
    }

    public final void d() {
        int i16;
        String str;
        int iT4;
        String hostAddress;
        int size = this.f369605q.size();
        t0 t0Var = this.f369612x;
        if (size == 0) {
            m2.e("MicroMsg.TalkRoomServer", "engine. talk relay addr list is empty", null);
            t0Var.c(3, -1, "engine.talk relay addr list empty");
            return;
        }
        int[] iArr = new int[this.f369605q.size()];
        int[] iArr2 = new int[this.f369605q.size()];
        String[] strArr = new String[this.f369605q.size()];
        m2.j("MicroMsg.TalkRoomServer", "talk relay addr cnt %d", Integer.valueOf(this.f369605q.size()));
        for (int i17 = 0; i17 < this.f369605q.size(); i17++) {
            iArr[i17] = ((e76) this.f369605q.get(i17)).f398002d;
            iArr2[i17] = ((e76) this.f369605q.get(i17)).f398003e;
            strArr[i17] = ((e76) this.f369605q.get(i17)).f398004f;
            Object[] objArr = new Object[3];
            int i18 = ((e76) this.f369605q.get(i17)).f398002d;
            try {
                hostAddress = InetAddress.getByAddress(new byte[]{(byte) ((i18 >>> 24) & 255), (byte) ((i18 >>> 16) & 255), (byte) ((i18 >>> 8) & 255), (byte) (i18 & 255)}).getHostAddress();
            } catch (Exception e16) {
                m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
                hostAddress = null;
            }
            objArr[0] = hostAddress;
            objArr[1] = ((e76) this.f369605q.get(i17)).f398004f;
            objArr[2] = Integer.valueOf(((e76) this.f369605q.get(i17)).f398003e);
            m2.j("MicroMsg.TalkRoomServer", "add talk relay addr [%s][%s][%d]", objArr);
        }
        m2.j("MicroMsg.TalkRoomServer", "engine.Open myRoomMemId %d, roomId %d, roomKey %d", Integer.valueOf(this.f369603o), Integer.valueOf(this.f369600i), Long.valueOf(this.f369601m));
        try {
            try {
                str = "";
                i16 = 0;
                try {
                    iT4 = this.f369606r.T4(this.f369607s, n8.b().D(), this.f369603o, this.f369600i, this.f369601m, iArr, iArr2, 0, strArr);
                } catch (RemoteException e17) {
                    e = e17;
                    m2.n("MicroMsg.TalkRoomServer", e, str, new Object[i16]);
                    iT4 = -99999;
                    if (iT4 < 0) {
                        return;
                    } else {
                        return;
                    }
                }
            } catch (RemoteException e18) {
                e = e18;
                str = "";
                i16 = 0;
            }
        } catch (RemoteException e19) {
            e = e19;
            i16 = 0;
            str = "";
        }
        if (iT4 < 0 || iT4 == -3) {
            return;
        }
        m2.e("MicroMsg.TalkRoomServer", "engine.Open error %d", Integer.valueOf(iT4));
        t0Var.c(3, iT4, "engine.Open error");
    }

    public final void e() {
        this.f369597f = 1;
        this.f369598g = false;
        if (m()) {
            q();
            d();
            n();
            if (this.f369610v != null) {
                m2.s("MicroMsg.TalkRoomServer", "enter talkroom not first time", null);
                return;
            }
            x2 x2Var = new x2(new d0(this), true);
            this.f369610v = x2Var;
            x2.f182581j = true;
            x2Var.f182585d = 50000L;
            boolean z16 = x8.f182599a;
            x2Var.f182584c = SystemClock.elapsedRealtime();
            long j16 = x2Var.f182585d;
            HashMap map = (HashMap) x2.f182578g;
            Iterator it = map.entrySet().iterator();
            long j17 = Database.DictDefaultMatchValue;
            while (it.hasNext()) {
                x2 x2Var2 = (x2) ((Map.Entry) it.next()).getValue();
                if (x2Var2 != null) {
                    long j18 = x2Var2.f182584c;
                    boolean z17 = x8.f182599a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - j18;
                    if (jElapsedRealtime < 0) {
                        jElapsedRealtime = 0;
                    }
                    long j19 = x2Var2.f182585d;
                    if (jElapsedRealtime <= j19) {
                        j19 -= jElapsedRealtime;
                        if (j19 < j17) {
                        }
                    }
                    j17 = j19;
                }
            }
            boolean z18 = j17 > j16;
            Map map2 = x2.f182578g;
            int i16 = x2Var.f182582a;
            ((HashMap) map2).remove(Integer.valueOf(i16));
            map.put(Integer.valueOf(i16), x2Var);
            w2 w2Var = x2.f182579h;
            if (w2Var == null || !z18) {
                return;
            }
            w2Var.prepare();
        }
    }

    public final void f(int i16) {
        if (this.f369606r != null) {
            try {
                e();
                return;
            } catch (RemoteException e16) {
                m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
                return;
            }
        }
        if (i16 == 0) {
            this.f369612x.b("bind talkroomService timeout", 3, -1);
        } else {
            new q3().postDelayed(new c0(this, i16), 50L);
        }
    }

    public final void g() {
        try {
            l.fa().a();
            r34.k kVar = this.f369609u;
            if (kVar != null) {
                kVar.Fd();
            }
            r34.n nVar = this.f369608t;
            if (nVar != null) {
                nVar.c1();
            }
            this.f369597f = 2;
        } catch (RemoteException e16) {
            m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
        }
    }

    public void h(String str, int i16) {
        m2.j("MicroMsg.TalkRoomServer", "enterTalkRoom %s scene %d", str, Integer.valueOf(i16));
        this.f369595d = i16;
        if (l(str) == 1) {
            r(l.da());
        } else {
            a(l.da());
        }
        if (this.f369596e > 0) {
            m2.j("MicroMsg.TalkRoomServer", "addListener has init before", null);
        } else {
            n8.e().a(332, this);
            n8.e().a(334, this);
            n8.e().a(336, this);
            n8.e().a(335, this);
            l.ma().a(this);
            com.tencent.mm.booter.b bVar = (com.tencent.mm.booter.b) n8.c();
            bVar.getClass();
            ((ArrayList) bVar.f60394a).add(this);
            this.f369596e = 1;
            r34.c cVar = this.f369606r;
            if (cVar != null) {
                try {
                    cVar.hg();
                    this.f369606r.W7();
                } catch (RemoteException e16) {
                    m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
                }
            }
            Intent intent = new Intent(a3.f181960a, (Class<?>) TalkRoomService.class);
            Context context = a3.f181960a;
            gu4.p pVar = gu4.q.f256207d;
            ServiceConnection serviceConnection = this.f369613y;
            pVar.a(intent, serviceConnection);
            context.bindService(intent, serviceConnection, 1);
            this.f369607s = new a0(this);
        }
        boolean zEquals = str.equals(this.f369599h);
        t0 t0Var = this.f369612x;
        if (zEquals) {
            if (this.f369597f == 2) {
                t0Var.getClass();
                k0 k0Var = new k0(t0Var);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    k0Var.run();
                    return;
                } else {
                    t0Var.f369670b.post(k0Var);
                    return;
                }
            }
            return;
        }
        this.f369599h = str;
        n8.e().g(new v34.a(str, l(str)));
        l.aa().f369627g = new v();
        v vVarFa = l.fa();
        vVarFa.getClass();
        boolean z16 = x8.f182599a;
        vVarFa.A = SystemClock.elapsedRealtime();
        l.fa().f369692v = str;
        if (l(str) == 0) {
            l.da().f369643e = true;
        }
        t0Var.getClass();
        r0 r0Var = new r0(t0Var, str);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            r0Var.run();
        } else {
            t0Var.f369670b.post(r0Var);
        }
    }

    public void i() {
        int iHg;
        int i16;
        m2.j("MicroMsg.TalkRoomServer", "exitTalkRoom", null);
        u(false);
        if (x8.K0(this.f369599h)) {
            m2.j("MicroMsg.TalkRoomServer", "exitTalkRoom: has exited", null);
            return;
        }
        v vVarFa = l.fa();
        long j16 = vVarFa.A;
        if (j16 != 0) {
            vVarFa.f369675e = (int) ((SystemClock.elapsedRealtime() - j16) / 1000);
        }
        this.f369597f = 0;
        this.f369598g = false;
        int i17 = this.f369600i;
        n8.e().g(new v34.b(i17, this.f369601m, i17 != 0 ? this.f369599h : "", l(this.f369599h)));
        r34.c cVar = this.f369606r;
        int iW7 = -99999;
        if (cVar != null) {
            try {
                iHg = cVar.hg();
            } catch (RemoteException e16) {
                m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
                iHg = -99999;
            }
            if (iHg < 0) {
                m2.e("MicroMsg.TalkRoomServer", "engine.Close error %d", Integer.valueOf(iHg));
            }
            PByteArray pByteArray = new PByteArray();
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str = this.f369599h;
            ((o53.a) u0Var).getClass();
            String strC = x1.c(str);
            r34.c cVar2 = this.f369606r;
            if (cVar2 != null) {
                int[] iArr = new int[1];
                try {
                    pByteArray.value = cVar2.v1(iArr, strC);
                } catch (RemoteException e17) {
                    iArr[0] = -99999;
                    m2.n("MicroMsg.TalkRoomServer", e17, "", new Object[0]);
                }
                i16 = iArr[0];
            } else {
                i16 = -99;
            }
            if (i16 == 0) {
                String str2 = new String(pByteArray.value);
                m2.j("MicroMsg.TalkRoomServer", "getStatis==> pba.len %d, info: %s", Integer.valueOf(pByteArray.value.length), str2);
                LinkedList linkedList = new LinkedList();
                g76 g76Var = new g76();
                g76Var.f399671d = 10402;
                oh5 oh5Var = new oh5();
                oh5Var.f406577d = str2;
                oh5Var.f406578e = true;
                g76Var.f399672e = oh5Var;
                g76 g76Var2 = new g76();
                g76Var2.f399671d = 10404;
                oh5 oh5Var2 = new oh5();
                oh5Var2.f406577d = l.fa().toString();
                oh5Var2.f406578e = true;
                g76Var2.f399672e = oh5Var2;
                linkedList.add(g76Var);
                linkedList.add(g76Var2);
                n8.e().g(new v34.g(linkedList, l(this.f369599h)));
            }
        }
        this.f369599h = "";
        this.f369600i = 0;
        this.f369601m = 0L;
        this.f369602n = 0;
        this.f369603o = 0;
        this.f369604p = 0;
        this.f369605q.clear();
        q();
        t0 t0Var = this.f369612x;
        t0Var.getClass();
        s0 s0Var = new s0(t0Var);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            s0Var.run();
        } else {
            t0Var.f369670b.post(s0Var);
        }
        p pVarDa = l.da();
        pVarDa.f369645g.post(new o(pVarDa));
        this.f369596e = 0;
        n8.e().s(332, this);
        n8.e().s(334, this);
        n8.e().s(336, this);
        n8.e().s(335, this);
        l.ma().f(this);
        ((ArrayList) ((com.tencent.mm.booter.b) n8.c()).f60394a).remove(this);
        r(l.da());
        r34.c cVar3 = this.f369606r;
        if (cVar3 != null) {
            try {
                iW7 = cVar3.W7();
            } catch (RemoteException e18) {
                m2.n("MicroMsg.TalkRoomServer", e18, "", new Object[0]);
            }
        }
        try {
            a3.f181960a.unbindService(this.f369613y);
            a3.f181960a.stopService(new Intent(a3.f181960a, (Class<?>) TalkRoomService.class));
        } catch (Exception e19) {
            m2.n("MicroMsg.TalkRoomServer", e19, "unbindService err", new Object[0]);
        }
        this.f369606r = null;
        if (iW7 < 0) {
            m2.e("MicroMsg.TalkRoomServer", "engine.uninitLive error %d", Integer.valueOf(iW7));
        }
    }

    public String j() {
        Iterator it = l.ma().d(this.f369599h).iterator();
        while (it.hasNext()) {
            f76 f76Var = (f76) it.next();
            if (f76Var.f398856d == this.f369604p) {
                return f76Var.f398857e;
            }
        }
        return null;
    }

    public List k() {
        return l.ma().d(this.f369599h);
    }

    public int l(String str) {
        if (this.f369595d == 1) {
            return 1;
        }
        if (xv0.d.a() != null) {
            if (((x0) xv0.d.a()).f(this.f369599h)) {
                return 1;
            }
        }
        return 0;
    }

    public final boolean m() {
        int iA7;
        try {
            iA7 = this.f369606r.a7();
        } catch (RemoteException e16) {
            m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
            iA7 = -99999;
        }
        m2.j("MicroMsg.TalkRoomServer", "engine.protocalInit", null);
        if (iA7 >= 0 || iA7 == -3) {
            return true;
        }
        this.f369606r = null;
        m2.f("MicroMsg.TalkRoomServer", "engine.protocalInit error %d", Integer.valueOf(iA7));
        this.f369612x.b("enterTalkRoom protocalInit failed", 3, -1);
        return false;
    }

    public final void n() {
        r34.c cVar = this.f369606r;
        if (cVar == null) {
            m2.e("MicroMsg.TalkRoomServer", "the engine should not be null.", null);
            return;
        }
        r34.n nVarU5 = cVar.U5(new e0(this));
        this.f369608t = nVarU5;
        nVarU5.start();
        r34.k kVarY3 = this.f369606r.Y3();
        this.f369609u = kVarY3;
        kVarY3.start();
    }

    public void o() {
        m2.j("MicroMsg.TalkRoomServer", "putAwayMic", null);
        v vVarFa = l.fa();
        if (vVarFa.F && !vVarFa.E) {
            vVarFa.f369696z++;
        }
        vVarFa.E = false;
        vVarFa.F = false;
        if (this.f369597f < 3) {
            m2.s("MicroMsg.TalkRoomServer", "putAwayMic  err, isnot getting or has not got mic", null);
            return;
        }
        e4 e4Var = this.f369611w;
        if (e4Var != null) {
            e4Var.d();
            this.f369611w = null;
        }
        g();
        int i16 = this.f369600i;
        long j16 = this.f369601m;
        String str = this.f369599h;
        n8.e().g(new v34.d(i16, j16, 2, str, l(str)));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int iVf;
        m2.j("MicroMsg.TalkRoomServer", "type:%d  errType:%d  errCode:%d", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17));
        v34.f fVar = (v34.f) n1Var;
        if (fVar.K() == null || !fVar.K().equals(this.f369599h)) {
            m2.s("MicroMsg.TalkRoomServer", "%s, now :%s this is the old sceneEnd, abandon it!!", fVar.K(), this.f369599h);
            return;
        }
        t0 t0Var = this.f369612x;
        if (i16 != 0 || i17 != 0) {
            if (n1Var.getType() == 332) {
                v vVarFa = l.fa();
                long j16 = vVarFa.A;
                if (j16 != 0) {
                    vVarFa.f369671a = 2;
                    boolean z16 = x8.f182599a;
                    vVarFa.f369672b = SystemClock.elapsedRealtime() - j16;
                }
                if (i16 == 4) {
                    l.fa().f369695y = i17;
                }
                t0Var.b("cgi enter failed : errType:" + i16 + " errCode:" + i17, i16, i17);
                i();
                return;
            }
            if (n1Var.getType() == 334) {
                if (((v34.d) n1Var).f378063g != 1) {
                    return;
                }
                v vVarFa2 = l.fa();
                vVarFa2.f369678h++;
                vVarFa2.C = 0L;
                g();
                m2.s("MicroMsg.TalkRoomServer", "onSceneEnd SeizeMicFailed", null);
                if (i16 == 4 && (i17 == 311 || i17 == 340)) {
                    t0Var.d(i17);
                    return;
                } else {
                    t0Var.c(i16, i17, "TalkMicAction failed!!");
                    return;
                }
            }
            if (n1Var.getType() == 336) {
                this.f369598g = false;
                t0Var.c(i16, i17, "TalkGetMember failed!!");
                i();
                return;
            } else if (n1Var.getType() == 335) {
                t0Var.c(i16, i17, "TalkNoop failed!!");
                i();
                return;
            }
        }
        if (n1Var.getType() == 332) {
            v vVarFa3 = l.fa();
            long j17 = vVarFa3.A;
            if (j17 != 0) {
                vVarFa3.f369671a = 1;
                boolean z17 = x8.f182599a;
                vVarFa3.f369672b = SystemClock.elapsedRealtime() - j17;
            }
            v34.a aVar = (v34.a) n1Var;
            this.f369600i = aVar.f378045g;
            this.f369601m = aVar.f378046h;
            this.f369602n = aVar.f378047i;
            this.f369603o = aVar.f378048m;
            this.f369605q = aVar.f378050o;
            v vVarFa4 = l.fa();
            int i18 = this.f369600i;
            long j18 = this.f369601m;
            vVarFa4.f369693w = i18;
            vVarFa4.f369694x = j18;
            l.ma().g(this.f369599h, aVar.f378049n, null, null, fVar.L());
            f(100);
            return;
        }
        if (n1Var.getType() != 334) {
            if (n1Var.getType() == 336) {
                v34.c cVar = (v34.c) n1Var;
                l.ma().g(this.f369599h, cVar.f378058h, null, null, fVar.L());
                int i19 = cVar.f378057g;
                if (i19 > this.f369602n) {
                    this.f369602n = i19;
                    if (this.f369597f >= 3) {
                        t0Var.d(311);
                    }
                    g();
                }
                this.f369598g = false;
                t0Var.a(j());
            }
            if (n1Var.getType() == 335 && this.f369597f == 0) {
                t0Var.c(3, -1, "talknoop success but in outside room state");
                return;
            }
            return;
        }
        v34.d dVar = (v34.d) n1Var;
        if (dVar.f378063g != 1) {
            m2.j("MicroMsg.TalkRoomServer", "putaway Mic successFul", null);
            return;
        }
        v vVarFa5 = l.fa();
        long j19 = vVarFa5.C;
        if (j19 != 0) {
            boolean z18 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j19;
            long j26 = vVarFa5.f369676f;
            int i26 = vVarFa5.B;
            long j27 = (j26 * i26) + jElapsedRealtime;
            int i27 = i26 + 1;
            vVarFa5.f369676f = j27 / i27;
            vVarFa5.B = i27;
            vVarFa5.f369677g++;
            vVarFa5.C = 0L;
        }
        m2.j("MicroMsg.TalkRoomServer", "dealWithSeizeMic seize Mic successFul", null);
        int i28 = dVar.f378064h;
        if (i28 < this.f369602n) {
            m2.s("MicroMsg.TalkRoomServer", "micSeq is smaller seizeSeq %d, now %d", Integer.valueOf(i28), Integer.valueOf(this.f369602n));
            g();
            t0Var.d(311);
            return;
        }
        this.f369602n = i28;
        try {
            iVf = this.f369606r.Vf(i28);
        } catch (RemoteException e16) {
            m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
            iVf = -99999;
        }
        if (this.f369597f != 3) {
            m2.j("MicroMsg.TalkRoomServer", "dealWithSeizeMic not in getting mic state", null);
            return;
        }
        t0Var.getClass();
        m0 m0Var = new m0(t0Var);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m0Var.run();
        } else {
            t0Var.f369670b.post(m0Var);
        }
        this.f369597f = 4;
        if (iVf < 0) {
            m2.e("MicroMsg.TalkRoomServer", "SetCurrentMicId err: %d ", Integer.valueOf(iVf));
        }
        if (this.f369611w != null) {
            return;
        }
        e4 e4Var = new e4(new b0(this), true);
        this.f369611w = e4Var;
        e4Var.c(5000L, 5000L);
    }

    public void p(boolean z16) {
        m2.j("MicroMsg.TalkRoomServer", "reConnect talkRoomUsername: %s", this.f369599h);
        if (x8.K0(this.f369599h) || this.f369597f < 2) {
            return;
        }
        l.fa().f369679i++;
        if (z16) {
            if (!m()) {
                return;
            }
            try {
                n();
            } catch (RemoteException e16) {
                m2.e("MicroMsg.TalkRoomServer", e16.toString(), null);
                m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
            }
        }
        g();
        this.f369597f = 1;
        try {
            r34.c cVar = this.f369606r;
            if (cVar != null) {
                cVar.hg();
            }
        } catch (RemoteException e17) {
            m2.n("MicroMsg.TalkRoomServer", e17, "", new Object[0]);
        }
        if (this.f369600i != 0) {
            d();
        }
        if (z16) {
            return;
        }
        t0 t0Var = this.f369612x;
        t0Var.getClass();
        j0 j0Var = new j0(t0Var);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            j0Var.run();
        } else {
            t0Var.f369670b.post(j0Var);
        }
    }

    public final void q() {
        r34.n nVar = this.f369608t;
        if (nVar != null) {
            try {
                nVar.release();
            } catch (RemoteException e16) {
                m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
            }
            this.f369608t = null;
        }
        r34.k kVar = this.f369609u;
        if (kVar != null) {
            try {
                kVar.release();
            } catch (RemoteException e17) {
                m2.n("MicroMsg.TalkRoomServer", e17, "", new Object[0]);
            }
            this.f369609u = null;
        }
        x2 x2Var = this.f369610v;
        if (x2Var != null) {
            ((HashMap) x2.f182578g).remove(Integer.valueOf(x2Var.f182582a));
            this.f369610v = null;
        }
        e4 e4Var = this.f369611w;
        if (e4Var != null) {
            e4Var.d();
            this.f369611w = null;
        }
    }

    public void r(wv0.d dVar) {
        t0 t0Var = this.f369612x;
        t0Var.getClass();
        synchronized (dVar) {
            ((LinkedList) t0Var.f369669a).remove(dVar);
        }
    }

    public void s() {
        m2.j("MicroMsg.TalkRoomServer", "resumeRecord in state %d", Integer.valueOf(this.f369597f));
        if (this.f369597f != 4) {
            return;
        }
        v vVarFa = l.fa();
        vVarFa.E = true;
        boolean z16 = x8.f182599a;
        vVarFa.D = SystemClock.elapsedRealtime();
        try {
            this.f369609u.rd();
        } catch (RemoteException e16) {
            m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
        }
    }

    public boolean t() {
        m2.j("MicroMsg.TalkRoomServer", "seizeMic", null);
        if (this.f369597f != 2) {
            m2.j("MicroMsg.TalkRoomServer", "seizeMic  not int the appropriate state", null);
            if (this.f369597f == 0) {
                this.f369612x.c(3, -1, "seizeMic in outside room state");
            }
            return false;
        }
        r34.n nVar = this.f369608t;
        if (nVar != null) {
            try {
                nVar.P0();
            } catch (RemoteException e16) {
                m2.n("MicroMsg.TalkRoomServer", e16, "", new Object[0]);
            }
        }
        this.f369597f = 3;
        int i16 = this.f369600i;
        long j16 = this.f369601m;
        String str = this.f369599h;
        n8.e().g(new v34.d(i16, j16, 1, str, l(str)));
        v vVarFa = l.fa();
        vVarFa.getClass();
        boolean z16 = x8.f182599a;
        vVarFa.C = SystemClock.elapsedRealtime();
        l.fa().F = true;
        return true;
    }

    public final void u(boolean z16) {
        if (x8.K0(this.f369599h)) {
            return;
        }
        p3 p3VarP = ((com.tencent.mm.storage.q3) n8.b().s()).p(this.f369599h);
        if (p3VarP == null) {
            return;
        }
        p3VarP.H1(s53.a.b(p3VarP, z16 ? 5 : 6, p3VarP.F0()));
        ((com.tencent.mm.storage.q3) n8.b().s()).Y(p3VarP, this.f369599h);
    }
}
