package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.BatchSocialBlackLogStruct;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class q6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f194192d;

    public q6(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f194192d = onlyChatContactMgrUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        BatchSocialBlackLogStruct batchSocialBlackLogStruct = new BatchSocialBlackLogStruct();
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f194192d;
        onlyChatContactMgrUI.f193590u = batchSocialBlackLogStruct;
        if (i16 == 0) {
            List listS0 = ((com.tencent.mm.plugin.sns.storage.m2) cw3.q0.f()).S0(5L);
            Intent intent = new Intent(onlyChatContactMgrUI, (Class<?>) SelectContactsFromRangeUI.class);
            intent.putExtra("list_type", 1);
            intent.putExtra("filter_type", "@all.contact.without.chatroom.without.openim");
            intent.putExtra("already_select_contact", (String[]) ((ArrayList) listS0).toArray(new String[0]));
            intent.putExtra("max_limit_num", onlyChatContactMgrUI.f193587r);
            onlyChatContactMgrUI.startActivityForResult(intent, 1);
            BatchSocialBlackLogStruct batchSocialBlackLogStruct2 = onlyChatContactMgrUI.f193590u;
            batchSocialBlackLogStruct2.f52677d = 1L;
            batchSocialBlackLogStruct2.f52686m = System.currentTimeMillis();
            return;
        }
        if (i16 == 1) {
            Intent intent2 = new Intent(onlyChatContactMgrUI, (Class<?>) SelectContactsFromRangeUI.class);
            intent2.putExtra("list_type", 1);
            intent2.putExtra("filter_type", "@all.contact.android");
            intent2.putExtra("already_select_contact", (String[]) ((ArrayList) qp4.c.b()).toArray(new String[0]));
            intent2.putExtra("max_limit_num", onlyChatContactMgrUI.f193587r);
            onlyChatContactMgrUI.startActivityForResult(intent2, 1);
            BatchSocialBlackLogStruct batchSocialBlackLogStruct3 = onlyChatContactMgrUI.f193590u;
            batchSocialBlackLogStruct3.f52677d = 2L;
            batchSocialBlackLogStruct3.f52686m = System.currentTimeMillis();
            return;
        }
        if (i16 == 2) {
            Intent intent3 = new Intent(onlyChatContactMgrUI, (Class<?>) ContactLabelManagerUI.class);
            intent3.putExtra("select_label", true);
            onlyChatContactMgrUI.startActivityForResult(intent3, 3);
            BatchSocialBlackLogStruct batchSocialBlackLogStruct4 = onlyChatContactMgrUI.f193590u;
            batchSocialBlackLogStruct4.f52677d = 3L;
            batchSocialBlackLogStruct4.f52686m = System.currentTimeMillis();
            return;
        }
        Intent intent4 = new Intent();
        intent4.putExtra("titile", onlyChatContactMgrUI.getString(R.string.f45901fx));
        intent4.putExtra("list_type", 1);
        intent4.putExtra("KBlockOpenImFav", true);
        intent4.putExtra("without_openim", true);
        intent4.putExtra("show_too_many_member", false);
        h5.e();
        int iG = h5.g(h5.g(h5.f193826b, 536870912, 64, 262144), 131072);
        intent4.putExtra("max_limit_num", onlyChatContactMgrUI.f193587r);
        intent4.putExtra("list_attr", iG);
        intent4.putExtra("always_select_contact", "");
        oq4.l.v(onlyChatContactMgrUI, ".ui.contact.SelectContactUI", intent4, 1);
        BatchSocialBlackLogStruct batchSocialBlackLogStruct5 = onlyChatContactMgrUI.f193590u;
        batchSocialBlackLogStruct5.f52677d = 4L;
        batchSocialBlackLogStruct5.f52686m = System.currentTimeMillis();
    }
}
