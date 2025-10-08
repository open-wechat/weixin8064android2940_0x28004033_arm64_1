package aa2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f2040d;

    public o(p pVar) {
        this.f2040d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangeToastPanel$initContentView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f2040d;
        com.tencent.mm.plugin.finder.live.widget.d0.h(pVar, false, 1, null);
        pVar.H.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangeToastPanel$initContentView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
