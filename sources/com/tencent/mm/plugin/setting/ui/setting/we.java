package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.setting.model.UserAuthItemParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import wq4.ni6;
import wq4.oi6;

/* loaded from: classes4.dex */
public class we implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsManageAuthUI f152160d;

    public we(SettingsManageAuthUI settingsManageAuthUI) {
        this.f152160d = settingsManageAuthUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ni6 item;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SettingsManageAuthUI settingsManageAuthUI = this.f152160d;
        if (!settingsManageAuthUI.f151101m && (item = settingsManageAuthUI.f151098g.getItem(i16)) != null) {
            Intent intent = new Intent(settingsManageAuthUI, (Class<?>) SettingsModifyUserAuthUI.class);
            Parcelable.Creator<UserAuthItemParcelable> creator = UserAuthItemParcelable.CREATOR;
            LinkedList linkedList = item.f405680g;
            UserAuthItemParcelable[] userAuthItemParcelableArrNewArray = creator.newArray(linkedList.size());
            for (int i17 = 0; i17 < linkedList.size(); i17++) {
                oi6 oi6Var = (oi6) linkedList.get(i17);
                UserAuthItemParcelable userAuthItemParcelable = new UserAuthItemParcelable();
                userAuthItemParcelable.f150686d = oi6Var.f406589d;
                userAuthItemParcelable.f150687e = oi6Var.f406590e;
                userAuthItemParcelable.f150688f = oi6Var.f406591f;
                userAuthItemParcelable.f150689g = oi6Var.f406592g;
                userAuthItemParcelableArrNewArray[i17] = userAuthItemParcelable;
            }
            intent.putExtra(ConstantsKinda.INTENT_LITEAPP_APPID, item.f405677d);
            intent.putExtra("app_name", item.f405678e);
            intent.putExtra("modify_scene", 1);
            intent.putParcelableArrayListExtra("app_auth_items", new ArrayList<>(Arrays.asList(userAuthItemParcelableArrNewArray)));
            SettingsManageAuthUI settingsManageAuthUI2 = this.f152160d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(settingsManageAuthUI2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsManageAuthUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(settingsManageAuthUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
