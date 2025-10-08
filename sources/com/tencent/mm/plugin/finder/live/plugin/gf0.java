package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class gf0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ lf0 f106745d;

    public gf0(lf0 lf0Var) {
        this.f106745d = lf0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGamePlugin$mount$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        lf0 lf0Var = this.f106745d;
        if (action == 2 && lf0Var.f107324w == 0 && Math.abs(lf0Var.f107325x - motionEvent.getY()) > lf0Var.f107326y && ((zd2.v0) lf0Var.P0(zd2.v0.class)).P2) {
            tw4.u7.m(lf0Var.f3734d.getContext(), lf0Var.f3734d.getContext().getResources().getString(R.string.leb));
        }
        lf0Var.f107325x = (int) motionEvent.getY();
        lf0Var.f107324w = motionEvent.getAction();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorGamePlugin$mount$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
