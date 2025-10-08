package tw4;

import com.tencent.mm.ui.base.MMListPopupWindow;

/* loaded from: classes12.dex */
public class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMListPopupWindow f367884d;

    public z3(MMListPopupWindow mMListPopupWindow, w3 w3Var) {
        this.f367884d = mMListPopupWindow;
    }

    @Override // java.lang.Runnable
    public void run() {
        y3 y3Var = this.f367884d.f185881i;
        if (y3Var != null) {
            y3Var.f367877d = true;
            y3Var.requestLayout();
        }
    }
}
