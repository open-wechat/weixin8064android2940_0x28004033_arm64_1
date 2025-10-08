package of5;

import com.tencent.shadow.dynamic.host.DynamicPluginManager;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes14.dex */
public final class k extends vh5.l implements di5.p {
    public k(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k kVar = new k((Continuation) obj2);
        f0 f0Var = f0.f319900a;
        kVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s.f319413b.g().info("exit");
        s.f319422k = t.f319424d;
        DynamicPluginManager dynamicPluginManager = s.f319419h;
        if (dynamicPluginManager != null) {
            dynamicPluginManager.exit();
        }
        ((LinkedHashMap) s.f319423l).clear();
        s.f319419h = null;
        return f0.f319900a;
    }
}
