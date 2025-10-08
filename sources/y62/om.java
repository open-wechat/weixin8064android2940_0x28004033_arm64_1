package y62;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import java.util.ArrayList;
import wq4.e14;
import wq4.jo1;
import wq4.wr4;

/* loaded from: classes3.dex */
public final class om implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ vm f431426d;

    public om(vm vmVar) {
        this.f431426d = vmVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        String string;
        LiveMutableData liveMutableData;
        int iR3;
        ViewGroup viewGroupH1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController$initView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        vm vmVar = this.f431426d;
        String string2 = null;
        com.tencent.mm.sdk.platformtools.m2.j(vmVar.f431995m, "click to dismiss", null);
        if (motionEvent.getAction() == 1) {
            ld0 ld0Var = (ld0) vmVar.E3(ld0.class);
            if ((ld0Var == null || (viewGroupH1 = ld0Var.H1()) == null || !ah0.v.q(viewGroupH1).contains((int) motionEvent.getX(), (int) motionEvent.getY())) ? false : true) {
                com.tencent.mm.sdk.platformtools.m2.j(vmVar.f431995m, "click gift entrance", null);
                View view2 = vmVar.f431996n;
                Object tag = view2 != null ? view2.getTag() : null;
                wr4 wr4Var = tag instanceof wr4 ? (wr4) tag : null;
                if (wr4Var != null) {
                    if (wr4Var.getInteger(4) == 2 && (iR3 = vmVar.R3(wr4Var)) > 0) {
                        View view3 = vmVar.f431996n;
                        kotlin.jvm.internal.o.d(view3);
                        string2 = view3.getContext().getString(R.string.lec, Integer.valueOf(iR3));
                    }
                    e14 e14Var = new e14();
                    jo1 jo1Var = (jo1) wr4Var.getCustom(1);
                    if (jo1Var == null || (string = jo1Var.getString(0)) == null) {
                        string = "";
                    }
                    e14Var.set(0, string);
                    e14Var.set(1, Boolean.TRUE);
                    View view4 = vmVar.f431996n;
                    kotlin.jvm.internal.o.d(view4);
                    e14Var.set(2, view4.getContext().getString(R.string.dj5));
                    e14Var.set(3, string2);
                    zd2.k2 k2Var = (zd2.k2) vmVar.business(zd2.k2.class);
                    if (k2Var != null && (liveMutableData = k2Var.f443873p) != null) {
                        liveMutableData.postValue(e14Var);
                    }
                }
            }
            vm.O3(vmVar);
        }
        boolean z16 = motionEvent.getAction() != 2;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/live/controller/LivePkgGiftBubbleGuideViewController$initView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
