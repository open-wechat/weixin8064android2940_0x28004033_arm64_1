package nz4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f315781d;

    public x0(j1 j1Var) {
        this.f315781d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$initContinueBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1 j1Var = this.f315781d;
        ft4.f fVarD3 = j1Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.c());
        }
        ft4.f fVarD32 = j1Var.D3();
        if (fVarD32 != null) {
            jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196543m);
            nVar.f284759c = false;
            nVar.f284763k = com.tencent.mm.ui.report.h.f196506i;
            fVarD32.v(nVar);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$initContinueBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
