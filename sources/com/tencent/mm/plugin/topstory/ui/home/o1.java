package com.tencent.mm.plugin.topstory.ui.home;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.h5;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class o1 implements xp4.c2 {

    /* renamed from: a */
    public final /* synthetic */ TopStorySettingVisibilityDetailUI f165083a;

    public o1(TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI) {
        this.f165083a = topStorySettingVisibilityDetailUI;
    }

    @Override // xp4.c2
    public void a(ViewGroup viewGroup, View view, int i16) {
        ContactListExpandPreference contactListExpandPreference;
        TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI = this.f165083a;
        String strC = zw.a.c(topStorySettingVisibilityDetailUI.f164920e, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "roomPref del " + i16 + " userName : " + strC, null);
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(2, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(strC)) {
            tw4.e1.r(topStorySettingVisibilityDetailUI.getContext(), topStorySettingVisibilityDetailUI.getString(R.string.i4t), "");
            return;
        }
        topStorySettingVisibilityDetailUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "dealDelChatRoomMember", null);
        if (strC != null && !strC.equals("")) {
            List list = topStorySettingVisibilityDetailUI.f164924i;
            ArrayList arrayList = (ArrayList) list;
            arrayList.remove(strC);
            ContactListExpandPreference contactListExpandPreference2 = topStorySettingVisibilityDetailUI.f164920e;
            if (contactListExpandPreference2 != null) {
                contactListExpandPreference2.Z(list);
                topStorySettingVisibilityDetailUI.f164920e.E();
            }
            if (arrayList.size() != 0 || (contactListExpandPreference = topStorySettingVisibilityDetailUI.f164920e) == null) {
                ContactListExpandPreference contactListExpandPreference3 = topStorySettingVisibilityDetailUI.f164920e;
                if (contactListExpandPreference3 != null) {
                    contactListExpandPreference3.a0(true);
                    contactListExpandPreference3.b0(true);
                }
            } else {
                contactListExpandPreference.V();
                ContactListExpandPreference contactListExpandPreference4 = topStorySettingVisibilityDetailUI.f164920e;
                contactListExpandPreference4.a0(true);
                contactListExpandPreference4.b0(false);
                ((com.tencent.mm.ui.base.preference.h0) topStorySettingVisibilityDetailUI.f164923h).notifyDataSetChanged();
            }
            ((ArrayList) topStorySettingVisibilityDetailUI.f164926n).clear();
            topStorySettingVisibilityDetailUI.O6();
            topStorySettingVisibilityDetailUI.P6();
        }
        if (!(((Object) topStorySettingVisibilityDetailUI.f164928p) + " " + x8.c1(topStorySettingVisibilityDetailUI.f164924i, ",")).equals(topStorySettingVisibilityDetailUI.f164929q) || topStorySettingVisibilityDetailUI.f164927o == 0) {
            topStorySettingVisibilityDetailUI.enableOptionMenu(true);
        } else {
            topStorySettingVisibilityDetailUI.enableOptionMenu(false);
        }
    }

    @Override // xp4.c2
    public void b(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void c(ViewGroup viewGroup, View view, int i16) {
        TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI = this.f165083a;
        String strC1 = x8.c1(topStorySettingVisibilityDetailUI.f164924i, ",");
        Intent intent = new Intent();
        intent.putExtra("titile", topStorySettingVisibilityDetailUI.getString(R.string.fx));
        intent.putExtra("list_type", 1);
        intent.putExtra("KBlockOpenImFav", true);
        intent.putExtra("show_too_many_member", false);
        h5.e();
        intent.putExtra("list_attr", h5.g(h5.g(h5.f193827c, 1024), 524288) & (-16777217));
        intent.putExtra("always_select_contact", strC1);
        intent.putExtra("topstory_import_type", topStorySettingVisibilityDetailUI.f164927o == 1 ? 1 : 2);
        oq4.l.v(topStorySettingVisibilityDetailUI, ".ui.contact.SelectContactUI", intent, 1);
    }

    @Override // xp4.c2
    public void d(ViewGroup viewGroup, View view, int i16) {
        ContactListExpandPreference contactListExpandPreference = this.f165083a.f164920e;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.V();
        }
    }

    @Override // xp4.c2
    public void e(ViewGroup viewGroup, View view, int i16) {
        TopStorySettingVisibilityDetailUI topStorySettingVisibilityDetailUI = this.f165083a;
        String strC = zw.a.c(topStorySettingVisibilityDetailUI.f164920e, i16);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", strC);
        oq4.l.j(topStorySettingVisibilityDetailUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
