package com.tencent.mm.plugin.aa.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes7.dex */
public class s2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f68579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f68580e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2 f68581f;

    public s2(v2 v2Var, w2 w2Var, u2 u2Var) {
        this.f68581f = v2Var;
        this.f68579d = w2Var;
        this.f68580e = u2Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$AmountSelectListAdapter$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        v2 v2Var = this.f68581f;
        LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI = v2Var.f68631e;
        w2 w2Var = this.f68579d;
        if (!LaunchAAByPersonAmountSelectUI.W6(launchAAByPersonAmountSelectUI, w2Var)) {
            this.f68580e.f68612i.q(v2Var.f68631e);
            ie0.a.i(false, this, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$AmountSelectListAdapter$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (v2Var.f68631e.Z6() && nt0.w1.s().equals(w2Var.f68646a)) {
            u7.g(v2Var.f68631e.getContext(), v2Var.f68631e.getContext().getString(R.string.iep));
        }
        if (v2Var.f68631e.Z6() && !iz0.o.o(v2Var.f68631e.A, w2Var.f68646a)) {
            u7.g(v2Var.f68631e.getContext(), v2Var.f68631e.getContext().getString(R.string.ier));
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$AmountSelectListAdapter$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
