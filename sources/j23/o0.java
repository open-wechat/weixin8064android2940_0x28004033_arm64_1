package j23;

import java.util.Collection;

/* loaded from: classes5.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final Collection f276239a;

    /* renamed from: b, reason: collision with root package name */
    public final Collection f276240b;

    public o0(Collection mbJsApiSet, Collection appBrandJsApi) {
        kotlin.jvm.internal.o.g(mbJsApiSet, "mbJsApiSet");
        kotlin.jvm.internal.o.g(appBrandJsApi, "appBrandJsApi");
        this.f276239a = mbJsApiSet;
        this.f276240b = appBrandJsApi;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.o.b(this.f276239a, o0Var.f276239a) && kotlin.jvm.internal.o.b(this.f276240b, o0Var.f276240b);
    }

    public int hashCode() {
        return (this.f276239a.hashCode() * 31) + this.f276240b.hashCode();
    }

    public String toString() {
        return "MagicBushJsApiGroup(mbJsApiSet=" + this.f276239a + ", appBrandJsApi=" + this.f276240b + ')';
    }
}
