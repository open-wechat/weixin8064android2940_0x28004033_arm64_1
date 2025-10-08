package xp3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.setting.view.SettingPermissionView;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingPermissionView f425856d;

    public f(SettingPermissionView settingPermissionView) {
        this.f425856d = settingPermissionView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/view/SettingPermissionView$showDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = this.f425856d.f152131n;
        if (i1Var != null) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/view/SettingPermissionView$showDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
