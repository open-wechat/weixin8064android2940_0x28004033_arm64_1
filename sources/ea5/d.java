package ea5;

import android.content.Context;
import android.content.ContextWrapper;
import com.tencent.mm.weapp_core.CellularNetworkHandler;
import defpackage.h;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: b */
    public static volatile boolean f220041b;

    /* renamed from: e */
    public static CellularNetworkHandler f220044e;

    /* renamed from: a */
    public static final d f220040a = new d();

    /* renamed from: c */
    public static final Object f220042c = new Object();

    /* renamed from: d */
    public static final fa5.a f220043d = new fa5.a();

    public static final void a(Context context, a libraryLoader) {
        o.g(context, "context");
        o.g(libraryLoader, "libraryLoader");
        if (f220041b) {
            return;
        }
        synchronized (f220042c) {
            if (f220041b) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            o.f(applicationContext, "getApplicationContext(...)");
            Context context2 = h.f257181a;
            if (!(context2 == null || context2 == applicationContext || ((ContextWrapper) context2).getBaseContext() == applicationContext)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            h.f257181a = new ContextWrapper(applicationContext);
            libraryLoader.a("weapp_core");
            f220040a.b();
            f220041b = true;
        }
    }

    public final void b() {
        f220044e = new b();
        fa5.a aVar = f220043d;
        c cVar = new c();
        aVar.getClass();
        synchronized (aVar.f227647d) {
            if (!aVar.f227645b.contains(cVar)) {
                aVar.f227645b.add(cVar);
            }
        }
    }
}
