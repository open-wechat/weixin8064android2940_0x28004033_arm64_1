package j74;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f278441d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewParent f278442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f278443f;

    public c(e eVar, ViewParent viewParent) {
        this.f278443f = eVar;
        this.f278442e = viewParent;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/base/view/FinderBottomSheet$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f278442e.getParent().requestDisallowInterceptTouchEvent(true);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f278441d = true;
        } else if (action == 1) {
            if (this.f278441d) {
                this.f278443f.b();
            }
            this.f278441d = false;
        } else if (action == 3) {
            this.f278441d = false;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/ting/base/view/FinderBottomSheet$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
