package ta0;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import vj.x6;

/* loaded from: classes11.dex */
public final class k implements x6 {

    /* renamed from: a, reason: collision with root package name */
    public final vj.q f362774a;

    /* renamed from: b, reason: collision with root package name */
    public final String f362775b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f362776c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f362777d;

    /* renamed from: e, reason: collision with root package name */
    public l f362778e;

    public k(vj.q config, String tag, di5.a doReleaseCallback) {
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(doReleaseCallback, "doReleaseCallback");
        this.f362774a = config;
        this.f362775b = tag;
        this.f362776c = doReleaseCallback;
        this.f362777d = true;
        e eVar = new e(this);
        b bVar = new b(this);
        ProcessDeepBackgroundOwner.INSTANCE.addLifecycleCallback(eVar);
        ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(bVar);
    }

    @Override // vj.x6
    public boolean a() {
        return this.f362777d;
    }

    @Override // vj.x6
    public void b() {
        m2.j(d(), "markActive", null);
        ah0.v.V(new f(this));
    }

    @Override // vj.x6
    public void c() {
        m2.j(d(), "markInactive", null);
        ah0.v.V(new g(this));
    }

    public final String d() {
        return "MicroMsg.DelayReleaseTask:" + this.f362775b + ':' + hashCode();
    }
}
