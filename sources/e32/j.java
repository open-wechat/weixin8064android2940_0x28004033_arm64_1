package e32;

import android.view.View;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f218188d;

    public j(View view) {
        this.f218188d = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            View view = this.f218188d;
            g4Var.d(11, view.getContext().getResources().getColor(R.color.f36314a31), view.getContext().getString(R.string.f46478x1));
        }
    }
}
