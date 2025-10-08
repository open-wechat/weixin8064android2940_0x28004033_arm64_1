package p62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f324965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324966e;

    public m4(com.tencent.mm.ui.widget.dialog.i1 i1Var, l8 l8Var) {
        this.f324965d = i1Var;
        this.f324966e = l8Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        this.f324965d.o(null);
        g4Var.clear();
        l8 l8Var = this.f324966e;
        g4Var.j(0, l8Var.getContext().getResources().getString(R.string.dyd), R.raw.finder_icons_filled_share, l8Var.getContext().getResources().getColor(R.color.f35342m), false);
        g4Var.j(1, l8Var.getContext().getResources().getString(R.string.dye), R.raw.bottomsheet_icon_moment, 0, false);
        g4Var.j(2, l8Var.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0, false);
    }
}
