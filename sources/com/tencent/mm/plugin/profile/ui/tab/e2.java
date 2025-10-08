package com.tencent.mm.plugin.profile.ui.tab;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e2 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f145211d;

    /* renamed from: e */
    public final /* synthetic */ v2 f145212e;

    public e2(kotlin.jvm.internal.h0 h0Var, v2 v2Var) {
        this.f145211d = h0Var;
        this.f145212e = v2Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateDesc$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        v2 v2Var = this.f145212e;
        kotlin.jvm.internal.h0 h0Var = this.f145211d;
        if (action == 0) {
            ((WeImageView) h0Var.f292782d).setIconColor(v2Var.f145394b.getResources().getColor(R.color.a1m));
        } else if (action == 1 || action == 3) {
            ((WeImageView) h0Var.f292782d).setIconColor(v2Var.f145394b.getResources().getColor(R.color.a1l));
        }
        boolean z16 = (view.isClickable() || view.isLongClickable()) ? false : true;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateDesc$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
