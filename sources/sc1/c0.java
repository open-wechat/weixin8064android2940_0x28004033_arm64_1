package sc1;

import com.tencent.mm.sdk.platformtools.m2;
import h21.k4;
import rd5.t0;
import rd5.u0;

/* loaded from: classes3.dex */
public final class c0 implements k4 {

    /* renamed from: a */
    public final /* synthetic */ di5.a f354673a;

    public c0(di5.a aVar) {
        this.f354673a = aVar;
    }

    @Override // h21.k4
    public final void a() {
        m2.j("MicroMsg.WxaAppGetUserAuthorizeScopeListWithAttrs", "doFetch, batch sync done", null);
        u0 u0Var = t0.f344539d;
        final di5.a aVar = this.f354673a;
        ((t0) u0Var).p(new Runnable(aVar) { // from class: sc1.d0

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f354674d;

            {
                kotlin.jvm.internal.o.g(aVar, "function");
                this.f354674d = aVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f354674d.invoke();
            }
        });
    }
}
