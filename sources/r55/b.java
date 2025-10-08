package r55;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class b implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ t f342616d;

    public b(t tVar) {
        this.f342616d = tVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/textview/SelectableTextHelper$11", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kk.a("SelectableTextHelper", "interceptor onTouch. event.getAction():%s", Integer.valueOf(motionEvent.getAction()));
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        t tVar = this.f342616d;
        if (action == 0 && (x16 < 0 || x16 >= tVar.f342659a.getWidth() || y16 < 0 || y16 >= tVar.f342659a.getHeight())) {
            kk.a("SelectableTextHelper", "interceptor onTouch, down, outside.", new Object[0]);
            tVar.f342664f.postDelayed(tVar.P, 100L);
            ie0.a.i(true, this, "com/tencent/mm/ui/widget/textview/SelectableTextHelper$11", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        if (motionEvent.getAction() != 4) {
            ie0.a.i(false, this, "com/tencent/mm/ui/widget/textview/SelectableTextHelper$11", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        kk.a("SelectableTextHelper", "interceptor onTouch, outside.", new Object[0]);
        tVar.f342664f.postDelayed(tVar.P, 100L);
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/textview/SelectableTextHelper$11", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
