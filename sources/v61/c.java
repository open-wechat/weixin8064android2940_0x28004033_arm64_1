package v61;

import com.tencent.mm.plugin.appbrand.jsapi.f0;
import java.util.Arrays;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lv61/c;", "Lcom/tencent/mm/plugin/appbrand/jsapi/f0;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class c implements f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f379233f = oh5.h.a(a.f379226d);

    /* renamed from: d, reason: collision with root package name */
    public final boolean f379234d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f379235e;

    public c(boolean z16, String[] types) {
        kotlin.jvm.internal.o.g(types, "types");
        this.f379234d = z16;
        this.f379235e = types;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f379234d == cVar.f379234d && kotlin.jvm.internal.o.b(this.f379235e, cVar.f379235e);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f379234d) * 31) + Arrays.hashCode(this.f379235e);
    }

    public String toString() {
        return "AcquireWebviewDomConfig(enabled=" + this.f379234d + ", types=" + Arrays.toString(this.f379235e) + ')';
    }

    public c() {
        this(false, new String[0]);
    }
}
