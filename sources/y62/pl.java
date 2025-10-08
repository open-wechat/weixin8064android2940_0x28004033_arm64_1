package y62;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.sv1;

/* loaded from: classes3.dex */
public final class pl implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ xl f431488d;

    public pl(xl xlVar) {
        this.f431488d = xlVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        LinkedList list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveNoticeBannerController$getNoticeItemViewInstance$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        xl xlVar = this.f431488d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(xlVar.f432177m, "noticeItemView fast click", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveNoticeBannerController$getNoticeItemViewInstance$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        xl.N3(xlVar, 2);
        StringBuilder sb6 = new StringBuilder("[onBannerClick] notice size = ");
        sv1 sv1Var = xlVar.f432179o;
        sb6.append((sv1Var == null || (list = sv1Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
        com.tencent.mm.sdk.platformtools.m2.j(xlVar.f432177m, sb6.toString(), null);
        ld2.u.p(xlVar, null, null, new ul(xlVar, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveNoticeBannerController$getNoticeItemViewInstance$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
