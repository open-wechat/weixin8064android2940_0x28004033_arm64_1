package t42;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f361136d;

    public o4(View view) {
        this.f361136d = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            View view = this.f361136d;
            g4Var.d(1, view.getContext().getResources().getColor(R.color.f35373ac), view.getContext().getResources().getString(R.string.nez));
        }
    }
}
