package cl3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class n0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24894d;

    public n0(RepairerFileListUI repairerFileListUI) {
        this.f24894d = repairerFileListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.j(0, "\u5220\u9664\u6240\u6709\u6587\u4ef6", R.raw.icons_outlined_delete, is4.a.d(this.f24894d.getContext(), R.color.FG_0), false);
    }
}
