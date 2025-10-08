package com.tencent.mm.booter;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.ReceiveMsgEvent;
import com.tencent.mm.autogen.events.SendOutMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class g3 {

    /* renamed from: q, reason: collision with root package name */
    public static final g3 f60464q = new g3();

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.storage.n2 f60465a;

    /* renamed from: b, reason: collision with root package name */
    public final IListener f60466b;

    /* renamed from: c, reason: collision with root package name */
    public final IListener f60467c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.app.k2 f60468d;

    /* renamed from: e, reason: collision with root package name */
    public f3 f60469e;

    /* renamed from: f, reason: collision with root package name */
    public int f60470f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f60471g;

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f60472h;

    /* renamed from: i, reason: collision with root package name */
    public long f60473i;

    /* renamed from: j, reason: collision with root package name */
    public long f60474j;

    /* renamed from: k, reason: collision with root package name */
    public String f60475k;

    /* renamed from: l, reason: collision with root package name */
    public long f60476l;

    /* renamed from: m, reason: collision with root package name */
    public final int f60477m;

    /* renamed from: n, reason: collision with root package name */
    public final int f60478n;

    /* renamed from: o, reason: collision with root package name */
    public final int f60479o;

    /* renamed from: p, reason: collision with root package name */
    public final int f60480p;

    public g3() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f60466b = new IListener<SendOutMsgEvent>(b0Var) { // from class: com.tencent.mm.booter.StayTimeReport$1
            {
                this.__eventId = 1245546543;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SendOutMsgEvent sendOutMsgEvent = (SendOutMsgEvent) iEvent;
                if (!(sendOutMsgEvent instanceof SendOutMsgEvent)) {
                    return false;
                }
                i8 i8Var = sendOutMsgEvent.f52098g.f213949a;
                g3 g3Var = this.f60379d;
                if (g3Var.f60469e == null) {
                    return false;
                }
                HashSet hashSet = g3Var.f60471g;
                if (hashSet.contains(Long.valueOf(i8Var.getMsgId())) || !g3Var.f60469e.f60449a.equals(i8Var.V0())) {
                    return false;
                }
                hashSet.add(Long.valueOf(i8Var.getMsgId()));
                g3Var.f60469e.f60459k++;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "sendMsg msgType:%d, SendCnt:%d", Integer.valueOf(i8Var.getType()), Integer.valueOf(g3Var.f60469e.f60459k));
                return false;
            }
        };
        this.f60467c = new IListener<ReceiveMsgEvent>(b0Var) { // from class: com.tencent.mm.booter.StayTimeReport$2
            {
                this.__eventId = 468947820;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                ReceiveMsgEvent receiveMsgEvent = (ReceiveMsgEvent) iEvent;
                if (!(receiveMsgEvent instanceof ReceiveMsgEvent)) {
                    return false;
                }
                i8 i8Var = receiveMsgEvent.f52002g.f214593a;
                g3 g3Var = this.f60380d;
                if (g3Var.f60469e == null) {
                    return false;
                }
                HashSet hashSet = g3Var.f60472h;
                if (hashSet.contains(Long.valueOf(i8Var.P0())) || (str = g3Var.f60469e.f60449a) == null || !str.equals(i8Var.V0())) {
                    return false;
                }
                hashSet.add(Long.valueOf(i8Var.P0()));
                g3Var.f60469e.f60458j++;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "receiveMsg msgType:%d, recvCnt:%d", Integer.valueOf(i8Var.getType()), Integer.valueOf(g3Var.f60469e.f60458j));
                return false;
            }
        };
        this.f60468d = new e3(this);
        this.f60470f = 0;
        this.f60471g = new HashSet();
        this.f60472h = new HashSet();
        this.f60476l = -1L;
        this.f60477m = 20;
        this.f60478n = 24;
        this.f60479o = 30;
        this.f60480p = 10800;
        try {
            this.f60465a = new com.tencent.mm.storage.n2(com.tencent.mm.storage.z2.f184811a + "staytime.cfg");
        } catch (OutOfMemoryError e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.StayTimeReport", e16, "", new Object[0]);
            StringBuilder sb6 = new StringBuilder();
            String str = com.tencent.mm.storage.z2.f184811a;
            sb6.append(str);
            sb6.append("staytime.cfg");
            w6.h(sb6.toString());
            this.f60465a = new com.tencent.mm.storage.n2(str + "staytime.cfg");
        }
    }

    public void a(String str) {
        f3 f3Var;
        this.f60466b.dead();
        this.f60467c.dead();
        this.f60468d.dead();
        this.f60472h.clear();
        this.f60471g.clear();
        boolean z16 = true;
        if (str == null || (f3Var = this.f60469e) == null) {
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[1] = Boolean.valueOf(this.f60469e == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "exitChattingUI chatUser or reprotingItem is null, chatUser:%s, reportingItem is null:%b", objArr);
            return;
        }
        if (!str.equals(f3Var.f60449a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "exitChattingUI no startedUI: %s, start:", str, this.f60469e.f60449a);
            return;
        }
        f3 f3Var2 = this.f60469e;
        long j16 = f3Var2.f60451c;
        long j17 = this.f60473i;
        boolean z17 = x8.f182599a;
        f3Var2.f60451c = j16 + ((SystemClock.elapsedRealtime() - j17) / 1000);
        com.tencent.mm.storage.n2 n2Var = this.f60465a;
        n2Var.f(5, ((String) n2Var.b(5, "")) + this.f60469e.toString());
        if (this.f60469e == null) {
            return;
        }
        long jD = n2Var.d(4, 0L);
        int iC = n2Var.c(6, 0) + 1;
        n2Var.g(6, iC);
        f3 f3Var3 = this.f60469e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "exitChattingUI, chatUser:%s, type:%d, stayTime:%d, stayWebTime:%d, chattingReportCnt:%d", f3Var3.f60449a, Integer.valueOf(f3Var3.f60450b), Long.valueOf(this.f60469e.f60451c), Integer.valueOf(this.f60469e.f60456h), Integer.valueOf(iC));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "exitChattingUI goBackHistoryStatus:%d, recnCnt:%d, sendCnt:%d", Integer.valueOf(this.f60469e.f60457i), Integer.valueOf(this.f60469e.f60458j), Integer.valueOf(this.f60469e.f60459k));
        if (x8.H1(jD) <= this.f60480p && iC <= this.f60479o) {
            z16 = false;
        }
        if (z16) {
            String str2 = ((String) n2Var.b(5, "")) + "," + jD + "," + x8.i1();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StayTimeReport", "report \uff0813062\uff09 %d: %s", 13062, str2);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(13062, str2);
            n2Var.g(6, 0);
            n2Var.f(5, "");
        }
    }
}
