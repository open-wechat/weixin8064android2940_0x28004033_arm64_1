package n10;

import android.view.View;
import java.util.ArrayList;
import vr.d2;

/* loaded from: classes3.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f308102d;

    public a0(i0 i0Var) {
        this.f308102d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        iw0.i iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/forward/uic/ForwardMsgPreviewKeyboardUIC$onCreate$1$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f308102d;
        if (i0Var.f308121i && (iVar = ((l50.m) ((d2) bv4.n0.c(d2.class))).f295824d) != null) {
            iVar.i(101);
        }
        ft4.f fVarD3 = i0Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new f15.c());
        }
        ie0.a.h(this, "com/tencent/mm/feature/forward/uic/ForwardMsgPreviewKeyboardUIC$onCreate$1$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
