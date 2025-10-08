package mr2;

import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes12.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f306349d;

    public t(u uVar) {
        this.f306349d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f306349d;
        uVar.B3().O6();
        if (uVar.B3().isFinishing()) {
            return;
        }
        tw4.f.b(uVar.B3());
        SwipeBackLayout swipeBackLayout = uVar.B3().getSwipeBackLayout();
        if (swipeBackLayout != null) {
            swipeBackLayout.setNeedRequestActivityTranslucent(true);
            swipeBackLayout.d(false);
        }
    }
}
