package ji;

import java.io.File;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class e extends r {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(com.tencent.matrix.resource.watcher.f watcher) {
        super(watcher);
        kotlin.jvm.internal.o.g(watcher, "watcher");
    }

    @Override // ji.r
    public void f(ai.a result, String activityName, String key, int i16, File file) throws JSONException {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(activityName, "activityName");
        kotlin.jvm.internal.o.g(key, "key");
        di.b bVar = di.b.MANUAL_DUMP;
        String string = result.toString();
        String strValueOf = String.valueOf(result.f3579g);
        kotlin.jvm.internal.o.d(file);
        e(0, bVar, activityName, key, string, strValueOf, 0, file.getAbsolutePath());
        vi.j.c("Matrix.LeakProcessor.ManualDumpLazy", "leak found: " + result, new Object[0]);
    }
}
