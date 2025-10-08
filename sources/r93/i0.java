package r93;

import com.tencent.mm.plugin.multitask.ui.bg.DynamicBgContainer;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;

/* loaded from: classes9.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskUIC f343588d;

    public i0(MultiTaskUIC multiTaskUIC) {
        this.f343588d = multiTaskUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DynamicBgContainer dynamicBgContainer = this.f343588d.f141784r;
        if (dynamicBgContainer != null) {
            dynamicBgContainer.b(false);
        }
    }
}
