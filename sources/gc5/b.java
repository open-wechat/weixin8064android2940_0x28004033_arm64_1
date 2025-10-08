package gc5;

import com.tencent.mm.plugin.scanner.model.t2;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f237280a;

    /* renamed from: b, reason: collision with root package name */
    public final int f237281b;

    /* renamed from: c, reason: collision with root package name */
    public final t2 f237282c;

    /* renamed from: d, reason: collision with root package name */
    public final hc5.b f237283d;

    public b(long j16, int i16, t2 sessionInfo, hc5.b decodeCallBack) {
        kotlin.jvm.internal.o.g(sessionInfo, "sessionInfo");
        kotlin.jvm.internal.o.g(decodeCallBack, "decodeCallBack");
        this.f237280a = j16;
        this.f237281b = i16;
        this.f237282c = sessionInfo;
        this.f237283d = decodeCallBack;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f237280a == bVar.f237280a && this.f237281b == bVar.f237281b && kotlin.jvm.internal.o.b(this.f237282c, bVar.f237282c) && kotlin.jvm.internal.o.b(this.f237283d, bVar.f237283d);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f237280a) * 31) + Integer.hashCode(this.f237281b)) * 31) + this.f237282c.hashCode()) * 31) + this.f237283d.hashCode();
    }

    public String toString() {
        return "SessionInfoWrapper(session=" + this.f237280a + ", tabType=" + this.f237281b + ", sessionInfo=" + this.f237282c + ", decodeCallBack=" + this.f237283d + ')';
    }
}
