package te2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f363960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f363961e;

    public k(com.tencent.mm.ui.widget.dialog.v1 v1Var, w wVar) {
        this.f363960d = v1Var;
        this.f363961e = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftDistributeOptionPanel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f363960d.o();
        w wVar = this.f363961e;
        View view2 = wVar.f364094a.f364022x0;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftDistributeOptionPanel$1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftDistributeOptionPanel$1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = wVar.f364094a.f364015t1;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftDistributeOptionPanel$1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftDistributeOptionPanel$1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = wVar.f364094a.f364013s1;
        if (textView != null) {
            textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lix));
        }
        TextView textView2 = wVar.f364094a.f364006p0;
        if (textView2 != null) {
            textView2.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.liq));
        }
        f fVar = wVar.f364094a.f363997f;
        if (fVar != null) {
            ((x0) fVar).L(0, null);
        }
        f fVar2 = wVar.f364094a.f363997f;
        wVar.b(fVar2 != null ? ((x0) fVar2).f364125z : null, fVar2 != null ? ((x0) fVar2).n() : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftHelper$showGiftDistributeOptionPanel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
