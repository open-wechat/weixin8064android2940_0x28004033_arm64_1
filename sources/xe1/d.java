package xe1;

import ph5.z;

/* loaded from: classes6.dex */
public final class d extends nf.a {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f422840d = {"video", "liveplayer", "livepusher"};

    @Override // nf.a
    public boolean a(String str, ze.f invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        if (!z.E(f422840d, str)) {
            return true;
        }
        n nVar = n.f422849a;
        return !n.f422861m || invokeContext.i();
    }
}
