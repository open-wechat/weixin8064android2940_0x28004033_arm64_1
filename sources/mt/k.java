package mt;

import ah0.v;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import vj.q;
import vj.x6;

/* loaded from: classes11.dex */
public final class k implements x6 {

    /* renamed from: a, reason: collision with root package name */
    public final q f306546a;

    /* renamed from: b, reason: collision with root package name */
    public final String f306547b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f306548c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f306549d;

    /* renamed from: e, reason: collision with root package name */
    public l f306550e;

    public k(q config, String tag, di5.a doReleaseCallback) {
        o.g(config, "config");
        o.g(tag, "tag");
        o.g(doReleaseCallback, "doReleaseCallback");
        this.f306546a = config;
        this.f306547b = tag;
        this.f306548c = doReleaseCallback;
        this.f306549d = true;
        e eVar = new e(this);
        b bVar = new b(this);
        ProcessDeepBackgroundOwner.INSTANCE.addLifecycleCallback(eVar);
        ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(bVar);
    }

    @Override // vj.x6
    public boolean a() {
        return this.f306549d;
    }

    @Override // vj.x6
    public void b() {
        m2.j(d(), "markActive", null);
        v.V(new f(this));
    }

    @Override // vj.x6
    public void c() {
        m2.j(d(), "markInactive", null);
        v.V(new g(this));
    }

    public final String d() {
        return "MicroMsg.DelayReleaseTask:" + this.f306547b + ':' + hashCode();
    }
}
