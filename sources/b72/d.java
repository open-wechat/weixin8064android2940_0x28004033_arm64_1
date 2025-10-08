package b72;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f12874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12875e;

    public d(i1 i1Var, AnchorMilestoneShareView anchorMilestoneShareView) {
        this.f12874d = i1Var;
        this.f12875e = anchorMilestoneShareView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        this.f12874d.o(null);
        g4Var.clear();
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12875e;
        g4Var.j(0, anchorMilestoneShareView.getContext().getResources().getString(R.string.dyd), R.raw.finder_icons_filled_share, anchorMilestoneShareView.getContext().getResources().getColor(R.color.f35342m, null), false);
        g4Var.j(1, anchorMilestoneShareView.getContext().getResources().getString(R.string.dye), R.raw.bottomsheet_icon_moment, 0, false);
        g4Var.j(2, anchorMilestoneShareView.getContext().getResources().getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0, false);
    }
}
