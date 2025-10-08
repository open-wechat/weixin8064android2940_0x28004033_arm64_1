package androidx.appcompat.widget;

import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes12.dex */
public class k1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListPopupWindow f5486d;

    public k1(ListPopupWindow listPopupWindow) {
        this.f5486d = listPopupWindow;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        PopupWindow popupWindow;
        int action = motionEvent.getAction();
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        ListPopupWindow listPopupWindow = this.f5486d;
        if (action == 0 && (popupWindow = listPopupWindow.E) != null && popupWindow.isShowing() && x16 >= 0 && x16 < listPopupWindow.E.getWidth() && y16 >= 0 && y16 < listPopupWindow.E.getHeight()) {
            listPopupWindow.A.postDelayed(listPopupWindow.f5286w, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        listPopupWindow.A.removeCallbacks(listPopupWindow.f5286w);
        return false;
    }
}
