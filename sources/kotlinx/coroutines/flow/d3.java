package kotlinx.coroutines.flow;

import com.tencent.wcdb.core.Database;

/* loaded from: classes12.dex */
public final class d3 implements v2 {

    /* renamed from: b, reason: collision with root package name */
    public final long f292882b;

    /* renamed from: c, reason: collision with root package name */
    public final long f292883c;

    public d3(long j16, long j17) {
        this.f292882b = j16;
        this.f292883c = j17;
        if (!(j16 >= 0)) {
            throw new IllegalArgumentException(("stopTimeout(" + j16 + " ms) cannot be negative").toString());
        }
        if (j17 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j17 + " ms) cannot be negative").toString());
    }

    @Override // kotlinx.coroutines.flow.v2
    public j a(e3 e3Var) {
        b3 b3Var = new b3(this, null);
        int i16 = j1.f292947a;
        return l.h(new t0(new al5.t(b3Var, e3Var, th5.m.f364638d, -2, zk5.u.SUSPEND), new c3(null)));
    }

    public boolean equals(Object obj) {
        if (obj instanceof d3) {
            d3 d3Var = (d3) obj;
            if (this.f292882b == d3Var.f292882b && this.f292883c == d3Var.f292883c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Long.hashCode(this.f292882b) * 31) + Long.hashCode(this.f292883c);
    }

    public String toString() {
        qh5.e eVar = new qh5.e(2);
        long j16 = this.f292882b;
        if (j16 > 0) {
            eVar.add("stopTimeout=" + j16 + "ms");
        }
        long j17 = this.f292883c;
        if (j17 < Database.DictDefaultMatchValue) {
            eVar.add("replayExpiration=" + j17 + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + ph5.n0.e0(ph5.b0.a(eVar), null, null, null, 0, null, null, 63, null) + ')';
    }
}
