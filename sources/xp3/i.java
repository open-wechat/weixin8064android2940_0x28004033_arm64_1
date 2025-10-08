package xp3;

import com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class i implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingPermissionView f425859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f425860e;

    public i(SettingPermissionView settingPermissionView, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f425859d = settingPermissionView;
        this.f425860e = roundedCornerFrameLayout;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        SettingPermissionView settingPermissionView = this.f425859d;
        i1 i1Var = settingPermissionView.f152131n;
        if (i1Var != null) {
            i1Var.o(null);
        }
        i1 i1Var2 = settingPermissionView.f152131n;
        if (i1Var2 != null) {
            i1Var2.o(this.f425860e);
        }
    }
}
