package e32;

import android.view.View;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f218156d;

    public e(View view) {
        this.f218156d = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            View view = this.f218156d;
            g4Var.d(10, view.getContext().getResources().getColor(R.color.f36314a31), view.getContext().getString(R.string.f46338t0));
        }
    }
}
