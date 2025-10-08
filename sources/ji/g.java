package ji;

import android.content.Context;
import java.io.File;

/* loaded from: classes11.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.matrix.resource.watcher.f f280115d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.tencent.matrix.resource.watcher.f fVar) {
        super(0);
        this.f280115d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            Context context = this.f280115d.f436675d;
            kotlin.jvm.internal.o.f(context, "watcher.context");
            File file = new File(context.getCacheDir(), "matrix_res_process_retry");
            if (!file.isDirectory()) {
                l.a(file);
                file.mkdirs();
            }
            return new z(file);
        } catch (Throwable th6) {
            vi.j.d("Matrix.LeakProcessor.NativeForkAnalyze", th6, "Failed to initialize retry repository", new Object[0]);
            return null;
        }
    }
}
