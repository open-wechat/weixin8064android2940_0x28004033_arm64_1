package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class pm implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f151915d;

    public pm(SettingsTrustFriendUI settingsTrustFriendUI) {
        this.f151915d = settingsTrustFriendUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        SettingsTrustFriendUI settingsTrustFriendUI = this.f151915d;
        if (settingsTrustFriendUI.f151324g.getItemViewType(i16) == 1) {
            Intent intent = new Intent();
            intent.putExtra("list_type", 12);
            intent.putExtra("titile", settingsTrustFriendUI.getString(R.string.f45901fx));
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
            intent.putExtra("max_limit_num", SettingsTrustFriendUI.f151321o);
            intent.putExtra("stay_in_wechat", true);
            intent.putExtra("already_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(settingsTrustFriendUI.f151322e, ","));
            intent.putExtra("block_contact", nt0.w1.s());
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.f193833i & (-257) & (-16777217));
            intent.putExtra("KBlockOpenImFav", true);
            intent.putExtra("without_openim", true);
            intent.putExtra("too_many_member_tip_string", settingsTrustFriendUI.getString(R.string.j06, Integer.valueOf(SettingsTrustFriendUI.f151321o)));
            oq4.l.v(settingsTrustFriendUI, ".ui.contact.SelectContactUI", intent, 1);
        } else if (settingsTrustFriendUI.f151324g.getItemViewType(i16) == 2) {
            if (!settingsTrustFriendUI.f151327m) {
                settingsTrustFriendUI.f151327m = true;
                settingsTrustFriendUI.f151324g.notifyDataSetChanged();
            }
        } else if (settingsTrustFriendUI.f151324g.getItemViewType(i16) == 0 && settingsTrustFriendUI.f151327m) {
            ((ArrayList) settingsTrustFriendUI.f151322e).remove(settingsTrustFriendUI.f151324g.getItem(i16));
            if (((ArrayList) settingsTrustFriendUI.f151322e).size() == 0) {
                settingsTrustFriendUI.f151327m = false;
            }
            settingsTrustFriendUI.f151324g.notifyDataSetChanged();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
