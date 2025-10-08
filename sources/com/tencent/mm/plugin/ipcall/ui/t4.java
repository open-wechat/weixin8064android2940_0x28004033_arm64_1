package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class t4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI f134538d;

    public t4(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134538d = iPCallShareCouponUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        StringBuilder sb6 = new StringBuilder();
        IPCallShareCouponUI iPCallShareCouponUI = this.f134538d;
        sb6.append(iPCallShareCouponUI.getString(R.string.g4g));
        sb6.append("&usedcc=");
        String string = sb6.toString();
        com.tencent.mm.plugin.ipcall.model.j jVarA = com.tencent.mm.plugin.ipcall.model.j.a();
        if (!jVarA.f134003c) {
            jVarA.b(false);
        }
        ArrayList arrayList2 = jVarA.f134001a;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            string = string + cz2.c.g(cz2.f.f());
        } else {
            int size = arrayList2.size();
            if (size > 5) {
                size = 5;
            }
            for (int i16 = 0; i16 < size; i16++) {
                String strG = cz2.c.g(((Integer) arrayList2.get(i16)).toString());
                if (!x8.K0(strG)) {
                    string = string + strG + "|";
                }
            }
            if (string.endsWith("|")) {
                string = string.substring(0, string.length() - 1);
            }
        }
        intent.putExtra("rawUrl", string);
        intent.putExtra("showShare", false);
        oq4.l.j(iPCallShareCouponUI, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
