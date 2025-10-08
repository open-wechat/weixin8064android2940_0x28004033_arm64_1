package ji;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.tencent.matrix.resource.MemoryUtil;
import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import com.tencent.matrix.resource.processor.NativeLazyForkAnalyzeProcessor$receiver$2$1;
import java.io.File;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class r extends c {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f280126e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f280127f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(com.tencent.matrix.resource.watcher.f watcher) {
        super(watcher);
        kotlin.jvm.internal.o.g(watcher, "watcher");
        this.f280126e = oh5.h.a(n.f280122d);
        this.f280127f = oh5.h.a(new m(this));
        oh5.g gVarA = oh5.h.a(new q(this, watcher));
        Context context = watcher.f436675d;
        if (vi.m.c(context)) {
            IntentFilter intentFilter = new IntentFilter();
            try {
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                if (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 34) {
                    context.registerReceiver((NativeLazyForkAnalyzeProcessor$receiver$2$1) ((oh5.n) gVarA).getValue(), intentFilter);
                } else {
                    context.registerReceiver((NativeLazyForkAnalyzeProcessor$receiver$2$1) ((oh5.n) gVarA).getValue(), intentFilter, 4);
                }
            } catch (Throwable th6) {
                vi.j.d("Matrix.LeakProcessor.NativeLazyForkAnalyze", th6, "", new Object[0]);
            }
        }
    }

    @Override // ji.c
    public boolean b(DestroyedActivityInfo destroyedActivityInfo) throws JSONException {
        File fileE;
        kotlin.jvm.internal.o.g(destroyedActivityInfo, "destroyedActivityInfo");
        c(0, di.b.NO_DUMP, destroyedActivityInfo.mActivityName, destroyedActivityInfo.mKey, "no dump", "0");
        try {
            ei.k kVar = ei.k.f221376e;
            String str = destroyedActivityInfo.mKey;
            kotlin.jvm.internal.o.f(str, "destroyedActivityInfo.mKey");
            fileE = kVar.e("NFLAP", str, true);
        } catch (Throwable th6) {
            vi.j.d("Matrix.LeakProcessor.NativeLazyForkAnalyze", th6, "", new Object[0]);
            fileE = null;
        }
        if (fileE == null) {
            c(0, di.b.FORK_ANALYSE, destroyedActivityInfo.mActivityName, "[unknown]", "Failed to create hprof file.", "0");
            return true;
        }
        vi.j.c("Matrix.LeakProcessor.NativeLazyForkAnalyze", "fork dump", new Object[0]);
        String absolutePath = fileE.getAbsolutePath();
        kotlin.jvm.internal.o.f(absolutePath, "hprof.absolutePath");
        vi.j.c("Matrix.LeakProcessor.NativeLazyForkAnalyze", "fork dump result = " + MemoryUtil.h(absolutePath, 600L), new Object[0]);
        return true;
    }

    public void f(ai.a result, String activityName, String key, int i16, File file) throws JSONException {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(activityName, "activityName");
        kotlin.jvm.internal.o.g(key, "key");
        String string = result.toString();
        d(0, di.b.LAZY_FORK_ANALYZE, activityName, key, string, String.valueOf(result.f3579g), i16);
        vi.j.c("Matrix.LeakProcessor.NativeLazyForkAnalyze", "leak found: " + string, new Object[0]);
    }
}
