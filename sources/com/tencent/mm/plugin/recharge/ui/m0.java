package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import tq4.tf;

/* loaded from: classes13.dex */
public class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneRechargeUI f145987d;

    public m0(PhoneRechargeUI phoneRechargeUI) {
        this.f145987d = phoneRechargeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PhoneRechargeUI phoneRechargeUI = this.f145987d;
        if (phoneRechargeUI.L != null) {
            tf.a(6, 1);
            me4.a1 a1Var = phoneRechargeUI.L;
            if (!PhoneRechargeUI.M6(phoneRechargeUI, a1Var.f304474g, a1Var.f304475h, a1Var.f304472e, "") && !x8.K0(phoneRechargeUI.L.f304473f)) {
                try {
                    PhoneRechargeUI.O6(phoneRechargeUI, URLDecoder.decode(phoneRechargeUI.L.f304473f, ProtocolPackage.ServerEncoding), phoneRechargeUI.L.f304472e, "");
                } catch (UnsupportedEncodingException e16) {
                    m2.n("MicroMsg.PhoneRechargeUI", e16, "", new Object[0]);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/PhoneRechargeUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
