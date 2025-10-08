package ei2;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class t implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f221586d;

    public t(x xVar) {
        this.f221586d = xVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            x xVar = this.f221586d;
            g4Var.j(20002, xVar.getActivity().getString(R.string.f46531yh), R.raw.finder_icons_filled_share, xVar.getActivity().getResources().getColor(R.color.f35342m), false);
            g4Var.j(20003, xVar.getActivity().getString(R.string.f47933f54), R.raw.bottomsheet_icon_moment, 0, false);
        }
    }
}
