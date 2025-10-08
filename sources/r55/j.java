package r55;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ t f342624d;

    public j(t tVar) {
        this.f342624d = tVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/textview/SelectableTextHelper$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        t tVar = this.f342624d;
        View.OnTouchListener onTouchListener = tVar.f342670l;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        tVar.f342676r = (int) motionEvent.getX();
        tVar.f342677s = (int) motionEvent.getY();
        ie0.a.i(false, this, "com/tencent/mm/ui/widget/textview/SelectableTextHelper$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
