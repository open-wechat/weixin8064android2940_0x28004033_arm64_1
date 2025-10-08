package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class sh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ji f98836d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98837e;

    /* renamed from: f */
    public final /* synthetic */ FinderObject f98838f;

    public sh(ji jiVar, c75.s0 s0Var, FinderObject finderObject) {
        this.f98836d = jiVar;
        this.f98837e = s0Var;
        this.f98838f = finderObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindRelJumpTips$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindRelJumpTips$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        xm2.o9 o9Var = this.f98836d.C;
        if (o9Var != null) {
            o9Var.pause();
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(this.f98837e.f20431e);
        ji jiVar = this.f98836d;
        c75.s0 s0Var = this.f98837e;
        FinderObject finderObject = this.f98838f;
        v1Var.j(R.layout.e70);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        View viewFindViewById = v1Var.f198618f.findViewById(R.id.c_x);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new mh(jiVar, s0Var, finderObject, c0Var, v1Var));
            j42.o0.e(viewFindViewById, "set_entrance_open", 8, 0, false, false, null, new nh(jiVar), 60, null);
        }
        View viewFindViewById2 = v1Var.f198618f.findViewById(R.id.b5w);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new oh(v1Var));
            j42.o0.e(viewFindViewById2, "set_entrance_unopen", 8, 0, false, false, null, new ph(jiVar), 60, null);
        }
        v1Var.f198628s = new qh(c0Var, jiVar);
        View rootView = v1Var.f198618f;
        kotlin.jvm.internal.o.f(rootView, "rootView");
        j42.o0.e(rootView, "set_entrance_popup", 32, 0, false, false, null, new rh(jiVar), 60, null);
        v1Var.q();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedPlaceHolderConvert$bindRelJumpTips$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
