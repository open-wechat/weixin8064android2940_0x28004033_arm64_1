package te2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.ur1;

/* loaded from: classes.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f363948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f363949e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f363950f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ur1 f363951g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ us4.n f363952h;

    public i0(com.tencent.mm.ui.widget.dialog.i1 i1Var, boolean z16, Context context, ur1 ur1Var, us4.n nVar) {
        this.f363948d = i1Var;
        this.f363949e = z16;
        this.f363950f = context;
        this.f363951g = ur1Var;
        this.f363952h = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftUtil$showBuyConfirmDialog$2$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftUtil$showBuyConfirmDialog$2$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f363948d.t();
        boolean z17 = this.f363949e;
        us4.n nVar = this.f363952h;
        ur1 ur1Var = this.f363951g;
        Context context = this.f363950f;
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        if (z17) {
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.p1.f293216c, null, new g0(context, ur1Var, nVar, null), 2, null);
        } else {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new h0(context, ur1Var, nVar, null), 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateGiftUtil$showBuyConfirmDialog$2$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
