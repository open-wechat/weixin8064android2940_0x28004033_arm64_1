package x64;

import b74.r;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final r f421140a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f421141b;

    public c(r rVar, Object obj) {
        this.f421140a = rVar;
        this.f421141b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f421140a, cVar.f421140a) && o.b(this.f421141b, cVar.f421141b);
    }

    public int hashCode() {
        r rVar = this.f421140a;
        int iHashCode = (rVar == null ? 0 : rVar.hashCode()) * 31;
        Object obj = this.f421141b;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "FlutterThumbPlayerPluginParams(reporter=" + this.f421140a + ", requestFocusScene=" + this.f421141b + ')';
    }
}
