package coil.memory;

import androidx.lifecycle.o;
import kotlin.Metadata;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcoil/memory/BaseRequestDelegate;", "Lcoil/memory/RequestDelegate;", "Landroidx/lifecycle/o;", "lifecycle", "Lkotlinx/coroutines/q2;", "job", "<init>", "(Landroidx/lifecycle/o;Lkotlinx/coroutines/q2;)V", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes12.dex */
public final class BaseRequestDelegate extends RequestDelegate {

    /* renamed from: d, reason: collision with root package name */
    public final o f25602d;

    /* renamed from: e, reason: collision with root package name */
    public final q2 f25603e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRequestDelegate(o lifecycle, q2 job) {
        super(null);
        kotlin.jvm.internal.o.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.o.g(job, "job");
        this.f25602d = lifecycle;
        this.f25603e = job;
    }

    @Override // coil.memory.RequestDelegate
    public void a() {
        this.f25602d.c(this);
    }

    @Override // coil.memory.RequestDelegate
    public void b() {
        o2.a(this.f25603e, null, 1, null);
    }
}
