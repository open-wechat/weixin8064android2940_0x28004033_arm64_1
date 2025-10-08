package nz4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class h1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f315676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f315677e;

    public h1(j1 j1Var, boolean z16) {
        this.f315676d = j1Var;
        this.f315677e = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$setRoundProgressBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1 j1Var = this.f315676d;
        ft4.f fVarD3 = j1Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.u(this.f315677e));
        }
        ft4.f fVarD32 = j1Var.D3();
        if (fVarD32 != null) {
            jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196543m);
            nVar.f284759c = false;
            nVar.f284763k = com.tencent.mm.ui.report.h.f196505h;
            fVarD32.v(nVar);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$setRoundProgressBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
