package com.tencent.mm.plugin.finder.live.plugin;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class yo implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f109163d;

    public yo(nr nrVar) {
        this.f109163d = nrVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            nr nrVar = this.f109163d;
            int i16 = nrVar.W;
            nrVar.getClass();
            boolean z16 = true;
            if (i16 != 0 && i16 != nrVar.f107615q) {
                z16 = false;
            }
            String str = "0";
            if (!z16) {
                if (i16 == nrVar.f107617r) {
                    str = "2";
                } else if (i16 == nrVar.f107619s) {
                    str = "1";
                }
            }
            p0Var.Jd(2, 2, ph5.b1.d(new oh5.l(oa.b.SOURCE, str)));
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
