package os2;

import com.tencent.mm.plugin.fts.ui.widget.s0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class f extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final s0 f322123b;

    public f(s0 proxy) {
        o.g(proxy, "proxy");
        this.f322123b = proxy;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && o.b(this.f322123b, ((f) obj).f322123b);
    }

    public int hashCode() {
        return this.f322123b.hashCode();
    }

    public String toString() {
        return "VoiceSearchRequiredAction(proxy=" + this.f322123b + ')';
    }
}
