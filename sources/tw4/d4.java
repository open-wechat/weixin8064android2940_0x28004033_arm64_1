package tw4;

import com.tencent.mm.ui.base.MMListPopupWindow;

/* loaded from: classes12.dex */
public class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMListPopupWindow f367599d;

    public d4(MMListPopupWindow mMListPopupWindow, w3 w3Var) {
        this.f367599d = mMListPopupWindow;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMListPopupWindow mMListPopupWindow = this.f367599d;
        y3 y3Var = mMListPopupWindow.f185881i;
        if (y3Var == null || y3Var.getCount() <= mMListPopupWindow.f185881i.getChildCount() || mMListPopupWindow.f185881i.getChildCount() > mMListPopupWindow.f185877e) {
            return;
        }
        mMListPopupWindow.f185879g.setInputMethodMode(2);
        mMListPopupWindow.d();
    }
}
