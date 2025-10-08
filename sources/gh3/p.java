package gh3;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import tw4.g4;
import tw4.n4;

/* loaded from: classes7.dex */
public class p implements n4 {

    /* renamed from: a */
    public final /* synthetic */ boolean f247192a;

    /* renamed from: b */
    public final /* synthetic */ ReaderAppUI f247193b;

    public p(ReaderAppUI readerAppUI, boolean z16) {
        this.f247193b = readerAppUI;
        this.f247192a = z16;
    }

    @Override // tw4.n4
    public void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        g4Var.clear();
        ReaderAppUI readerAppUI = this.f247193b;
        if (20 == readerAppUI.f145844i) {
            if (this.f247192a) {
                g4Var.c(iIntValue, 0, 1, readerAppUI.getResources().getString(R.string.hrg), R.raw.icons_filled_share);
            }
            oq4.l.g("favorite");
            g4Var.c(iIntValue, 1, 2, readerAppUI.getResources().getString(R.string.hjg), R.raw.icons_filled_favorites);
            readerAppUI.f145849q = ((Integer) view.getTag(R.id.ljk)).intValue();
        }
        g4Var.c(iIntValue, 2, 3, readerAppUI.getResources().getString(R.string.hrf), R.raw.icons_filled_delete);
    }
}
