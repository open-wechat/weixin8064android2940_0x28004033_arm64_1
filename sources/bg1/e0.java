package bg1;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Looper;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.n1;
import gf5.o1;
import java.util.LinkedList;
import java.util.function.Consumer;
import rg0.j1;
import wq4.nh5;

/* loaded from: classes14.dex */
public class e0 {

    /* renamed from: a */
    public LinkedList f15439a;

    /* renamed from: b */
    public String f15440b;

    /* renamed from: f */
    public final zf1.g f15444f;

    /* renamed from: h */
    public final h0 f15446h;

    /* renamed from: c */
    public String f15441c = "";

    /* renamed from: d */
    public boolean f15442d = false;

    /* renamed from: e */
    public long f15443e = 0;

    /* renamed from: g */
    public String f15445g = "";

    /* renamed from: i */
    public final e4 f15447i = new e4(Looper.getMainLooper(), (d4) new f0(this), true);

    /* renamed from: j */
    public final BroadcastReceiver f15448j = new g0(this);

    public e0(h0 h0Var, zf1.g gVar) {
        this.f15446h = h0Var;
        this.f15444f = gVar;
    }

    public final void a(boolean z16) {
        String strA = zf1.l.A(a3.f181960a);
        if (strA.equals(this.f15441c)) {
            long j16 = this.f15443e;
            boolean z17 = x8.f182599a;
            if (System.currentTimeMillis() - j16 < 30000) {
                return;
            }
        }
        m2.j("MicroMsg.CheckNetworkGenQrCodeHandler", "checkNetStatus newWifiName:%s, preWifiName:%s", strA, this.f15441c);
        if (j1.a()) {
            if (!strA.equals(this.f15441c) || z16) {
                d.i().h().f3015a.set(0);
            }
            this.f15441c = strA;
            if (!c(null)) {
                m2.e("MicroMsg.CheckNetworkGenQrCodeHandler", "checkNetStatus initNetSceneParameter failed", null);
                this.f15442d = false;
                return;
            }
            this.f15442d = false;
            if (rg0.m.g() != 0) {
                m2.j("MicroMsg.CheckNetworkGenQrCodeHandler", "checkNetStatus create QRCode online ", null);
                LinkedList addressList = this.f15439a;
                String wifiName = this.f15440b;
                Consumer consumer = new Consumer() { // from class: bg1.e0$$b
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        hg1.j jVar = (hg1.j) obj;
                        e0 e0Var = this.f15450a;
                        e0Var.getClass();
                        Integer numValueOf = Integer.valueOf(jVar.f261370b);
                        int i16 = jVar.f261371c;
                        m2.j("MicroMsg.CheckNetworkGenQrCodeHandler", "backup move receive createQrcode response.[%d,%d,%s]", numValueOf, Integer.valueOf(i16), jVar.f261372d);
                        int i17 = jVar.f261370b;
                        h0 h0Var = e0Var.f15446h;
                        zf1.g gVar = e0Var.f15444f;
                        if (i17 != 0 || i16 != 0) {
                            if (i16 == -100 || i16 == -2023) {
                                e0Var.b();
                                return;
                            }
                            gVar.f444539a = -11;
                            boolean z18 = x8.f182599a;
                            ((c0) h0Var).a(-11, null);
                            return;
                        }
                        o1 o1Var = (o1) jVar.f261369a;
                        zf1.f.f444531h = (o1Var.f242874p[4] ? o1Var.f242868g : new nh5()).f405660f.f181696a;
                        d.i().f444534b = "";
                        d dVarI = d.i();
                        boolean[] zArr = o1Var.f242874p;
                        dVarI.f444535c = zArr[5] ? o1Var.f242869h : "";
                        d.i().f444536d = zArr[6] ? o1Var.f242870i : "";
                        d.i().f15395o = zArr[9] ? o1Var.f242873o : "";
                        byte[] bArr = (zArr[2] ? o1Var.f242866e : new nh5()).f405660f.f181696a;
                        if (bArr != null) {
                            gVar.f444539a = 51;
                            boolean z19 = x8.f182599a;
                            ((c0) h0Var).a(51, bArr);
                        }
                    }
                };
                kotlin.jvm.internal.o.g(addressList, "addressList");
                kotlin.jvm.internal.o.g(wifiName, "wifiName");
                LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
                if (lifecycleScope != null) {
                    kotlinx.coroutines.l.d(lifecycleScope, null, null, new hg1.s(addressList, wifiName, consumer, null), 3, null);
                } else {
                    consumer.accept(new hg1.j(null, 3, -1, "No account scope"));
                }
            } else {
                m2.j("MicroMsg.CheckNetworkGenQrCodeHandler", "checkNetStatus create QRCode offline", null);
                b();
            }
            this.f15443e = System.currentTimeMillis();
        }
    }

    public final void b() {
        String ticket = d.i().f15395o;
        LinkedList addressList = this.f15439a;
        String wifiName = this.f15440b;
        Consumer consumer = new Consumer() { // from class: bg1.e0$$a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                hg1.j jVar = (hg1.j) obj;
                e0 e0Var = this.f15449a;
                e0Var.getClass();
                Integer numValueOf = Integer.valueOf(jVar.f261370b);
                int i16 = jVar.f261371c;
                m2.j("MicroMsg.CheckNetworkGenQrCodeHandler", "backup move receive createOffilineQrcode response.[%d,%d,%s]", numValueOf, Integer.valueOf(i16), jVar.f261372d);
                n1 n1Var = (n1) jVar.f261369a;
                int i17 = jVar.f261370b;
                h0 h0Var = e0Var.f15446h;
                zf1.g gVar = e0Var.f15444f;
                if (i17 != 0 || i16 != 0 || n1Var == null) {
                    gVar.f444539a = -11;
                    boolean z16 = x8.f182599a;
                    ((c0) h0Var).a(-11, null);
                    return;
                }
                boolean[] zArr = n1Var.f242580i;
                boolean z17 = zArr[2];
                if (z17) {
                    if ((z17 ? n1Var.f242576e : new nh5()).f405658d > 0) {
                        gVar.f444539a = 51;
                        boolean z18 = x8.f182599a;
                        ((c0) h0Var).a(51, (zArr[2] ? n1Var.f242576e : new nh5()).f405660f.f181696a);
                    }
                }
            }
        };
        kotlin.jvm.internal.o.g(addressList, "addressList");
        kotlin.jvm.internal.o.g(wifiName, "wifiName");
        kotlin.jvm.internal.o.g(ticket, "ticket");
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            kotlinx.coroutines.l.d(lifecycleScope, null, null, new hg1.p(addressList, wifiName, ticket, consumer, null), 3, null);
        } else {
            consumer.accept(new hg1.j(null, 3, -1, "No account scope"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bg1.e0.c(java.lang.String):boolean");
    }

    public void d(String str, String str2) {
        Boolean boolValueOf = Boolean.valueOf(this.f15442d);
        e4 e4Var = this.f15447i;
        m2.j("MicroMsg.CheckNetworkGenQrCodeHandler", "start check network and gen qrcode handler starting:%b stop:%b, ip:%s", boolValueOf, Boolean.valueOf(e4Var.e()), str);
        this.f15445g = str2;
        if (this.f15442d) {
            return;
        }
        this.f15442d = true;
        boolean z16 = x8.f182599a;
        this.f15443e = System.currentTimeMillis();
        if (c(str)) {
            this.f15441c = null;
            a(false);
        } else {
            this.f15444f.f444539a = -4;
            ((c0) this.f15446h).a(-4, null);
        }
        e4Var.c(5000L, 5000L);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            a3.f181960a.registerReceiver(this.f15448j, intentFilter);
        } catch (Exception e16) {
            m2.e("MicroMsg.CheckNetworkGenQrCodeHandler", e16.getMessage(), null);
        }
    }

    public void e() {
        m2.j("MicroMsg.CheckNetworkGenQrCodeHandler", "stop check network and gen qrcode handler.", null);
        this.f15442d = false;
        this.f15447i.d();
        try {
            a3.f181960a.unregisterReceiver(this.f15448j);
        } catch (Exception e16) {
            m2.e("MicroMsg.CheckNetworkGenQrCodeHandler", e16.getMessage(), null);
        }
    }
}
