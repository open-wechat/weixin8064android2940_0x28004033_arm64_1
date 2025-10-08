package dt;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z0 implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailTextItemConvert$onBindContainerView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent != null && motionEvent.getAction() == 0) {
            int[] iArr = {(int) motionEvent.getRawX(), (int) motionEvent.getRawY()};
            if (view != null) {
                view.setTag(R.id.ohu, iArr);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailTextItemConvert$onBindContainerView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
