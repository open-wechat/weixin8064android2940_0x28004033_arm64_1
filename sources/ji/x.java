package ji;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.tencent.matrix.resource.MemoryUtil;
import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import com.tencent.matrix.resource.processor.NativeLazyForkAnalyzeProcessorV2$receiver$2$1;
import java.io.File;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class x extends c {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f280133e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f280134f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(com.tencent.matrix.resource.watcher.f watcher) {
        super(watcher);
        kotlin.jvm.internal.o.g(watcher, "watcher");
        this.f280133e = oh5.h.a(t.f280129d);
        this.f280134f = oh5.h.a(new s(this));
        oh5.g gVarA = oh5.h.a(new w(this, watcher));
        Context context = watcher.f436675d;
        if (vi.m.c(context)) {
            IntentFilter intentFilter = new IntentFilter();
            try {
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                if (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 34) {
                    context.registerReceiver((NativeLazyForkAnalyzeProcessorV2$receiver$2$1) ((oh5.n) gVarA).getValue(), intentFilter);
                } else {
                    context.registerReceiver((NativeLazyForkAnalyzeProcessorV2$receiver$2$1) ((oh5.n) gVarA).getValue(), intentFilter, 4);
                }
            } catch (Throwable th6) {
                vi.j.d("Matrix.LeakProcessor.NativeLazyForkAnalyze", th6, "", new Object[0]);
            }
        }
    }

    @Override // ji.c
    public boolean b(DestroyedActivityInfo destroyedActivityInfo) throws JSONException, InterruptedException {
        File fileE;
        kotlin.jvm.internal.o.g(destroyedActivityInfo, "destroyedActivityInfo");
        com.tencent.matrix.resource.watcher.f watcher = this.f280109a;
        watcher.d();
        if (destroyedActivityInfo.mActivityRef.get() == null) {
            vi.j.c("Matrix.LeakProcessor.NativeLazyForkAnalyze", "last check: finally recycled... skip processing", new Object[0]);
            return true;
        }
        c(0, di.b.NO_DUMP, destroyedActivityInfo.mActivityName, destroyedActivityInfo.mKey, "no dump", "0");
        try {
            kotlin.jvm.internal.o.f(watcher, "watcher");
            com.tencent.matrix.resource.x xVar = watcher.f34393e;
            kotlin.jvm.internal.o.f(xVar, "watcher.resourcePlugin");
            di.c cVar = xVar.f34413h;
            kotlin.jvm.internal.o.f(cVar, "watcher.resourcePlugin.config");
            int i16 = cVar.f211617f;
            ei.k kVar = ei.k.f221376e;
            String str = "NFLAP-" + i16;
            String str2 = destroyedActivityInfo.mKey;
            kotlin.jvm.internal.o.f(str2, "destroyedActivityInfo.mKey");
            fileE = kVar.e(str, str2, true);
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
}
