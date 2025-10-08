package ji;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.tencent.matrix.resource.processor.NativeForkAnalyzeProcessor$screenStateReceiver$2$1;

/* loaded from: classes11.dex */
public final class k extends c {

    /* renamed from: e */
    public final oh5.g f280120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.tencent.matrix.resource.watcher.f watcher) {
        super(watcher);
        kotlin.jvm.internal.o.g(watcher, "watcher");
        this.f280120e = oh5.h.a(new g(watcher));
        oh5.g gVarA = oh5.h.a(new j(this, watcher));
        Context context = watcher.f436675d;
        if (vi.m.c(context)) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                NativeForkAnalyzeProcessor$screenStateReceiver$2$1 nativeForkAnalyzeProcessor$screenStateReceiver$2$1 = (NativeForkAnalyzeProcessor$screenStateReceiver$2$1) ((oh5.n) gVarA).getValue();
                vi.j.c("Matrix.LeakProcessor.NativeForkAnalyze", "Screen state receiver " + nativeForkAnalyzeProcessor$screenStateReceiver$2$1 + " registered.", new Object[0]);
                int i16 = Build.VERSION.SDK_INT;
                com.tencent.matrix.resource.x xVar = watcher.f34393e;
                if (i16 < 33 || context.getApplicationInfo().targetSdkVersion < 34) {
                    kotlin.jvm.internal.o.f(xVar, "watcher.resourcePlugin");
                    xVar.f423596e.registerReceiver(nativeForkAnalyzeProcessor$screenStateReceiver$2$1, intentFilter);
                } else {
                    kotlin.jvm.internal.o.f(xVar, "watcher.resourcePlugin");
                    xVar.f423596e.registerReceiver(nativeForkAnalyzeProcessor$screenStateReceiver$2$1, intentFilter, 4);
                }
            } catch (Throwable th6) {
                vi.j.d("Matrix.LeakProcessor.NativeForkAnalyze", th6, "", new Object[0]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x015c  */
    @Override // ji.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo r20) throws org.json.JSONException, java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ji.k.b(com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo):boolean");
    }
}
