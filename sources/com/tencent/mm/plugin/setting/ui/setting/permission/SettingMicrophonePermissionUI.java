package com.tencent.mm.plugin.setting.ui.setting.permission;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.storage.y2;
import eo4.e;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import nt0.w1;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/permission/SettingMicrophonePermissionUI;", "Lcom/tencent/mm/plugin/setting/ui/setting/permission/BaseSettingPermissionUI;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SettingMicrophonePermissionUI extends BaseSettingPermissionUI {
    @Override // com.tencent.mm.plugin.setting.ui.setting.permission.BaseSettingPermissionUI
    public int K6() {
        return R.layout.ckt;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.permission.BaseSettingPermissionUI
    public int L6() {
        return R.string.f48791im0;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.permission.BaseSettingPermissionUI
    public int M6() {
        return R.string.iw5;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        boolean z16;
        super.onResume();
        if (!j1.a()) {
            z16 = false;
        } else if (((a) ((e) j1.s(e.class))).b().b("WCOEntranceSwitch", 0) > 0) {
            j1.u().d().x(y2.USERFINO_IPCALL_HAS_ENTRY_BOOLEAN, Boolean.TRUE);
            z16 = true;
        } else {
            j1.u().d().x(y2.USERFINO_IPCALL_HAS_ENTRY_BOOLEAN, Boolean.FALSE);
            z16 = false;
        }
        boolean z17 = (w1.k() & 33554432) != 0;
        if (!z16 || z17) {
            View viewFindViewById = findViewById(R.id.pjw);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/permission/SettingMicrophonePermissionUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/permission/SettingMicrophonePermissionUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById2 = findViewById(R.id.pjw);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/permission/SettingMicrophonePermissionUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/permission/SettingMicrophonePermissionUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
