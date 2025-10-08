package j64;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f277682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f277683e;

    public l(ViewGroup viewGroup, LinearLayout linearLayout) {
        this.f277682d = viewGroup;
        this.f277683e = linearLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardLikeEducationUIC$tryShowEducation$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            this.f277682d.removeView(this.f277683e);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/textstatus/ui/card/TextStatusCardLikeEducationUIC$tryShowEducation$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
