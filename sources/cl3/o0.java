package cl3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;

/* loaded from: classes.dex */
public final class o0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerFileListUI f24906d;

    public o0(RepairerFileListUI repairerFileListUI) {
        this.f24906d = repairerFileListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        RepairerFileListUI repairerFileListUI = this.f24906d;
        g4Var.j(1, "\u540d\u79f0\u6392\u5e8f(A-Z)", R.raw.icons_outlined_arrow_down, is4.a.d(repairerFileListUI.getContext(), R.color.FG_0), false);
        g4Var.j(2, "\u540d\u79f0\u6392\u5e8f(Z-A)", R.raw.icons_outlined_arrow_down, is4.a.d(repairerFileListUI.getContext(), R.color.FG_0), false);
        g4Var.j(3, "\u65f6\u95f4\u6392\u5e8f(\u65e9\u5230\u665a)", R.raw.icons_outlined_time, is4.a.d(repairerFileListUI.getContext(), R.color.Green_100), false);
        g4Var.j(4, "\u65f6\u95f4\u6392\u5e8f(\u665a\u5230\u65e9)", R.raw.icons_outlined_time, is4.a.d(repairerFileListUI.getContext(), R.color.Green_100), false);
        g4Var.j(5, "\u5927\u5c0f\u6392\u5e8f(\u5c0f\u5230\u5927)", R.raw.icons_outlined_data, is4.a.d(repairerFileListUI.getContext(), R.color.Indigo_100), false);
        g4Var.j(6, "\u5927\u5c0f\u6392\u5e8f(\u5927\u5230\u5c0f)", R.raw.icons_outlined_data, is4.a.d(repairerFileListUI.getContext(), R.color.Indigo_100), false);
    }
}
