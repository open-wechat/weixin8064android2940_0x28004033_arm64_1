package com.tencent.mapsdk.internal;

import android.graphics.Rect;
import com.tencent.mapsdk.core.components.protocol.jce.rtt.RttRequest;
import com.tencent.mapsdk.core.components.protocol.jce.user.user_login_t;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.la;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass13;
import com.tencent.mapsdk.internal.tk.AnonymousClass35;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class rv extends Thread {

    /* renamed from: b, reason: collision with root package name */
    public static final String f32703b = "UTF-8";

    /* renamed from: h, reason: collision with root package name */
    private static final String f32704h = "rttserverex";

    /* renamed from: i, reason: collision with root package name */
    private static final String f32705i = "getRtt";

    /* renamed from: j, reason: collision with root package name */
    private static final String f32706j = "info";

    /* renamed from: k, reason: collision with root package name */
    private static final String f32707k = "req";

    /* renamed from: l, reason: collision with root package name */
    private static final int f32708l = 30000;

    /* renamed from: a, reason: collision with root package name */
    public List<rt> f32709a;

    /* renamed from: c, reason: collision with root package name */
    private ne f32710c;

    /* renamed from: d, reason: collision with root package name */
    private lu f32711d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f32712e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f32713f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f32714g = false;

    public class a {

        /* renamed from: a, reason: collision with root package name */
        public int f32715a;

        /* renamed from: b, reason: collision with root package name */
        public int f32716b;

        private a() {
        }

        public /* synthetic */ a(rv rvVar, byte b16) {
            this();
        }
    }

    public rv(ne neVar, lu luVar) {
        this.f32710c = null;
        this.f32711d = null;
        setName("tms-traffic-refresh");
        this.f32710c = neVar;
        this.f32711d = luVar;
        this.f32709a = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f3 A[Catch: all -> 0x015e, TryCatch #1 {all -> 0x015e, blocks: (B:5:0x0006, B:6:0x000a, B:9:0x0067, B:30:0x012f, B:32:0x0132, B:28:0x00f3, B:14:0x0073, B:16:0x0082, B:19:0x0086, B:21:0x0094, B:22:0x00c6, B:24:0x00cf, B:25:0x00de, B:36:0x015d, B:7:0x000b, B:8:0x0066), top: B:43:0x0006, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int d() {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.rv.d():int");
    }

    private void e() {
        ad adVar = this.f32710c.f31949k;
        int i16 = adVar.A.f33825b.f33860m;
        Rect rectQ = adVar.q();
        double d16 = rectQ.left / 1000000.0f;
        double d17 = rectQ.bottom / 1000000.0f;
        a aVarA = a(d16, d17);
        a aVarA2 = a(rectQ.right / 1000000.0f, rectQ.top / 1000000.0f);
        tk tkVar = this.f32710c.f31947i;
        tkVar.b(tkVar.new AnonymousClass13(i16, Math.min(aVarA.f32715a, aVarA2.f32715a), Math.min(aVarA.f32716b, aVarA2.f32716b), Math.max(aVarA2.f32715a, aVarA.f32715a), Math.max(aVarA2.f32716b, aVarA.f32716b)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] f() throws java.lang.ArrayIndexOutOfBoundsException, java.lang.IllegalArgumentException, java.io.UnsupportedEncodingException {
        /*
            r10 = this;
            com.tencent.mapsdk.internal.ne r0 = r10.f32710c
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto Lc
        L9:
            r3 = r1
            goto L89
        Lc:
            com.tencent.mapsdk.internal.tk r0 = r0.f31947i
            com.tencent.mapsdk.internal.tk$35 r3 = new com.tencent.mapsdk.internal.tk$35
            r3.<init>()
            java.lang.Object r0 = r0.a(r3, r1)
            com.tencent.mapsdk.internal.ru[] r0 = (com.tencent.mapsdk.internal.ru[]) r0
            if (r0 == 0) goto L9
            int r3 = r0.length
            if (r3 != 0) goto L1f
            goto L9
        L1f:
            com.tencent.mapsdk.core.components.protocol.jce.rtt.RttRequest r3 = new com.tencent.mapsdk.core.components.protocol.jce.rtt.RttRequest
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r0.length
            r6 = r2
        L2b:
            if (r6 >= r5) goto L5f
            r7 = r0[r6]
            int r8 = r7.f32697d
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.add(r8)
            int r8 = r7.f32696c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.add(r8)
            int r8 = r7.f32699f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.add(r8)
            int r8 = r7.f32698e
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.add(r8)
            int r7 = r7.f32700g
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r4.add(r7)
            int r6 = r6 + 1
            goto L2b
        L5f:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r0.length
            r7 = r2
        L66:
            if (r7 >= r6) goto L77
            r8 = r0[r7]
            int r8 = r8.f32702i
            long r8 = (long) r8
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r5.add(r8)
            int r7 = r7 + 1
            goto L66
        L77:
            r3.crcs = r5
            r0 = r0[r2]
            int r5 = r0.f32701h
            r3.type = r5
            r3.bounds = r4
            r4 = 1
            r3.zip = r4
            int r0 = r0.f32694a
            short r0 = (short) r0
            r3.zoom = r0
        L89:
            if (r3 != 0) goto L8c
            return r1
        L8c:
            com.tencent.mapsdk.internal.lu r0 = r10.f32711d
            com.tencent.mapsdk.core.components.protocol.jce.user.user_login_t r1 = new com.tencent.mapsdk.core.components.protocol.jce.user.user_login_t
            r1.<init>()
            java.lang.String r4 = "android_sdk"
            r1.f30148pf = r4
            r1.is_login = r2
            java.lang.String r2 = com.tencent.mapsdk.internal.hn.m()
            r1.channel = r2
            java.lang.String r2 = com.tencent.mapsdk.internal.hn.d()
            r1.imei = r2
            com.tencent.mapsdk.internal.f r2 = new com.tencent.mapsdk.internal.f
            r2.<init>()
            java.lang.String r4 = "rttserverex"
            r2.c(r4)
            java.lang.String r4 = "getRtt"
            r2.d(r4)
            java.lang.String r4 = "info"
            r2.a(r4, r1)
            java.lang.String r1 = "req"
            r2.a(r1, r3)
            byte[] r1 = r2.f()
            byte[] r0 = r0.a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.rv.f():byte[]");
    }

    private RttRequest g() {
        ne neVar = this.f32710c;
        RttRequest rttRequest = null;
        if (neVar == null) {
            return null;
        }
        tk tkVar = neVar.f31947i;
        ru[] ruVarArr = (ru[]) tkVar.a(tkVar.new AnonymousClass35(), (tk.AnonymousClass35) null);
        if (ruVarArr != null && ruVarArr.length != 0) {
            rttRequest = new RttRequest();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (ru ruVar : ruVarArr) {
                arrayList.add(Integer.valueOf(ruVar.f32697d));
                arrayList.add(Integer.valueOf(ruVar.f32696c));
                arrayList.add(Integer.valueOf(ruVar.f32699f));
                arrayList.add(Integer.valueOf(ruVar.f32698e));
                arrayList.add(Integer.valueOf(ruVar.f32700g));
            }
            ArrayList<Long> arrayList2 = new ArrayList<>();
            for (ru ruVar2 : ruVarArr) {
                arrayList2.add(Long.valueOf(ruVar2.f32702i));
            }
            rttRequest.crcs = arrayList2;
            ru ruVar3 = ruVarArr[0];
            rttRequest.type = ruVar3.f32701h;
            rttRequest.bounds = arrayList;
            rttRequest.zip = (short) 1;
            rttRequest.zoom = (short) ruVar3.f32694a;
        }
        return rttRequest;
    }

    public final void a() {
        this.f32713f = true;
        synchronized (this) {
            notifyAll();
        }
    }

    public final void b() {
        this.f32713f = false;
        synchronized (this) {
            notifyAll();
        }
    }

    public final void c() {
        this.f32714g = true;
        synchronized (this) {
            notifyAll();
        }
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        int iD = 0;
        while (!this.f32714g) {
            if (!this.f32713f) {
                if (this.f32710c == null) {
                    return;
                }
                iD = d();
                this.f32710c.f31963y = true;
            }
            try {
                synchronized (this) {
                    if (this.f32712e || iD > 0) {
                        this.f32712e = true;
                        wait(30000L);
                    }
                }
            } catch (InterruptedException e16) {
                LogUtil.a(this.f32710c.N).e(la.a.f31704g, "traffic thread wait error", e16);
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void a(rt rtVar) {
        List<rt> list = this.f32709a;
        if (list == null || rtVar == null) {
            return;
        }
        list.add(rtVar);
    }

    private void b(rt rtVar) {
        List<rt> list = this.f32709a;
        if (list == null || rtVar == null) {
            return;
        }
        list.remove(rtVar);
    }

    private static byte[] a(RttRequest rttRequest) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, UnsupportedEncodingException {
        user_login_t user_login_tVar = new user_login_t();
        user_login_tVar.f30148pf = "android_sdk";
        user_login_tVar.is_login = false;
        user_login_tVar.channel = hn.m();
        user_login_tVar.imei = hn.d();
        f fVar = new f();
        fVar.c(f32704h);
        fVar.d(f32705i);
        fVar.a(f32706j, (String) user_login_tVar);
        fVar.a(f32707k, (String) rttRequest);
        return fVar.f();
    }

    private a a(double d16, double d17) {
        double dSin = Math.sin((d17 * 3.1415926d) / 180.0d);
        double dLog = ((180.0d - ((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 180.0d) / 6.2831852d)) / 360.0d) * 2.68435456E8d;
        a aVar = new a(this, (byte) 0);
        aVar.f32715a = (int) ((((d16 + 180.0d) / 360.0d) * 2.68435456E8d) + 0.5d);
        aVar.f32716b = (int) (dLog + 0.5d);
        return aVar;
    }
}
