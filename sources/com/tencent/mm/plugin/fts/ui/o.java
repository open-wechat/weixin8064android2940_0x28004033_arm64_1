package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSAddFriendUI f129820d;

    public o(FTSAddFriendUI fTSAddFriendUI) {
        this.f129820d = fTSAddFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSAddFriendUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSAddFriendUI fTSAddFriendUI = this.f129820d;
        if (!x8.K0(fTSAddFriendUI.f129597n)) {
            fTSAddFriendUI.f129554J = true;
            mh4.e3.c(fTSAddFriendUI.f129597n, fTSAddFriendUI.K, 1, 16);
        }
        int i16 = FTSAddFriendUI.Y;
        fTSAddFriendUI.a7();
        if ("yuanbao".equals(fTSAddFriendUI.T)) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("yuanbao_real_account_profile", "view_clk", Collections.emptyMap(), 34004);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
