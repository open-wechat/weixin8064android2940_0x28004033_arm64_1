package am5;

import bm5.o;
import j6.a$$h;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class k {

    /* renamed from: a */
    public final boolean f4563a;

    /* renamed from: b */
    public final bm5.m f4564b;

    /* renamed from: c */
    public final j f4565c;

    /* renamed from: d */
    public boolean f4566d;

    /* renamed from: e */
    public int f4567e;

    /* renamed from: f */
    public long f4568f;

    /* renamed from: g */
    public boolean f4569g;

    /* renamed from: h */
    public boolean f4570h;

    /* renamed from: i */
    public final bm5.k f4571i = new bm5.k();

    /* renamed from: j */
    public final bm5.k f4572j = new bm5.k();

    /* renamed from: k */
    public final byte[] f4573k;

    /* renamed from: l */
    public final bm5.i f4574l;

    public k(boolean z16, bm5.m mVar, j jVar) {
        if (mVar == null) {
            throw new NullPointerException("source == null");
        }
        if (jVar == null) {
            throw new NullPointerException("frameCallback == null");
        }
        this.f4563a = z16;
        this.f4564b = mVar;
        this.f4565c = jVar;
        this.f4573k = z16 ? null : new byte[4];
        this.f4574l = z16 ? null : new bm5.i();
    }

    public final void a() throws IOException {
        short s16;
        g gVar;
        long j16 = this.f4568f;
        if (j16 > 0) {
            this.f4564b.y1(this.f4571i, j16);
            if (!this.f4563a) {
                this.f4571i.j(this.f4574l);
                this.f4574l.a(0L);
                i.b(this.f4574l, this.f4573k);
                this.f4574l.close();
            }
        }
        switch (this.f4567e) {
            case 8:
                bm5.k kVar = this.f4571i;
                long j17 = kVar.f17066e;
                if (j17 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j17 != 0) {
                    s16 = kVar.readShort();
                    this.f4571i.v();
                    String strA = i.a(s16);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s16 = 1005;
                }
                h hVar = (h) this.f4565c;
                if (s16 == -1) {
                    hVar.getClass();
                    throw new IllegalArgumentException();
                }
                synchronized (hVar) {
                    if (hVar.f4559q != -1) {
                        throw new IllegalStateException("already closed");
                    }
                    hVar.f4559q = s16;
                    hVar.getClass();
                    gVar = null;
                    if (hVar.f4557o && hVar.f4555m.isEmpty()) {
                        g gVar2 = hVar.f4553k;
                        hVar.f4553k = null;
                        ScheduledFuture scheduledFuture = hVar.f4558p;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        ((ScheduledThreadPoolExecutor) hVar.f4552j).shutdown();
                        gVar = gVar2;
                    }
                }
                try {
                    hVar.f4544b.getClass();
                    if (gVar != null) {
                        j6.a aVar = (j6.a) hVar.f4544b;
                        aVar.f277416f.post(new a$$h(aVar));
                    }
                    ql5.e.c(gVar);
                    this.f4566d = true;
                    return;
                } catch (Throwable th6) {
                    ql5.e.c(gVar);
                    throw th6;
                }
            case 9:
                j jVar = this.f4565c;
                o oVarT = this.f4571i.t();
                h hVar2 = (h) jVar;
                synchronized (hVar2) {
                    if (!hVar2.f4560r && (!hVar2.f4557o || !hVar2.f4555m.isEmpty())) {
                        hVar2.f4554l.add(oVarT);
                        ScheduledExecutorService scheduledExecutorService = hVar2.f4552j;
                        if (scheduledExecutorService != null) {
                            ((ScheduledThreadPoolExecutor) scheduledExecutorService).execute(hVar2.f4549g);
                        }
                        return;
                    }
                    return;
                }
            case 10:
                j jVar2 = this.f4565c;
                this.f4571i.t();
                h hVar3 = (h) jVar2;
                synchronized (hVar3) {
                    hVar3.f4562t = false;
                }
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f4567e));
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void b() throws IOException {
        if (this.f4566d) {
            throw new IOException("closed");
        }
        bm5.m mVar = this.f4564b;
        long jH = mVar.h().h();
        mVar.h().b();
        try {
            int i16 = mVar.readByte() & 255;
            mVar.h().g(jH, TimeUnit.NANOSECONDS);
            this.f4567e = i16 & 15;
            boolean z16 = (i16 & 128) != 0;
            this.f4569g = z16;
            boolean z17 = (i16 & 8) != 0;
            this.f4570h = z17;
            if (z17 && !z16) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z18 = (i16 & 64) != 0;
            boolean z19 = (i16 & 32) != 0;
            boolean z26 = (i16 & 16) != 0;
            if (z18 || z19 || z26) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            int i17 = mVar.readByte() & 255;
            boolean z27 = (i17 & 128) != 0;
            boolean z28 = this.f4563a;
            if (z27 == z28) {
                throw new ProtocolException(z28 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j16 = i17 & 127;
            this.f4568f = j16;
            if (j16 == 126) {
                this.f4568f = mVar.readShort() & 65535;
            } else if (j16 == 127) {
                long j17 = mVar.readLong();
                this.f4568f = j17;
                if (j17 < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f4568f) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f4570h && this.f4568f > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z27) {
                mVar.readFully(this.f4573k);
            }
        } catch (Throwable th6) {
            mVar.h().g(jH, TimeUnit.NANOSECONDS);
            throw th6;
        }
    }
}
