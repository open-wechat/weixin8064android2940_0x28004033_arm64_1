package xm2;

import wq4.cf2;

/* loaded from: classes2.dex */
public final class m4 {

    /* renamed from: a, reason: collision with root package name */
    public final cf2 f425055a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.k1 f425056b;

    public m4(cf2 cf2Var, com.tencent.mm.pluginsdk.ui.k1 scaleType) {
        kotlin.jvm.internal.o.g(scaleType, "scaleType");
        this.f425055a = cf2Var;
        this.f425056b = scaleType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m4)) {
            return false;
        }
        m4 m4Var = (m4) obj;
        return kotlin.jvm.internal.o.b(this.f425055a, m4Var.f425055a) && this.f425056b == m4Var.f425056b;
    }

    public int hashCode() {
        cf2 cf2Var = this.f425055a;
        return ((cf2Var == null ? 0 : cf2Var.hashCode()) * 31) + this.f425056b.hashCode();
    }

    public String toString() {
        return "FinderObjectScalingInfoWrapper(scalingInfo=" + this.f425055a + ", scaleType=" + this.f425056b + ')';
    }
}
