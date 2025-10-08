package x02;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import tw4.g4;
import tw4.n4;
import vz1.d2;
import vz1.l2;
import vz1.o1;

/* loaded from: classes13.dex */
public final class p implements n4 {

    /* renamed from: a */
    public final /* synthetic */ d2 f419174a;

    /* renamed from: b */
    public final /* synthetic */ r f419175b;

    public p(d2 d2Var, r rVar) {
        this.f419174a = d2Var;
        this.f419175b = rVar;
    }

    @Override // tw4.n4
    public final void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        l2 l2Var = new l2();
        d2 d2Var = this.f419174a;
        boolean zC = l2Var.c(d2Var);
        r rVar = this.f419175b;
        if (!zC) {
            g4Var.c(0, 3, 0, rVar.getContext().getResources().getString(R.string.ccj), R.raw.icons_filled_share);
        }
        if (zC && o1.g0(d2Var)) {
            g4Var.c(0, 3, 0, rVar.getContext().getResources().getString(R.string.ccj), R.raw.icons_filled_share);
        }
        g4Var.c(0, 2, 0, rVar.getContext().getResources().getString(R.string.ca4), R.raw.tag_filled);
        g4Var.c(0, 0, 0, rVar.getContext().getResources().getString(R.string.c_f), R.raw.icons_filled_delete);
        g4Var.c(0, 1, 0, rVar.getContext().getResources().getString(R.string.cbi), R.raw.icons_filled_multiple_choice);
    }
}
