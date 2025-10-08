package hr4;

/* loaded from: classes11.dex */
public class i0 extends j0 {
    public i0(j0 j0Var) {
        super(j0Var);
    }

    @Override // hr4.j0
    public void j(int i16) {
        this.f264575m = System.currentTimeMillis();
        j jVarC = j.c(this.f264569d);
        this.f264578p = jVarC;
        jVarC.a();
        j jVar = this.f264578p;
        long j16 = jVar.f264593a;
        String str = jVar.f264594b;
        k kVar = jVar.f264596d;
        this.f264577o = new j(j16, str, new k(kVar.f264602a, kVar.f264603b), jVar.f264595c);
        o0.a(4, "MicroMsg.recovery.signalHandlerFallback", "#begin");
        this.f264597r = i16;
        long j17 = this.f264599t;
        if (j17 > 0) {
            this.f264600u = this.f264575m - j17;
        }
        long j18 = this.f264600u;
        if (j18 <= 0) {
            j18 = this.f264575m - this.f264578p.f264593a;
        }
        o0.a(4, "MicroMsg.recovery.signalHandlerFallback", "recovery interval = " + j18);
        if (j18 < this.f264579q.f264563d) {
            o0.a(4, "MicroMsg.recovery.signalHandlerFallback", "within interval, inc");
        } else {
            o0.a(4, "MicroMsg.recovery.signalHandlerFallback", "over signal interval, clear point");
            b();
        }
        e();
        int i17 = this.f264577o.f264596d.f264602a;
        o0.a(4, "MicroMsg.recovery.signalHandlerFallback", "recovery crashCount = " + i17);
        if (i17 < this.f264579q.f264560a) {
            i(true);
            return;
        }
        if (!f()) {
            o0.a(5, "MicroMsg.recovery.signalHandlerFallback", "launch recovery fail");
            i(true);
            return;
        }
        if (i17 < this.f264579q.f264561b) {
            g(1);
        } else {
            g(2);
            a();
        }
        i(true);
        h();
    }
}
