package ji;

import ai.w0;
import android.content.Context;
import android.content.Intent;
import com.tencent.matrix.resource.CanaryWorkerService;
import com.tencent.matrix.resource.MatrixJobIntentService;

/* loaded from: classes11.dex */
public class b implements ei.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f280104a;

    public b(c cVar) {
        this.f280104a = cVar;
    }

    public void a(w0 w0Var) {
        Context context = this.f280104a.f280109a.f436675d;
        int i16 = CanaryWorkerService.f34338n;
        Intent intent = new Intent(context, (Class<?>) CanaryWorkerService.class);
        intent.setAction("com.tencent.matrix.resource.worker.action.SHRINK_HPROF");
        intent.putExtra("com.tencent.matrix.resource.worker.param.HEAPDUMP", w0Var);
        MatrixJobIntentService.a(context, CanaryWorkerService.class, -84148995, intent);
    }
}
