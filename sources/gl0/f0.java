package gl0;

import com.tencent.mm.feature.performance.r4;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import fl0.k4;

/* loaded from: classes11.dex */
public final class f0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f254094b;

    public f0(t0 t0Var) {
        this.f254094b = t0Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "bg, curr=".concat(t0.g(this.f254094b, jCurrentTimeMillis)), null);
        t0 t0Var = this.f254094b;
        t0Var.f254219g = jCurrentTimeMillis;
        long j16 = t0Var.f254220h;
        if (1 <= j16 && j16 < jCurrentTimeMillis) {
            long j17 = jCurrentTimeMillis - j16;
            t0Var.i().setAccFgMs(this.f254094b.i().getAccFgMs() + j17);
            StringBuilder sb6 = new StringBuilder("acc fgMin: ");
            long accFgMs = this.f254094b.i().getAccFgMs();
            long j18 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            sb6.append(accFgMs / j18);
            sb6.append(", last=");
            t0 t0Var2 = this.f254094b;
            sb6.append(t0.g(t0Var2, t0Var2.f254220h));
            sb6.append(", delta=");
            sb6.append(j17 / j18);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", sb6.toString(), null);
        }
        t0 t0Var3 = this.f254094b;
        t0Var3.f254220h = 0L;
        t0Var3.b(false);
        if (this.f254094b.f254213a) {
            a3 a3VarA = a3.f254075d.a();
            a3VarA.getClass();
            if (j2.f254112b.a()) {
                ((rd5.t0) rd5.t0.f344539d).g(new u2(a3VarA));
            }
        }
        if (com.tencent.mm.sdk.platformtools.a3.s()) {
            this.f254094b.i().collectAppExpStat(false);
            this.f254094b.k();
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "fg, curr=".concat(t0.g(this.f254094b, jCurrentTimeMillis)), null);
        this.f254094b.f254213a = true;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            a3.f254075d.a().d("fg");
            ((r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
            h1 h1Var = p1.f254161d;
            h1Var.a().k(false);
            if (h1Var.a().f254165c) {
                h1Var.a().m(false);
            }
            if (au0.t0.f9252a.b()) {
                ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.NetSceneTracker");
                ((rd5.t0) rd5.t0.f344539d).k(au0.o0.f9230d, 60000L, "MicroMsg.NetSceneTracker");
            }
            k4.f231100a.a();
        }
        if (com.tencent.mm.sdk.platformtools.a3.s()) {
            t0 t0Var = this.f254094b;
            t0Var.f254214b = 0;
            t0Var.i().collectAppExpStat(true);
            q3.f254185t.h();
            q3.f254184s.h();
            this.f254094b.f254217e = 0L;
        }
        t0 t0Var2 = this.f254094b;
        t0Var2.f254220h = jCurrentTimeMillis;
        long j16 = t0Var2.f254219g;
        if (1 <= j16 && j16 < jCurrentTimeMillis) {
            long j17 = jCurrentTimeMillis - j16;
            t0Var2.i().collectBgMs(j17);
            this.f254094b.i().setAccBgMs(this.f254094b.i().getAccBgMs() + j17);
            StringBuilder sb6 = new StringBuilder("acc bgMin: ");
            long accBgMs = this.f254094b.i().getAccBgMs();
            long j18 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            sb6.append(accBgMs / j18);
            sb6.append(", last=");
            t0 t0Var3 = this.f254094b;
            sb6.append(t0.g(t0Var3, t0Var3.f254219g));
            sb6.append(", delta=");
            sb6.append(j17 / j18);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", sb6.toString(), null);
        }
        t0 t0Var4 = this.f254094b;
        t0Var4.f254219g = 0L;
        t0Var4.b(false);
    }
}
