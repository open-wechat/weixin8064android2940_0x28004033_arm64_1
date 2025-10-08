package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class qn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sn f98672d;

    /* renamed from: e */
    public final /* synthetic */ sf2.i3 f98673e;

    public qn(sn snVar, sf2.i3 i3Var) {
        this.f98672d = snVar;
        this.f98673e = i3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert$bindOperateLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f98672d.f98846i;
        if (lVar != null) {
            lVar.invoke(this.f98673e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderMsgBulletConvert$bindOperateLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
