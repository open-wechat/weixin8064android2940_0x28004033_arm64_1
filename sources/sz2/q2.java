package sz2;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class q2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2 f359956d;

    public q2(int i16, t2 t2Var) {
        this.f359956d = t2Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        t2 t2Var = this.f359956d;
        g4Var.d(1, t2Var.getContext().getResources().getColor(R.color.f36315a32), t2Var.getContext().getString(R.string.mbf));
    }
}
