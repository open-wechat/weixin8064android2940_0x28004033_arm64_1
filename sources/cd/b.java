package cd;

import com.tencent.mm.plugin.appbrand.networking.o;
import di5.p;
import e65.e;

/* loaded from: classes8.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f22926a;

    public b(p pVar) {
        this.f22926a = pVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        boolean z16 = obj instanceof com.tencent.mm.plugin.appbrand.networking.p;
        p pVar = this.f22926a;
        if (z16) {
            pVar.invoke(Boolean.FALSE, obj);
        } else if (obj instanceof Throwable) {
            pVar.invoke(Boolean.FALSE, new com.tencent.mm.plugin.appbrand.networking.p(o.SEND, 0, ((Throwable) obj).getMessage(), null));
        } else {
            pVar.invoke(Boolean.FALSE, new com.tencent.mm.plugin.appbrand.networking.p(o.SEND, 0, obj != null ? obj.toString() : null, null));
        }
    }
}
