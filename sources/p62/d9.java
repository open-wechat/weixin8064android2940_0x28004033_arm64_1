package p62;

import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class d9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e9 f324700d;

    public d9(e9 e9Var) {
        this.f324700d = e9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveBottomSheetPanel liveBottomSheetPanel = this.f324700d.f324728n;
        if (liveBottomSheetPanel != null) {
            liveBottomSheetPanel.f();
        }
    }
}
