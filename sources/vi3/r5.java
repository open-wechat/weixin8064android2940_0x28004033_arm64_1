package vi3;

import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes13.dex */
public final class r5 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382689d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f382690e;

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f382691f;

    public r5(li3.a kitContext, ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f382689d = kitContext;
        this.f382690e = parent;
        this.f382691f = kotlinx.coroutines.y0.b();
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.y0.e(this.f382691f, null, 1, null);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f382689d.E3(new q5(this));
    }
}
