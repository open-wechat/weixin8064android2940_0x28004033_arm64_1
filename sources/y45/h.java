package y45;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.widget.BasePopupWindow;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ Rect f429838d;

    /* renamed from: e */
    public final /* synthetic */ BasePopupWindow f429839e;

    public h(Rect rect, BasePopupWindow basePopupWindow) {
        this.f429838d = rect;
        this.f429839e = basePopupWindow;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/BasePopupWindow$showOnAnchor$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 4) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            Rect rect = this.f429838d;
            boolean zContains = rect.contains(rawX, rawY);
            BasePopupWindow basePopupWindow = this.f429839e;
            com.tencent.mm.sdk.platformtools.m2.j(basePopupWindow.f197857a, "doShowTips() ACTION_OUTSIDE called with: event rawX,rawY:" + motionEvent.getRawX() + ' ' + motionEvent.getRawY() + " rect:" + rect + " isClickInBubbleTab:" + zContains, null);
            basePopupWindow.dismiss();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/widget/BasePopupWindow$showOnAnchor$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
