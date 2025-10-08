package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import java.util.ArrayList;
import tw4.e6;

/* loaded from: classes7.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f152502d;

    public e(g gVar) {
        this.f152502d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/shake/ui/SayHiAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f152502d;
        gVar.f152518u.b();
        e6 e6Var = gVar.f152517t;
        if (e6Var != null) {
            e6Var.a(view.getTag());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/SayHiAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
