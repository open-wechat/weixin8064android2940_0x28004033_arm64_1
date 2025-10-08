package y45;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class c2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMWebView f429798d;

    public c2(MMWebView mMWebView) {
        this.f429798d = mMWebView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/MMWebView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMWebView mMWebView = this.f429798d;
        Iterator it = ((HashSet) mMWebView.f197981z).iterator();
        while (it.hasNext()) {
            ((View.OnTouchListener) it.next()).onTouch(view, motionEvent);
        }
        View.OnTouchListener onTouchListener = mMWebView.f197980y;
        if (onTouchListener == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/widget/MMWebView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        boolean zOnTouch = onTouchListener.onTouch(view, motionEvent);
        ie0.a.i(zOnTouch, this, "com/tencent/mm/ui/widget/MMWebView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouch;
    }
}
