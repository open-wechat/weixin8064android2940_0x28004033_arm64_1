package i52;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f267057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f267058e;

    public e(i1 i1Var, Context context) {
        this.f267057d = i1Var;
        this.f267058e = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        this.f267057d.o(null);
        g4Var.clear();
        Context context = this.f267058e;
        g4Var.j(20002, context.getResources().getString(R.string.nsa), R.raw.finder_icons_filled_share, context.getResources().getColor(R.color.f35342m, null), false);
        g4Var.j(20003, context.getResources().getString(R.string.nsb), R.raw.bottomsheet_icon_moment, 0, false);
    }
}
