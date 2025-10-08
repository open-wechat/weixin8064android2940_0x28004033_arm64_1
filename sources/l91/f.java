package l91;

import com.tencent.mm.plugin.appbrand.loading.AppBrandProcessTriggerService0;
import com.tencent.mm.plugin.appbrand.task.AppBrandTaskPreloadReceiver;
import com.tencent.mm.plugin.appbrand.task.preload.t;

/* loaded from: classes8.dex */
public final class f extends rb1.b {

    /* renamed from: e */
    public final /* synthetic */ AppBrandProcessTriggerService0 f296796e;

    public f(AppBrandProcessTriggerService0 appBrandProcessTriggerService0) {
        this.f296796e = appBrandProcessTriggerService0;
    }

    @Override // rb1.c
    public int x3(int i16) {
        if (i16 == 0) {
            return 1;
        }
        if (i16 != 2) {
            return -1;
        }
        new t();
        AppBrandTaskPreloadReceiver.a("PreloadIPCTaskImpl", this.f296796e.getIntent());
        return 1;
    }
}
