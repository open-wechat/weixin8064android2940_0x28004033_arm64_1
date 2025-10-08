package md2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.d24;

/* loaded from: classes.dex */
public final class z implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d24 f304306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f304307e;

    public z(d24 d24Var, AppCompatActivity appCompatActivity) {
        this.f304306d = d24Var;
        this.f304307e = appCompatActivity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.clear();
        d24 d24Var = this.f304306d;
        boolean z16 = d24Var.getBoolean(9);
        AppCompatActivity appCompatActivity = this.f304307e;
        if (z16) {
            g4Var.j(1, appCompatActivity.getResources().getString(R.string.loo), R.raw.icons_outlined_qr_code, appCompatActivity.getResources().getColor(R.color.f35550f3), false);
        }
        if (d24Var.getBoolean(10)) {
            g4Var.j(2, appCompatActivity.getResources().getString(R.string.leg), R.raw.icons_outlined_link, appCompatActivity.getResources().getColor(R.color.f35550f3), false);
        }
        if (d24Var.getBoolean(11)) {
            g4Var.j(3, appCompatActivity.getResources().getString(R.string.lon), R.raw.icons_outlined_exclamation_mark_triangle, appCompatActivity.getResources().getColor(R.color.f35550f3), false);
        }
    }
}
