package ms0;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f306491a;

    /* renamed from: b, reason: collision with root package name */
    public final List f306492b;

    public i(String tmplId, List exposeMusic) {
        o.g(tmplId, "tmplId");
        o.g(exposeMusic, "exposeMusic");
        this.f306491a = tmplId;
        this.f306492b = exposeMusic;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return o.b(this.f306491a, iVar.f306491a) && o.b(this.f306492b, iVar.f306492b);
    }

    public int hashCode() {
        return (this.f306491a.hashCode() * 31) + this.f306492b.hashCode();
    }

    public String toString() {
        return "TemplateMusicExpose(tmplId=" + this.f306491a + ", exposeMusic=" + this.f306492b + ')';
    }
}
