package p72;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class i implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f325613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShellView f325614e;

    public i(i1 i1Var, ShellView shellView) {
        this.f325613d = i1Var;
        this.f325614e = shellView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        this.f325613d.o(null);
        g4Var.clear();
        ShellView shellView = this.f325614e;
        g4Var.j(0, shellView.getContext().getResources().getString(R.string.dyd), R.raw.finder_icons_filled_share, shellView.getContext().getResources().getColor(R.color.f35342m), false);
        g4Var.j(1, shellView.getContext().getResources().getString(R.string.dye), R.raw.bottomsheet_icon_moment, 0, false);
    }
}
