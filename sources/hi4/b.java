package hi4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements gi4.h {

    /* renamed from: a, reason: collision with root package name */
    public final String f261982a;

    /* renamed from: b, reason: collision with root package name */
    public final String f261983b;

    /* renamed from: c, reason: collision with root package name */
    public final int f261984c;

    public b(String sessionId, String exposeInfo, int i16) {
        o.g(sessionId, "sessionId");
        o.g(exposeInfo, "exposeInfo");
        this.f261982a = sessionId;
        this.f261983b = exposeInfo;
        this.f261984c = i16;
    }

    @Override // gi4.h
    public void a() {
        ql3.f.INSTANCE.kvStat(22369, this.f261982a + ',' + r0.b(this.f261983b, ProtocolPackage.ServerEncoding) + ',' + this.f261984c);
    }

    @Override // gi4.h
    public gi4.h b(gi4.h item) {
        o.g(item, "item");
        b bVar = item instanceof b ? (b) item : null;
        if (bVar == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("22369 merge ");
        String str = this.f261983b;
        sb6.append(str);
        sb6.append(" with ");
        String str2 = bVar.f261983b;
        sb6.append(str2);
        m2.j("FTSReportItem22369", sb6.toString(), null);
        String exposeInfo = str + ';' + str2;
        String sessionId = this.f261982a;
        o.g(sessionId, "sessionId");
        o.g(exposeInfo, "exposeInfo");
        return new b(sessionId, exposeInfo, this.f261984c);
    }

    @Override // gi4.h
    public String c() {
        return "22369-" + this.f261982a + '-' + this.f261983b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f261982a, bVar.f261982a) && o.b(this.f261983b, bVar.f261983b) && this.f261984c == bVar.f261984c;
    }

    public int hashCode() {
        return (((this.f261982a.hashCode() * 31) + this.f261983b.hashCode()) * 31) + Integer.hashCode(this.f261984c);
    }

    public String toString() {
        return "FTSReportItem22369(sessionId=" + this.f261982a + ", exposeInfo=" + this.f261983b + ", h5Version=" + this.f261984c + ')';
    }
}
