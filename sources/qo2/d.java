package qo2;

import android.view.View;
import bv4.n0;
import java.util.ArrayList;
import l44.a0;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f338384d;

    public d(i iVar) {
        this.f338384d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/teens/FinderTeensGuideBtmDialog$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f338384d;
        iVar.getClass();
        ((a0) n0.c(a0.class)).db(2);
        ((a0) n0.c(a0.class)).m(1);
        oq4.l.h(iVar.f338389d, "teenmode", ".ui.SettingsTeenModeIntro");
        a[] aVarArr = a.f338381d;
        iVar.b(4);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/teens/FinderTeensGuideBtmDialog$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
