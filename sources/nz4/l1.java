package nz4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f315706d;

    public l1(p1 p1Var) {
        this.f315706d = p1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FilePreviewUIC$initFilePreviewBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p1 p1Var = this.f315706d;
        p1.I3(p1Var);
        ft4.f fVarD3 = p1Var.D3();
        if (fVarD3 != null) {
            jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196541h);
            nVar.f284759c = false;
            fVarD3.v(nVar);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FilePreviewUIC$initFilePreviewBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
