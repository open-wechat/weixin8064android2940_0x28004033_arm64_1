package pk0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import p23.r0;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f327924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(c0 c0Var) {
        super(0);
        this.f327924d = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c0 c0Var = this.f327924d;
        c0Var.P();
        qk0.a aVar = c0Var.f327862x;
        c0Var.A = aVar.f337751e;
        if (((wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class))).fa(aVar.f337747a)) {
            wk0.i iVar = (wk0.i) bv4.n0.c(wk0.i.class);
            j23.e0 e0Var = c0Var.f327887g;
            kotlin.jvm.internal.o.d(e0Var);
            wk0.m mVar = (wk0.m) iVar;
            mVar.getClass();
            String instanceName = ((r0) e0Var).f323881b;
            kotlin.jvm.internal.o.g(instanceName, "instanceName");
            m2.j("MagicSclStartupCoverService", "setDelegate instanceName:".concat(instanceName), null);
            ConcurrentHashMap concurrentHashMap = mVar.f392729f;
            if (concurrentHashMap != null) {
                concurrentHashMap.put(instanceName, c0Var);
            }
        }
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(y0.a(kotlinx.coroutines.internal.b0.f293133a), null, null, new m(c0Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
