package c35;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class w0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f19452d;

    public w0(int i16, e1 e1Var) {
        this.f19452d = e1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        e1 e1Var = this.f19452d;
        g4Var.d(1, e1Var.getContext().getResources().getColor(R.color.f36315a32), e1Var.getContext().getString(R.string.mb6));
    }
}
