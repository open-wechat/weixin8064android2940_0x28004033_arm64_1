package gl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes11.dex */
public final class h2 extends j2 {
    public h2() {
        super(40);
    }

    @Override // gl0.j2
    public boolean a() {
        return j2.f254112b.a() && nl.k.j(nl.k.N, null, 1, null);
    }

    @Override // gl0.j2
    public t2 b() {
        long jCurrentTimeMillis = (System.currentTimeMillis() - t0.f254212k.f254219g) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingPeriodically, postMin=" + jCurrentTimeMillis, null);
        if (!a()) {
            return null;
        }
        if (jCurrentTimeMillis < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: postMin<0", null);
            return null;
        }
        boolean zA = j2.f254115e.a();
        int i16 = this.f254121a;
        if (zA) {
            w1 w1Var = a3.f254075d;
            long jF = w1Var.a().f();
            if (0 <= jF && jF <= jCurrentTimeMillis) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingPeriodically: deepBg", null);
                return a3.b(w1Var.a(), i16 + 3);
            }
        }
        if (j2.f254114d.a()) {
            w1 w1Var2 = a3.f254075d;
            long jE = w1Var2.a().e();
            if (1 <= jE && jE <= jCurrentTimeMillis) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingPeriodically: bg", null);
                return a3.b(w1Var2.a(), i16 + 2);
            }
        }
        if (j2.f254117g.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingPeriodically: appStandby", null);
            return a3.b(a3.f254075d.a(), i16 + 5);
        }
        if (j2.f254118h.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingPeriodically: sysDoze", null);
            return a3.b(a3.f254075d.a(), i16 + 6);
        }
        if (j2.f254119i.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingPeriodically: battRestrict", null);
            return a3.b(a3.f254075d.a(), i16 + 7);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: recycle-nothing", null);
        StringBuilder sb6 = new StringBuilder("tryNextLoop: curr=");
        w1 w1Var3 = a3.f254075d;
        sb6.append(w1Var3.a().f254081b);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", sb6.toString(), null);
        a3 a3VarA = w1Var3.a();
        a3VarA.getClass();
        if (j2.f254112b.a()) {
            ((rd5.t0) rd5.t0.f344539d).g(new x2(a3VarA, false));
        }
        return null;
    }
}
