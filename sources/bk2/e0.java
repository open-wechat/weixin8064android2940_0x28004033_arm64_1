package bk2;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class e0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ h0 f16685d;

    public e0(h0 h0Var) {
        this.f16685d = h0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            h0 h0Var = this.f16685d;
            g4Var.d(8, h0Var.f16709e.getResources().getColor(R.color.ac), h0Var.f16709e.getResources().getString(R.string.eae));
        }
    }
}
