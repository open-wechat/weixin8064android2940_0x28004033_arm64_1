package bj;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import p23.r0;

/* loaded from: classes8.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f16394a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static p f16395b;

    public final void a() {
        m2.j("MagicPlayableMgr", "releasePlayableService", null);
        p pVar = f16395b;
        if (pVar != null) {
            m2.j("MicroMsg.AppBrand.MagicPlayableService", "cleanup", null);
            pVar.f16414g = null;
            v.V(new o(pVar));
            pVar.f16413f = null;
            pVar.f16412e = null;
            b43.q qVar = pVar.f16416i;
            if (qVar != null) {
                qVar.b();
            }
            e0 e0Var = pVar.f16411d;
            if (e0Var == null) {
                kotlin.jvm.internal.o.o("magicBrush");
                throw null;
            }
            ((r0) e0Var).n();
            k.f16403a.a().d();
        }
        f16395b = null;
    }
}
