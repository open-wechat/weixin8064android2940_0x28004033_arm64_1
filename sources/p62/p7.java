package p62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325053d;

    public p7(l8 l8Var) {
        this.f325053d = l8Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        l8 l8Var = this.f325053d;
        boolean z16 = true;
        g4Var.d(1, l8Var.getContext().getResources().getColor(R.color.FG_0), l8Var.getContext().getResources().getString(R.string.e0m));
        String str = l8Var.f324932q1;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        g4Var.d(2, l8Var.getContext().getResources().getColor(R.color.f35373ac), l8Var.getContext().getResources().getString(R.string.e0n));
    }
}
