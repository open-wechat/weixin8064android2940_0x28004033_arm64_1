package y62;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f430966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j7 f430967e;

    public j6(com.tencent.mm.ui.widget.dialog.i1 i1Var, j7 j7Var) {
        this.f430966d = i1Var;
        this.f430967e = j7Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        this.f430966d.o(null);
        g4Var.clear();
        j7 j7Var = this.f430967e;
        g4Var.d(j7Var.f430991x0, j7Var.B3().getResources().getColor(R.color.f35373ac), j7Var.B3().getResources().getString(R.string.dhx));
    }
}
