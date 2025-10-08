package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes.dex */
public class c5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI f134299d;

    public c5(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134299d = iPCallShareCouponUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallShareCouponUI iPCallShareCouponUI = this.f134299d;
        iPCallShareCouponUI.B.f448201d++;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 1L, 1L, true);
        n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_IPCALL_EXCHANGE_RECORD_SHOW_REDDOT_BOOLEAN, Boolean.FALSE);
        iPCallShareCouponUI.f134231v.setVisibility(8);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", iPCallShareCouponUI.getString(R.string.g3q));
        intent.putExtra("showShare", false);
        oq4.l.j(iPCallShareCouponUI, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
