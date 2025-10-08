package bd0;

import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.util.GeneratedPluginRegister;
import java.util.List;

/* loaded from: classes12.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f14277d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(p1 p1Var) {
        super(1);
        this.f14277d = p1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z0 it = (z0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        List list = this.f14277d.f14377c;
        FlutterEngine flutterEngine = it.f14454b;
        if (list != null) {
            flutterEngine.getPlugins().add(ph5.n0.V0(list));
        }
        GeneratedPluginRegister.registerGeneratedPlugins(flutterEngine);
        return oh5.f0.f319900a;
    }
}
