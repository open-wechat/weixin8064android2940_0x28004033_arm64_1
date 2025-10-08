package j2;

import android.view.KeyEvent;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final KeyEvent f276117a;

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return o.b(this.f276117a, ((b) obj).f276117a);
        }
        return false;
    }

    public int hashCode() {
        return this.f276117a.hashCode();
    }

    public String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f276117a + ')';
    }
}
