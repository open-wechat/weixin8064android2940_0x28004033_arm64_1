package j43;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import tw4.g4;
import tw4.n4;

/* loaded from: classes4.dex */
public class p0 implements n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276742a;

    public p0(MassSendHistoryUI massSendHistoryUI) {
        this.f276742a = massSendHistoryUI;
    }

    @Override // tw4.n4
    public void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g4Var.c(0, 1, 0, this.f276742a.getContext().getResources().getString(R.string.f46338t0), R.raw.icons_filled_delete);
    }
}
