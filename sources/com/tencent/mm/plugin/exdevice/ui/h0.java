package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.storage.e9;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.io.IOException;
import java.util.ArrayList;
import wq4.i70;
import wq4.uc4;
import wq4.ul3;

/* loaded from: classes7.dex */
public class h0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceBindDeviceUI f93927d;

    public h0(ExdeviceBindDeviceUI exdeviceBindDeviceUI) {
        this.f93927d = exdeviceBindDeviceUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        int headerViewsCount = i16 - ((ListView) adapterView).getHeaderViewsCount();
        ExdeviceBindDeviceUI exdeviceBindDeviceUI = this.f93927d;
        t0 item = exdeviceBindDeviceUI.f93653f.getItem(headerViewsCount);
        if (item.f94124f.f411731w != 0) {
            exdeviceBindDeviceUI.getClass();
            Intent intent = new Intent(exdeviceBindDeviceUI, (Class<?>) ExdeviceDeviceProfileUI.class);
            ul3 ul3Var = item.f94124f;
            intent.putExtra("device_mac", ul3Var.f411717f);
            intent.putExtra("device_brand_name", ul3Var.f411715d);
            intent.putExtra("device_desc", ul3Var.f411728t);
            intent.putExtra("device_title", ul3Var.f411727s);
            intent.putExtra("device_icon_url", ul3Var.f411725q);
            intent.putExtra("device_alias", ul3Var.f411724p);
            intent.putExtra("device_jump_url", ul3Var.f411726r);
            intent.putExtra("bind_ticket", item.f94125g);
            intent.putExtra("device_type", item.f94123e.f410856d);
            intent.putExtra(TPDownloadProxyEnum.USER_DEVICE_ID, item.f94123e.f410857e);
            intent.putExtra("hide_device_panel", true);
            intent.putExtra("subscribe_flag", 0);
            p0 p0Var = item.f94120b;
            if (p0Var == p0.CONNECT_PROTO_TYPE_BLUE) {
                intent.putExtra("device_ble_simple_proto", ul3Var.f411732x);
            } else if (p0Var != p0.CONNECT_PROTO_TYPE_WIFI) {
                nh5.a.g(null, false);
            }
            exdeviceBindDeviceUI.startActivityForResult(intent, 0);
        } else {
            exdeviceBindDeviceUI.getClass();
            uc4 uc4Var = item.f94126h;
            if (uc4Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceBindDeviceUI", "Device.contact == null", null);
            } else {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(yy0.j1.g(uc4Var.f411507d), true);
                Intent intent2 = new Intent();
                intent2.putExtra(TPDownloadProxyEnum.USER_DEVICE_ID, item.f94123e.f410857e);
                intent2.putExtra("device_type", item.f94123e.f410856d);
                intent2.putExtra("Contact_User", yy0.j1.g(uc4Var.f411507d));
                intent2.putExtra("Contact_Scene", uc4Var.f411534x);
                intent2.putExtra("KIsHardDevice", true);
                intent2.putExtra("KHardDeviceBindTicket", item.f94125g);
                if (d3VarN != null) {
                    if (!d3VarN.u2()) {
                        intent2.putExtra("Contact_Alias", uc4Var.f411506J);
                        intent2.putExtra("Contact_Nick", uc4Var.f411508e.f406577d);
                        intent2.putExtra("Contact_Signature", uc4Var.A);
                        intent2.putExtra("Contact_RegionCode", e9.q(uc4Var.S, uc4Var.f411537y, uc4Var.f411540z));
                        intent2.putExtra("Contact_Sex", uc4Var.f411511h);
                        intent2.putExtra("Contact_VUser_Info", uc4Var.E);
                        intent2.putExtra("Contact_VUser_Info_Flag", uc4Var.D);
                        intent2.putExtra("Contact_KWeibo_flag", uc4Var.M);
                        intent2.putExtra("Contact_KWeibo", uc4Var.H);
                        intent2.putExtra("Contact_KWeiboNick", uc4Var.L);
                        i70 i70Var = uc4Var.W;
                        if (i70Var != null) {
                            try {
                                intent2.putExtra("Contact_customInfo", i70Var.toByteArray());
                            } catch (IOException e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ExdeviceBindDeviceUI", e16, "", new Object[0]);
                            }
                        }
                    }
                    oq4.l.j(exdeviceBindDeviceUI.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceUI$4", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
