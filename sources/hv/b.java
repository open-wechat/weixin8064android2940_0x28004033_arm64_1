package hv;

import java.util.Collection;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Collection f265257a;

    /* renamed from: b, reason: collision with root package name */
    public final Collection f265258b;

    public b(Collection mbJsApiSet, Collection appBrandJsApi) {
        o.g(mbJsApiSet, "mbJsApiSet");
        o.g(appBrandJsApi, "appBrandJsApi");
        this.f265257a = mbJsApiSet;
        this.f265258b = appBrandJsApi;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f265257a, bVar.f265257a) && o.b(this.f265258b, bVar.f265258b);
    }

    public int hashCode() {
        return (this.f265257a.hashCode() * 31) + this.f265258b.hashCode();
    }

    public String toString() {
        return "MagicBrandServiceJsApiGroup(mbJsApiSet=" + this.f265257a + ", appBrandJsApi=" + this.f265258b + ')';
    }
}
