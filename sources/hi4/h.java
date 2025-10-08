package hi4;

import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f262030a;

    /* renamed from: b, reason: collision with root package name */
    public final String f262031b;

    /* renamed from: c, reason: collision with root package name */
    public final int f262032c;

    public h(int i16, String title, int i17) {
        o.g(title, "title");
        this.f262030a = i16;
        this.f262031b = title;
        this.f262032c = i17;
    }

    public final String a() {
        return this.f262030a + '|' + this.f262032c + '|' + r0.b(this.f262031b, ProtocolPackage.ServerEncoding);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f262030a == hVar.f262030a && o.b(this.f262031b, hVar.f262031b) && this.f262032c == hVar.f262032c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f262030a) * 31) + this.f262031b.hashCode()) * 31) + Integer.hashCode(this.f262032c);
    }

    public String toString() {
        return "FTSTeachReportItemInfo(pos=" + this.f262030a + ", title=" + this.f262031b + ", type=" + this.f262032c + ')';
    }
}
