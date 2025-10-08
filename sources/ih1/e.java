package ih1;

import com.tencent.wechat.aff.affroam.w;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class e {

    /* renamed from: a */
    public final g f270029a;

    /* renamed from: b */
    public final w f270030b;

    /* renamed from: c */
    public final int f270031c;

    public e(g unifyType, w affType, int i16) {
        o.g(unifyType, "unifyType");
        o.g(affType, "affType");
        this.f270029a = unifyType;
        this.f270030b = affType;
        this.f270031c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f270029a == eVar.f270029a && this.f270030b == eVar.f270030b && this.f270031c == eVar.f270031c;
    }

    public int hashCode() {
        return (((this.f270029a.hashCode() * 31) + this.f270030b.hashCode()) * 31) + Integer.hashCode(this.f270031c);
    }

    public String toString() {
        return "MappingType(unifyType=" + this.f270029a + ", affType=" + this.f270030b + ", productType=" + this.f270031c + ')';
    }
}
