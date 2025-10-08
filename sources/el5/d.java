package el5;

import com.tencent.mm.sdk.platformtools.m2;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwipeBackLayout f222018d;

    public d(SwipeBackLayout swipeBackLayout) {
        this.f222018d = swipeBackLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        SwipeBackLayout swipeBackLayout = this.f222018d;
        swipeBackLayout.B = null;
        m2.j("SwipeBackLayout", "startFreezeResetAnim|timeout", null);
        SwipeBackLayout.b(swipeBackLayout);
    }
}
