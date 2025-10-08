package cl3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.vfs.r6;

/* loaded from: classes.dex */
public final class h0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r6 f24834e;

    public h0(RepairerFileListUI repairerFileListUI, r6 r6Var) {
        this.f24833d = repairerFileListUI;
        this.f24834e = r6Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        RepairerFileListUI repairerFileListUI = this.f24833d;
        Resources resources = repairerFileListUI.getContext().getResources();
        g4Var.j(1, resources != null ? resources.getString(R.string.f46531yh) : null, R.raw.icons_filled_share, is4.a.d(repairerFileListUI, R.color.f35342m), false);
        Resources resources2 = repairerFileListUI.getContext().getResources();
        g4Var.j(2, resources2 != null ? resources2.getString(R.string.f46338t0) : null, R.raw.icons_filled_delete, is4.a.d(repairerFileListUI, R.color.f35342m), false);
        Resources resources3 = repairerFileListUI.getContext().getResources();
        g4Var.j(3, resources3 != null ? resources3.getString(R.string.o4o) : null, R.raw.icons_filled_expand, is4.a.d(repairerFileListUI, R.color.f35342m), false);
        if (this.f24834e.x()) {
            g4Var.j(4, "\u4ee5\u56fe\u7247\u65b9\u5f0f\u6253\u5f00", R.raw.icons_filled_album, is4.a.d(repairerFileListUI, R.color.f35342m), false);
        }
    }
}
