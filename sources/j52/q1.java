package j52;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f277181d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f277182e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f277183f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f277184g;

    public q1(com.tencent.mm.ui.widget.dialog.i1 i1Var, boolean z16, v1 v1Var, TextView textView) {
        this.f277181d = i1Var;
        this.f277182e = z16;
        this.f277183f = v1Var;
        this.f277184g = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$showBuyConfirmDialog$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$showBuyConfirmDialog$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f277181d.t();
        boolean z17 = this.f277182e;
        v1 v1Var = this.f277183f;
        TextView textView = this.f277184g;
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        if (z17) {
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.p1.f293216c, null, new o1(v1Var, textView, null), 2, null);
        } else {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new p1(textView, v1Var, null), 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$showBuyConfirmDialog$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
