package md2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.d24;

/* loaded from: classes.dex */
public final class y implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f304296e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d24 f304297f;

    public y(com.tencent.mm.ui.widget.dialog.i1 i1Var, AppCompatActivity appCompatActivity, d24 d24Var) {
        this.f304295d = i1Var;
        this.f304296e = appCompatActivity;
        this.f304297f = d24Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        this.f304295d.o(null);
        g4Var.clear();
        AppCompatActivity appCompatActivity = this.f304296e;
        g4Var.j(0, appCompatActivity.getResources().getString(R.string.lel), R.raw.finder_icons_filled_share, appCompatActivity.getResources().getColor(R.color.f35342m), false);
        d24 d24Var = this.f304297f;
        if (d24Var.getBoolean(25)) {
            g4Var.j(5, appCompatActivity.getResources().getString(R.string.f47933f54), R.raw.bottomsheet_icon_moment, 0, !d24Var.getBoolean(26));
        }
        if (d24Var.getBoolean(21)) {
            return;
        }
        boolean z16 = d24Var.getBoolean(20);
        g4Var.j(4, appCompatActivity.getResources().getString(z16 ? R.string.nnf : R.string.nng), R.raw.icons_filled_gift, appCompatActivity.getResources().getColor(R.color.aj7), !z16);
    }
}
