package qh;

import android.os.Handler;
import com.tencent.matrix.lifecycle.IBackgroundStatefulOwner;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f336937a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f336938b;

    /* renamed from: c, reason: collision with root package name */
    public final long f336939c;

    /* renamed from: d, reason: collision with root package name */
    public final IBackgroundStatefulOwner f336940d;

    /* renamed from: e, reason: collision with root package name */
    public final h[] f336941e;

    public e(long j16, IBackgroundStatefulOwner bgStatefulOwner, h[] configs) {
        kotlin.jvm.internal.o.g(bgStatefulOwner, "bgStatefulOwner");
        kotlin.jvm.internal.o.g(configs, "configs");
        this.f336939c = j16;
        this.f336940d = bgStatefulOwner;
        this.f336941e = configs;
        this.f336937a = new c(this);
        this.f336938b = vi.g.a();
    }
}
