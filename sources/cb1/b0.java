package cb1;

import com.tencent.mm.plugin.appbrand.k6;
import java.util.Map;

/* loaded from: classes8.dex */
public final class b0 implements f {

    /* renamed from: d, reason: collision with root package name */
    public final k6 f21502d;

    /* renamed from: e, reason: collision with root package name */
    public final f f21503e;

    /* renamed from: f, reason: collision with root package name */
    public final r11.f f21504f;

    public b0(k6 runtime, f hostCapsuleBarBlinkHelper) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(hostCapsuleBarBlinkHelper, "hostCapsuleBarBlinkHelper");
        this.f21502d = runtime;
        this.f21503e = hostCapsuleBarBlinkHelper;
        a0 a0Var = new a0(this);
        String str = runtime.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        a0Var.invoke(kVar);
        runtime.M.a(kVar);
        this.f21504f = kVar;
    }

    @Override // cb1.f
    public w0 a(d dVar, e eVar, String str) {
        return this.f21503e.a(dVar, eVar, str);
    }

    @Override // cb1.f
    public int d() {
        return this.f21503e.d();
    }

    @Override // cb1.f
    public void g(String str) {
        this.f21503e.g(str);
    }

    @Override // cb1.f
    public w0 h(Map map, e eVar, String str) {
        return this.f21503e.h(map, eVar, str);
    }

    @Override // cb1.f
    public w0 i(d dVar) {
        w0 w0VarA = this.f21503e.a(dVar, e.HIGH, "embed_wxa_blink_handler");
        kotlin.jvm.internal.o.f(w0VarA, "blinkCapsuleBar(...)");
        return w0VarA;
    }

    @Override // cb1.f
    public int k() {
        return this.f21503e.k();
    }
}
