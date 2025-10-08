package p62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h9 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f324810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gb f324811e;

    public h9(com.tencent.mm.ui.widget.dialog.i1 i1Var, gb gbVar) {
        this.f324810d = i1Var;
        this.f324811e = gbVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        this.f324810d.o(null);
        g4Var.clear();
        gb gbVar = this.f324811e;
        g4Var.j(0, gbVar.getContext().getResources().getString(R.string.dyd), R.raw.finder_icons_filled_share, gbVar.getContext().getResources().getColor(R.color.f35342m), false);
        g4Var.j(1, gbVar.getContext().getResources().getString(R.string.dye), R.raw.bottomsheet_icon_moment, 0, false);
        g4Var.j(2, gbVar.getString(R.string.dat), R.raw.icons_filled_download, gbVar.getContext().getResources().getColor(R.color.f35342m), false);
        g4Var.j(3, gbVar.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0, false);
    }
}
