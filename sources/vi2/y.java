package vi2;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class y implements tw4.n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f382445a;

    public y(u0 u0Var) {
        this.f382445a = u0Var;
    }

    @Override // tw4.n4
    public final void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        u0 u0Var = this.f382445a;
        g4Var.c(0, 0, 0, u0Var.getContext().getResources().getString(R.string.miq), R.raw.icons_filled_edit_photo_pencil);
        g4Var.c(0, 1, 1, u0Var.getContext().getResources().getString(R.string.f46338t0), R.raw.icons_filled_delete);
    }
}
