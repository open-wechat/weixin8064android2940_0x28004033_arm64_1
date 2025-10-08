package com.tencent.mm.plugin.webwx.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebWeiXinIntroductionUI f177862d;

    public o0(WebWeiXinIntroductionUI webWeiXinIntroductionUI) {
        this.f177862d = webWeiXinIntroductionUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/WebWeiXinIntroductionUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("BaseScanUI_select_scan_mode", 1);
        intent.putExtra("BaseScanUI_only_scan_qrcode_with_zbar", true);
        intent.putExtra("GetFriendQRCodeUI.INTENT_FROM_ACTIVITY", 2);
        intent.putExtra("from_album", false);
        intent.putExtra("key_scan_report_enter_scene", 23);
        intent.putExtra("show_intro", false);
        intent.setFlags(65536);
        oq4.l.j(this.f177862d, "scanner", ".ui.BaseScanUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/WebWeiXinIntroductionUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
