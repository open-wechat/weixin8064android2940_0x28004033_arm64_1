package vi3;

import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes13.dex */
public final class s4 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382717d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f382718e;

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f382719f;

    public s4(li3.a kitContext, ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f382717d = kitContext;
        this.f382718e = parent;
        this.f382719f = kotlinx.coroutines.y0.b();
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.y0.e(this.f382719f, null, 1, null);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f382717d.E3(new r4(this));
    }
}
