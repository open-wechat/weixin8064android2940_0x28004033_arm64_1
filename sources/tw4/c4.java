package tw4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.base.MMListPopupWindow;

/* loaded from: classes12.dex */
public class c4 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMListPopupWindow f367592d;

    public c4(MMListPopupWindow mMListPopupWindow, w3 w3Var) {
        this.f367592d = mMListPopupWindow;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        d5 d5Var;
        int action = motionEvent.getAction();
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        MMListPopupWindow mMListPopupWindow = this.f367592d;
        if (action == 0 && (d5Var = mMListPopupWindow.f185879g) != null && d5Var.isShowing() && x16 >= 0 && x16 < mMListPopupWindow.f185879g.getWidth() && y16 >= 0 && y16 < mMListPopupWindow.f185879g.getHeight()) {
            mMListPopupWindow.f185891s.postDelayed(mMListPopupWindow.f185873a, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        mMListPopupWindow.f185891s.removeCallbacks(mMListPopupWindow.f185873a);
        return false;
    }
}
