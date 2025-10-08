package l43;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a */
    public final Context f295709a;

    /* renamed from: b */
    public final ConcurrentHashMap f295710b;

    public p(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f295709a = context;
        this.f295710b = new ConcurrentHashMap();
    }

    public final j a(Class apiClass) {
        kotlin.jvm.internal.o.g(apiClass, "apiClass");
        Object obj = this.f295710b.get(apiClass.getName());
        if (obj == null) {
            m2.s("LayerApiCenter", "layerApi not found: ".concat(apiClass.getSimpleName()), null);
        }
        if (obj instanceof j) {
            return (j) obj;
        }
        return null;
    }

    public final d05.c b(Class apiClass) {
        kotlin.jvm.internal.o.g(apiClass, "apiClass");
        Context context = this.f295709a;
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        d05.c cVarD = zVar.a((AppCompatActivity) context).d(apiClass);
        if (cVarD == null) {
            m2.s("LayerApiCenter", "pageApi not found: ".concat(apiClass.getSimpleName()), null);
        }
        if (cVarD == null) {
            return null;
        }
        return cVarD;
    }

    public final d05.c c(ki5.d apiKClass) {
        kotlin.jvm.internal.o.g(apiKClass, "apiKClass");
        m2.s("LayerApiCenter", "pageApi not found: " + apiKClass.g(), null);
        return b(ci5.a.b(apiKClass));
    }

    public final void d(Class api, Object impl) {
        kotlin.jvm.internal.o.g(api, "api");
        kotlin.jvm.internal.o.g(impl, "impl");
        this.f295710b.put(api.getName(), impl);
    }
}
