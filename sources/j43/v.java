package j43;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import tw4.g4;
import tw4.n4;

/* loaded from: classes7.dex */
public class v implements n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f276782a;

    public v(k0 k0Var) {
        this.f276782a = k0Var;
    }

    @Override // tw4.n4
    public void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.clear();
        g4Var.c(0, 1, 0, this.f276782a.f276712t.getResources().getString(R.string.f46330sr), R.raw.icons_filled_copy);
    }
}
