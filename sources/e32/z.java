package e32;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class z implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f218299d;

    public z(AppCompatActivity appCompatActivity) {
        this.f218299d = appCompatActivity;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            AppCompatActivity appCompatActivity = this.f218299d;
            g4Var.d(1, appCompatActivity.getResources().getColor(R.color.Red_100), appCompatActivity.getString(R.string.gyt));
        }
    }
}
