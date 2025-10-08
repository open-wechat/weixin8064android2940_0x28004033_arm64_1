package w21;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public b f388635a;

    /* renamed from: b, reason: collision with root package name */
    public Map f388636b;

    public f(boolean z16) {
        if (z16) {
            this.f388635a = new b();
            this.f388636b = new HashMap();
        }
    }

    public String toString() {
        return "UPnPMessage{headers=" + this.f388635a + ", bodes=" + this.f388636b + '}';
    }
}
