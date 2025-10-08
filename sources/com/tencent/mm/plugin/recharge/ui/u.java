package com.tencent.mm.plugin.recharge.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* loaded from: classes13.dex */
public class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhoneRechargeUI f146008d;

    public u(PhoneRechargeUI phoneRechargeUI) {
        this.f146008d = phoneRechargeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        PhoneRechargeUI phoneRechargeUI = this.f146008d;
        me4.e eVar = phoneRechargeUI.H;
        if (!PhoneRechargeUI.M6(phoneRechargeUI, eVar.f304510f, eVar.f304511g, eVar.f304509e, "")) {
            try {
                PhoneRechargeUI.O6(phoneRechargeUI, URLDecoder.decode(phoneRechargeUI.H.f304508d, ProtocolPackage.ServerEncoding), phoneRechargeUI.H.f304509e, "");
            } catch (UnsupportedEncodingException e16) {
                m2.n("MicroMsg.PhoneRechargeUI", e16, "", new Object[0]);
            }
        }
        return false;
    }
}
