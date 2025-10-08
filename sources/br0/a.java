package br0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f17482d;

    public a(e eVar) {
        this.f17482d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/guide/StartShootingGuideBubble$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f17482d;
        eVar.getClass();
        eVar.dismiss();
        View contentView = eVar.getContentView();
        if (contentView != null) {
            contentView.removeCallbacks(new d(eVar.f17488f));
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/guide/StartShootingGuideBubble$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
