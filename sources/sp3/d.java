package sp3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.setting.permission.BaseSettingPermissionUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseSettingPermissionUI f357910d;

    public d(BaseSettingPermissionUI baseSettingPermissionUI) {
        this.f357910d = baseSettingPermissionUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/permission/BaseSettingPermissionUI$initTitleView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f357910d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/permission/BaseSettingPermissionUI$initTitleView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
