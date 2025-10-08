package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.fl0;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class rd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vd f113028d;

    public rd(vd vdVar) {
        this.f113028d = vdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.l3 l3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$showContent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vd vdVar = this.f113028d;
        fl0 fl0Var = vdVar.f113415d;
        if (fl0Var != null && (l3Var = (com.tencent.mm.plugin.finder.live.plugin.l3) ((com.tencent.mm.plugin.finder.live.plugin.i) fl0Var).W0(com.tencent.mm.plugin.finder.live.plugin.l3.class)) != null) {
            l3Var.G1(qd.f112909d);
        }
        ah0.v.V(new nd(vdVar));
        vd.f(3);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveExceptionWidget$showContent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
