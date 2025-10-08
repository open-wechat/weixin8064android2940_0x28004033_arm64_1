package coil.memory;

import androidx.lifecycle.x;
import k6.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import t6.b0;
import z6.d;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcoil/memory/ViewTargetRequestDelegate;", "Lcoil/memory/RequestDelegate;", "Lk6/j;", "imageLoader", "Lv6/j;", "request", "Lt6/b0;", "targetDelegate", "Lkotlinx/coroutines/q2;", "job", "<init>", "(Lk6/j;Lv6/j;Lt6/b0;Lkotlinx/coroutines/q2;)V", "coil-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes12.dex */
public final class ViewTargetRequestDelegate extends RequestDelegate {

    /* renamed from: d, reason: collision with root package name */
    public final j f25609d;

    /* renamed from: e, reason: collision with root package name */
    public final v6.j f25610e;

    /* renamed from: f, reason: collision with root package name */
    public final b0 f25611f;

    /* renamed from: g, reason: collision with root package name */
    public final q2 f25612g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTargetRequestDelegate(j imageLoader, v6.j request, b0 targetDelegate, q2 job) {
        super(null);
        o.g(imageLoader, "imageLoader");
        o.g(request, "request");
        o.g(targetDelegate, "targetDelegate");
        o.g(job, "job");
        this.f25609d = imageLoader;
        this.f25610e = request;
        this.f25611f = targetDelegate;
        this.f25612g = job;
    }

    @Override // coil.memory.RequestDelegate
    public void b() {
        o2.a(this.f25612g, null, 1, null);
        b0 b0Var = this.f25611f;
        b0Var.a();
        d.d(b0Var, null);
        v6.j jVar = this.f25610e;
        x6.b bVar = jVar.f379182c;
        if (bVar instanceof x) {
            jVar.f379192m.c((x) bVar);
        }
        jVar.f379192m.c(this);
    }
}
