package com.tencent.mm.booter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.service.MMService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import tq4.vh;
import wq4.ml4;

/* loaded from: classes11.dex */
public class NotifyReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static WakerLock f60349a;

    /* renamed from: b */
    public static WakerLock f60350b;

    /* renamed from: g */
    public static u0 f60355g;

    /* renamed from: c */
    public static final Set f60351c = new HashSet();

    /* renamed from: d */
    public static final Lock f60352d = new ReentrantLock(false);

    /* renamed from: e */
    public static final byte[] f60353e = new byte[0];

    /* renamed from: f */
    public static final byte[] f60354f = new byte[0];

    /* renamed from: h */
    public static boolean f60356h = true;

    /* renamed from: i */
    public static final long[] f60357i = {0, 1, 2, 4, 6, 8, 10, 20, 50, 100, 200, 500, 1000, 2000, 3000, 4000, 5000, 7000, 10000, 20000, 30000};

    /* renamed from: j */
    public static final int[] f60358j = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};

    /* renamed from: k */
    public static final int[] f60359k = {30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50};

    public static class NotifyReceiverService extends MMService {
        @Override // com.tencent.mm.service.MMService
        public void d() {
            super.d();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiverService", "onCreate()", null);
        }

        @Override // com.tencent.mm.service.MMService
        public void e() {
            super.e();
        }

        @Override // com.tencent.mm.service.MMService
        public int g(Intent intent, int i16, int i17) {
            ArrayList arrayList = new ArrayList();
            NotifyReceiver.a(com.tencent.mm.sdk.platformtools.a3.f181960a, intent, false, arrayList);
            ((rd5.t0) rd5.t0.f344539d).h(new v0(this, arrayList), "MicroMsg.NotifyReceiverService");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiverService", "onStartCommand()", null);
            return 1;
        }
    }

    public static class NotifyService extends MMService {

        /* renamed from: i */
        public Boolean f60376i = null;

        /* renamed from: m */
        public final y0 f60377m = new NotifyReceiver$NotifyService$$e();

        /* renamed from: n */
        public sg0.x f60378n;

        @Override // com.tencent.mm.service.MMService
        public String b() {
            return "MicroMsg.NotifyReceiver";
        }

        @Override // com.tencent.mm.service.MMService
        public IBinder c(Intent intent) {
            return null;
        }

        @Override // com.tencent.mm.service.MMService
        public void f(Intent intent, int i16) {
            k(intent);
        }

        @Override // com.tencent.mm.service.MMService
        public int g(Intent intent, int i16, int i17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "NotifyService onStartCommand flags :" + i16 + "startId :" + i17 + " intent " + intent, null);
            k(intent);
            return 2;
        }

        public final void j(Intent intent) {
            char c16;
            final int iA;
            int intExtra = intent.getIntExtra("notify_option_type", 0);
            if (intExtra == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "receiveImp invalid opcode.", null);
                return;
            }
            if (!rg0.j1.a() || rg0.m.s()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "receiveImp hasSetuin:%b  isHold:%b  opcode:%d", Boolean.valueOf(rg0.j1.a()), Boolean.valueOf(rg0.m.s()), Integer.valueOf(intExtra));
                return;
            }
            if (rg0.j1.d().f66669d == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NotifyReceiver", "receiveImp  opcode:%d  getDispatcher == null", Integer.valueOf(intExtra));
                rg0.j1.d().w(true);
            }
            if (this.f60376i == null) {
                if (vs4.c.a()) {
                    this.f60376i = Boolean.FALSE;
                } else {
                    int iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("AndroidOldNotifyReceiver"), 0);
                    rg0.j1.i();
                    this.f60376i = Boolean.valueOf(iO > rj.m.b(rg0.j1.b().h(), 100));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "handleCommand useOld:%s operationCode:%d", this.f60376i, Integer.valueOf(intExtra));
            if (intExtra == 1) {
                boolean z16 = false;
                if (this.f60376i.booleanValue()) {
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    synchronized (NotifyReceiver.f60353e) {
                        if (NotifyReceiver.f60349a == null) {
                            NotifyReceiver.f60349a = new WakerLock(context, "MicroMsg.NotifyReceiver");
                        }
                        NotifyReceiver.f60349a.lock(14000L, "NotifyReceiver.handleCommand:NOTIFY_OPCODE_NETWORK_AVAILABLE");
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "dealWithLooper", null);
                if (!rg0.j1.a() || rg0.m.s()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NotifyReceiver", "receiveImp hasSetuin:" + rg0.j1.a() + " isHold:" + rg0.m.s(), null);
                    return;
                }
                if (!rg0.j1.d().f66676n) {
                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    if (context2 != null && !w4.x(w4.i(context2))) {
                        z16 = true;
                    }
                    if (z16) {
                        rg0.j1.d().g(new dv0.v0(w1.b(intent)));
                        return;
                    }
                }
                ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().h(2);
                return;
            }
            if (intExtra != 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "invald opCode:" + intExtra, null);
                return;
            }
            if (this.f60376i.booleanValue()) {
                Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                synchronized (NotifyReceiver.f60353e) {
                    if (NotifyReceiver.f60349a == null) {
                        NotifyReceiver.f60349a = new WakerLock(context3, "MicroMsg.NotifyReceiver");
                    }
                    NotifyReceiver.f60349a.lock(14000L, "NotifyReceiver.handleCommand:NOTIFY_OPCODE_NOTIFY");
                }
                final int intExtra2 = intent.getIntExtra("notify_respType", 0);
                final byte[] byteArrayExtra = intent.getByteArrayExtra("notify_respBuf");
                final byte[] byteArrayExtra2 = intent.getByteArrayExtra("notify_skey");
                long longExtra = intent.getLongExtra("notfiy_recv_time", -1L);
                final ml4 ml4VarB = w1.b(intent);
                Object[] objArr = new Object[4];
                objArr[0] = Integer.valueOf(intExtra2);
                objArr[1] = Long.valueOf(longExtra);
                objArr[2] = Integer.valueOf(byteArrayExtra != null ? byteArrayExtra.length : -1);
                objArr[3] = x8.G1(x8.l(byteArrayExtra2));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "dealWithNotify respType:%d recvTime:%d respBuf:%d sessionkey:%s ", objArr);
                ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).da(intent, "dealWithNotify");
                nl.w.i(intExtra2);
                if (intExtra2 != 39) {
                    try {
                        if (intExtra2 == 138) {
                            int iA2 = byteArrayExtra != null ? rj.u.a(byteArrayExtra, 0) : 7;
                            int i16 = byteArrayExtra == null ? 2 : 1;
                            try {
                                Lock lock = NotifyReceiver.f60352d;
                                ((ReentrantLock) lock).lock();
                                int iC = ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().c(iA2, i16, "", ml4VarB);
                                if (iC > 0) {
                                    ((HashSet) NotifyReceiver.f60351c).add(Long.valueOf(iC));
                                    NotifyReceiver.b(com.tencent.mm.sdk.platformtools.a3.f181960a, "NotifyReceiver.dealWithNotify:MMFunc_NewSync");
                                }
                                ((ReentrantLock) lock).unlock();
                            } finally {
                                try {
                                    ((ReentrantLock) NotifyReceiver.f60352d).unlock();
                                } catch (Exception unused) {
                                }
                            }
                        } else if (intExtra2 != 268369921) {
                            if (intExtra2 == 1000000205) {
                                vh vhVar = new vh();
                                try {
                                    try {
                                        vhVar.fromProtoBuf(byteArrayExtra);
                                        Lock lock2 = NotifyReceiver.f60352d;
                                        ((ReentrantLock) lock2).lock();
                                        int iC2 = ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().c(vhVar.f366683a, 1, vhVar.a(), ml4VarB);
                                        if (iC2 > 0) {
                                            ((HashSet) NotifyReceiver.f60351c).add(Long.valueOf(iC2));
                                            NotifyReceiver.b(com.tencent.mm.sdk.platformtools.a3.f181960a, "NotifyReceiver.dealWithNotify:MM_PKT_NEW_SYNC_CHECK2_RESP");
                                        }
                                        ((ReentrantLock) lock2).unlock();
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                } catch (Exception e16) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NotifyReceiver", e16, "", new Object[0]);
                                    ((ReentrantLock) NotifyReceiver.f60352d).unlock();
                                }
                            } else {
                                if (intExtra2 != 2147480001) {
                                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.booter.NotifyReceiver$NotifyService$$f
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i17 = intExtra2;
                                            byte[] bArr = byteArrayExtra;
                                            byte[] bArr2 = byteArrayExtra2;
                                            ml4 ml4Var = ml4VarB;
                                            NotifyReceiver.NotifyService notifyService = this.f60371d;
                                            notifyService.getClass();
                                            ((com.tencent.mm.plugin.zero.n1) ((co4.v) bv4.n0.c(co4.v.class))).f178450e.q(notifyService.f60377m, i17, bArr, bArr2, ml4Var);
                                        }
                                    });
                                    return;
                                }
                                int iC3 = ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().c(7L, 16, "", ml4VarB);
                                try {
                                    Lock lock3 = NotifyReceiver.f60352d;
                                    ((ReentrantLock) lock3).lock();
                                    if (iC3 > 0) {
                                        ((HashSet) NotifyReceiver.f60351c).add(Long.valueOf(iC3));
                                        NotifyReceiver.b(com.tencent.mm.sdk.platformtools.a3.f181960a, "NotifyReceiver.dealWithNotify:MM_PKT_FCM_NOTIFY");
                                    }
                                    ((ReentrantLock) lock3).unlock();
                                } finally {
                                }
                            }
                        } else if (x8.M0(byteArrayExtra2)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "dkpush dealWithNotify session:" + byteArrayExtra2, null);
                        } else if (x8.M0(byteArrayExtra) || byteArrayExtra.length <= 8) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "dkpush dealWithNotify respBuf error ", null);
                        } else {
                            int iA3 = rj.u.a(byteArrayExtra, 0);
                            int iA4 = rj.u.a(byteArrayExtra, 4);
                            if (iA4 != byteArrayExtra.length - 8) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "dkpush: respBuf length error len:" + byteArrayExtra.length, null);
                            } else {
                                byte[] bArr = new byte[iA4];
                                System.arraycopy(byteArrayExtra, 8, bArr, 0, iA4);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "dkpush PUSHDATA flag:%d bufLen:%d respBuf:%d recvTime:%d", Integer.valueOf(iA3), Integer.valueOf(iA4), Integer.valueOf(byteArrayExtra.length), Long.valueOf(longExtra));
                                try {
                                    Lock lock4 = NotifyReceiver.f60352d;
                                    ((ReentrantLock) lock4).lock();
                                    dv0.b1.a(iA3, bArr, byteArrayExtra2, ml4VarB);
                                    ((HashSet) NotifyReceiver.f60351c).add(Long.valueOf(longExtra));
                                    NotifyReceiver.b(com.tencent.mm.sdk.platformtools.a3.f181960a, "NotifyReceiver.NotifyData");
                                    ((ReentrantLock) lock4).unlock();
                                } finally {
                                    try {
                                        ((ReentrantLock) NotifyReceiver.f60352d).unlock();
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                        }
                    } catch (Exception unused3) {
                    }
                } else {
                    rg0.j1.d().g(new dv0.v0(ml4VarB));
                }
            } else {
                final int intExtra3 = intent.getIntExtra("notify_respType", 0);
                final byte[] byteArrayExtra3 = intent.getByteArrayExtra("notify_respBuf");
                final byte[] byteArrayExtra4 = intent.getByteArrayExtra("notify_skey");
                long longExtra2 = intent.getLongExtra("notfiy_recv_time", -1L);
                final ml4 ml4VarB2 = w1.b(intent);
                Object[] objArr2 = new Object[4];
                objArr2[0] = Integer.valueOf(intExtra3);
                objArr2[1] = Long.valueOf(longExtra2);
                objArr2[2] = Integer.valueOf(byteArrayExtra3 == null ? -1 : byteArrayExtra3.length);
                objArr2[3] = Integer.valueOf(byteArrayExtra4 == null ? -1 : byteArrayExtra4.length);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "dealWithNotify respType:%d recvTime:%d respBuf:%d sessionkey:%s ", objArr2);
                if (!x8.M0(byteArrayExtra4) || intExtra3 == 3941) {
                    ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).da(intent, "dealWithNotifyVer2");
                    nl.w.i(intExtra3);
                    if (intExtra3 == 39) {
                        rg0.j1.d().g(new dv0.v0(ml4VarB2));
                    } else if (intExtra3 == 138) {
                        if (byteArrayExtra3 == null) {
                            iA = 7;
                            c16 = 0;
                        } else {
                            c16 = 0;
                            iA = rj.u.a(byteArrayExtra3, 0);
                        }
                        final int i17 = byteArrayExtra3 == null ? 2 : 1;
                        Object[] objArr3 = new Object[3];
                        objArr3[c16] = Integer.valueOf(iA);
                        objArr3[1] = Integer.valueOf(i17);
                        objArr3[2] = Integer.valueOf(byteArrayExtra3 != null ? byteArrayExtra3.length : -1);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "dkpush NOTIFY or SyncCheck selector:%d scnen:%d  respBuf:%d ", objArr3);
                        ((rd5.t0) rd5.t0.f344539d).C(new Callable() { // from class: com.tencent.mm.booter.NotifyReceiver$NotifyService$$a
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return Integer.valueOf(((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().c(iA, i17, "", ml4VarB2));
                            }
                        });
                    } else if (intExtra3 != 268369921) {
                        if (intExtra3 == 1000000205) {
                            StringBuilder sb6 = new StringBuilder("oreh on newsynccheck2 notify_, notify=");
                            sb6.append(byteArrayExtra3 != null);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", sb6.toString(), null);
                            final vh vhVar2 = new vh();
                            try {
                                vhVar2.fromProtoBuf(byteArrayExtra3);
                            } catch (Exception e17) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NotifyReceiver", e17, null, new Object[0]);
                            }
                            ((rd5.t0) rd5.t0.f344539d).C(new Callable() { // from class: com.tencent.mm.booter.NotifyReceiver$NotifyService$$c
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    ml4 ml4Var = ml4VarB2;
                                    dv0.f2 f2VarDa = ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da();
                                    vh vhVar3 = vhVar2;
                                    return Integer.valueOf(f2VarDa.c(vhVar3.f366683a, 1, vhVar3.a(), ml4Var));
                                }
                            });
                        } else if (intExtra3 != 2147480001) {
                            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.booter.NotifyReceiver$NotifyService$$d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i18 = intExtra3;
                                    byte[] bArr2 = byteArrayExtra3;
                                    byte[] bArr3 = byteArrayExtra4;
                                    ml4 ml4Var = ml4VarB2;
                                    NotifyReceiver.NotifyService notifyService = this.f60366d;
                                    notifyService.getClass();
                                    ((com.tencent.mm.plugin.zero.n1) ((co4.v) bv4.n0.c(co4.v.class))).f178450e.q(notifyService.f60377m, i18, bArr2, bArr3, ml4Var);
                                }
                            });
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "dkpush FCM Notify", null);
                            ((rd5.t0) rd5.t0.f344539d).C(new Callable() { // from class: com.tencent.mm.booter.NotifyReceiver$NotifyService$$b
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    return Integer.valueOf(((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().c(7L, 16, "", ml4VarB2));
                                }
                            });
                        }
                    } else if (x8.M0(byteArrayExtra3) || byteArrayExtra3.length <= 8) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "dkpush dealWithNotify respBuf error ", null);
                    } else {
                        int iA5 = rj.u.a(byteArrayExtra3, 0);
                        int iA6 = rj.u.a(byteArrayExtra3, 4);
                        if (iA6 != byteArrayExtra3.length - 8) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "dkpush: respBuf length error len:" + byteArrayExtra3.length, null);
                        } else {
                            byte[] bArr2 = new byte[iA6];
                            System.arraycopy(byteArrayExtra3, 8, bArr2, 0, iA6);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "dkpush PUSHDATA flag:%d bufLen:%d respBuf:%d recvTime:%d", Integer.valueOf(iA5), Integer.valueOf(iA6), Integer.valueOf(byteArrayExtra3.length), Long.valueOf(longExtra2));
                            dv0.b1.a(iA5, bArr2, byteArrayExtra4, ml4VarB2);
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "dkpush dealWithNotify session null and ret sessionKey:" + byteArrayExtra4 + " respType:" + intExtra3, null);
                }
            }
        }

        public final void k(Intent intent) {
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "receiveImp receiveIntent == null", null);
                return;
            }
            if (!w1.f60683h) {
                int i16 = 0;
                if (!rg0.j1.i().f345513a.f345603d) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "summerboot WorkerProfile not has create, status %d", 0);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.f60378n != null) {
                        rg0.j1 j1VarI = rg0.j1.i();
                        sg0.x xVar = this.f60378n;
                        rg0.y1 y1Var = j1VarI.f345513a.f345607h;
                        y1Var.getClass();
                        z55.b bVar = new z55.b(xVar, y1Var);
                        synchronized (y1Var) {
                            y1Var.f442006d.remove(bVar);
                        }
                    }
                    this.f60378n = new x0(this, jCurrentTimeMillis, intent);
                    rg0.j1.i().m(this.f60378n);
                    ql3.f.INSTANCE.idkeyStat(99L, 213L, 1L, false);
                    i16 = -1;
                }
                if (i16 < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifyReceiver", "summerboot status %s", Integer.valueOf(i16));
                    return;
                } else {
                    j(intent);
                    return;
                }
            }
            w1 w1Var = w1.f60676a;
            ((Boolean) ((oh5.n) w1.f60682g).getValue()).booleanValue();
            if (rg0.j1.i().f345513a.f345603d) {
                w1Var.a();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "exe directly withKernel: syncNum=" + intent.getLongExtra("notfiy_sync_num", 0L), null);
                w1Var.c(intent);
                return;
            }
            oh5.g gVar = w1.f60677b;
            synchronized (((List) gVar.getValue())) {
                intent.putExtra("notify_kernel_pending", true);
                b1 b1Var = new b1(intent);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", "add pending " + b1Var.f60397a + ": syncNum=" + b1Var.f60398b.getLongExtra("notfiy_sync_num", 0L), null);
                ((List) gVar.getValue()).add(b1Var);
            }
            rg0.j1.i().m(new v1(System.currentTimeMillis()));
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", "wait for kernel startup", null);
            ql3.f.INSTANCE.idkeyStat(99L, 213L, 1L, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0426  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r26, android.content.Intent r27, boolean r28, java.util.ArrayList r29) {
        /*
            Method dump skipped, instructions count: 1443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.booter.NotifyReceiver.a(android.content.Context, android.content.Intent, boolean, java.util.ArrayList):void");
    }

    public static void b(Context context, String str) {
        synchronized (f60354f) {
            if (f60350b == null) {
                f60350b = new WakerLock(context, "MicroMsg.NotifyReceiver");
            }
            f60350b.lock(60000L, str);
        }
    }

    public static void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "quitLightPushMode", null);
        f60356h = false;
        r4 r4Var = (r4) com.tencent.mm.network.u2.j();
        r4Var.getClass();
        r4Var.putBoolean("is_in_notify_mode", false);
    }

    public static void d() {
        rg0.j1.d().s(138, f60355g);
        rg0.j1.d().s(39, f60355g);
        rg0.j1.d().s(268369922, f60355g);
        if (f60355g == null) {
            f60355g = new u0();
        }
        rg0.j1.d().a(138, f60355g);
        rg0.j1.d().a(39, f60355g);
        rg0.j1.d().a(268369922, f60355g);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "onReceive intent :%s", intent);
        ArrayList arrayList = new ArrayList();
        a(context, intent, true, arrayList);
        ((rd5.t0) rd5.t0.f344539d).h(new q0(this, arrayList), "MicroMsg.NotifyReceiver");
    }
}
