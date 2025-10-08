package rp3;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class r implements o4 {

    /* renamed from: d */
    public final /* synthetic */ y f347710d;

    public r(y yVar, i1 i1Var) {
        this.f347710d = yVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        kotlin.jvm.internal.o.d(g4Var);
        y yVar = this.f347710d;
        yVar.getClass();
        a[] aVarArr = a.f347691d;
        MMActivity mMActivity = yVar.f347718a;
        g4Var.h(5, mMActivity.getString(R.string.hq8), R.raw.icons_outlined_download, mMActivity.getResources().getColor(R.color.FG_0));
        g4Var.h(6, mMActivity.getString(R.string.hpu), R.raw.icons_outlined_pencil, mMActivity.getResources().getColor(R.color.FG_0));
        if (yVar.f347720c) {
            return;
        }
        g4Var.h(7, mMActivity.getString(R.string.hq7), R.raw.icons_outlined_refresh, mMActivity.getResources().getColor(R.color.FG_0));
    }
}
