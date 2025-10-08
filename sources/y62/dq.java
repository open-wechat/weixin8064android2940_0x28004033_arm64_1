package y62;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class dq implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430482d;

    public dq(er erVar) {
        this.f430482d = erVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        er erVar = this.f430482d;
        if (action == 0) {
            String str = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "bannerRv action down", null);
            kotlinx.coroutines.q2 q2Var = erVar.B;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        } else if (action == 1) {
            String str2 = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "bannerRv action up", null);
            erVar.k4();
            erVar.M = true;
        } else if (action == 3) {
            String str3 = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "bannerRv action cancel", null);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$initView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
