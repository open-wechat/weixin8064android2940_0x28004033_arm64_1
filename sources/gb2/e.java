package gb2;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f237094d;

    public e(m mVar) {
        this.f237094d = mVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        m mVar = this.f237094d;
        i1 i1Var = mVar.f237105o;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        g4Var.d(1, mVar.getContext().getResources().getColor(R.color.f36152wd), mVar.getContext().getResources().getString(R.string.f47498dn1));
    }
}
