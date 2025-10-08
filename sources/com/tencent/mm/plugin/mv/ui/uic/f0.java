package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f142306d;

    public f0(k0 k0Var) {
        this.f142306d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvCommentUIC$bindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0.B3(this.f142306d);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvCommentUIC$bindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
