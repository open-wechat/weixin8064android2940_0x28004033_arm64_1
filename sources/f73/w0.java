package f73;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes14.dex */
public final class w0 implements a {

    /* renamed from: a */
    public final /* synthetic */ a1 f226572a;

    public w0(a1 a1Var) {
        this.f226572a = a1Var;
    }

    @Override // f73.a
    public void a(int i16, int i17) {
        a1 a1Var = this.f226572a;
        a1.a(a1Var, i16).f226461c = kc.a();
        a1.a(a1Var, i16).f226462d = i17;
        long j16 = a1.a(a1Var, i16).f226461c - a1.a(a1Var, i16).f226460b;
        StringBuilder sb6 = new StringBuilder("onCgiEnd tabType:");
        sb6.append(i16);
        sb6.append(" time:");
        sb6.append(j16);
        sb6.append(" size:");
        DataBuffer dataBuffer = a1Var.f226348c;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        sb6.append(dataBuffer.size());
        sb6.append(" remainSize:");
        sb6.append(i17);
        m2.j("FinderStreamVideoLoadStrategyMonitor", sb6.toString(), null);
    }

    @Override // f73.a
    public void b(int i16) {
        StringBuilder sb6 = new StringBuilder("onCgiStart tabType:");
        sb6.append(i16);
        sb6.append(" size:");
        a1 a1Var = this.f226572a;
        DataBuffer dataBuffer = a1Var.f226348c;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o(oa.b.SOURCE);
            throw null;
        }
        sb6.append(dataBuffer.size());
        m2.j("FinderStreamVideoLoadStrategyMonitor", sb6.toString(), null);
        a1.a(a1Var, i16).f226460b = kc.a();
    }
}
