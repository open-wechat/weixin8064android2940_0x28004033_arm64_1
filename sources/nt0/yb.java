package nt0;

import com.tencent.mm.autogen.events.SyncPauseEvent;

/* loaded from: classes10.dex */
public class yb {

    /* renamed from: a */
    public final xb f314552a;

    /* renamed from: b */
    public long f314553b;

    /* renamed from: c */
    public long f314554c;

    /* renamed from: d */
    public String f314555d;

    /* renamed from: e */
    public int f314556e;

    public yb(xb xbVar) {
        this.f314552a = null;
        this.f314553b = 0L;
        this.f314554c = 0L;
        this.f314555d = "";
        this.f314556e = 1;
        nh5.a.g(null, xbVar != null);
        this.f314552a = xbVar;
        this.f314556e = 1;
        this.f314553b = 0L;
        this.f314554c = 0L;
        this.f314555d = "";
    }

    public final synchronized void a() {
        if (this.f314556e != 1) {
            long j16 = this.f314553b + this.f314554c;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (j16 < System.currentTimeMillis()) {
                b();
            }
        }
    }

    public synchronized void b() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (this.f314556e == 1) {
            return;
        }
        this.f314556e = 1;
        this.f314553b = 0L;
        this.f314554c = 0L;
        this.f314555d = "";
        SyncPauseEvent syncPauseEvent = new SyncPauseEvent();
        syncPauseEvent.f52215g.getClass();
        syncPauseEvent.e();
    }

    public synchronized void c() {
        int i16 = this.f314556e;
        if (i16 != 2) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncPauser", "ERR: setFullPause but currState is %d  %s", Integer.valueOf(i16), new com.tencent.mm.sdk.platformtools.c4());
            return;
        }
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        System.currentTimeMillis();
        this.f314556e = 3;
        SyncPauseEvent syncPauseEvent = new SyncPauseEvent();
        syncPauseEvent.f52215g.getClass();
        syncPauseEvent.e();
    }
}
