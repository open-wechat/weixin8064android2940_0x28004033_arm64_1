package tc1;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class x implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f363575d;

    public x(k0 k0Var) {
        this.f363575d = k0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        k0 k0Var = this.f363575d;
        if (g4Var != null) {
            g4Var.add(0, 0, 0, k0Var.f363519d.getString(R.string.a5g));
        } else {
            k0Var.getClass();
        }
    }
}
