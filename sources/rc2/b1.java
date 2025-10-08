package rc2;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class b1 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f344155d;

    /* renamed from: e */
    public final /* synthetic */ jo1 f344156e;

    /* renamed from: f */
    public final /* synthetic */ boolean f344157f;

    public b1(e1 e1Var, jo1 jo1Var, boolean z16) {
        this.f344155d = e1Var;
        this.f344156e = jo1Var;
        this.f344157f = z16;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveOuterGiftWidget$setData$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        e1 e1Var = this.f344155d;
        com.tencent.mm.sdk.platformtools.m2.j(e1Var.f344179g, "event.actionMasked:" + motionEvent.getActionMasked(), null);
        if (motionEvent.getActionMasked() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(e1Var.f344179g, "[ACTION_DOWN] sendAgainViewShown:" + e1Var.f344185p + ", notify2OpenSendAgainViewAlready:" + e1Var.f344186q, null);
            if (!e1Var.f344185p) {
                e1.l(e1Var, this.f344156e, 0, this.f344157f);
                e1Var.o(false);
            }
        }
        ((View) ((oh5.n) e1Var.f344181i).getValue()).dispatchTouchEvent(motionEvent);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveOuterGiftWidget$setData$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
