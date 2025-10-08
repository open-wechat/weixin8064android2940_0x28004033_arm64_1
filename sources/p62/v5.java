package p62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class v5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325175d;

    public v5(l8 l8Var) {
        this.f325175d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l8 l8Var = this.f325175d;
        di5.p pVar = l8Var.f324950y1;
        if (pVar != null) {
            pVar.invoke(l8Var.f324932q1, Integer.valueOf(l8Var.f324929p0));
        } else {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new x7(l8Var, false, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
