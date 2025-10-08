package o55;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f316707d;

    public d(r rVar) {
        this.f316707d = rVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if ((motionEvent.getAction() & 255) == 0) {
            r.f316729p0 = (int) motionEvent.getRawX();
            r.f316730x0 = (int) motionEvent.getRawY();
            r rVar = this.f316707d;
            rVar.A = rVar.f316735f;
            r.f316731y0 = true;
            kk.c("MicroMsg.MMPopupMenu", "popmenu view set , x_down=" + r.f316729p0 + "y_down=" + r.f316730x0, new Object[0]);
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/widget/menu/MMPopupMenu$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
