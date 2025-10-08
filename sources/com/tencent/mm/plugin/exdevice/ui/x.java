package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceBindDeviceGuideUI f94171d;

    public x(ExdeviceBindDeviceGuideUI exdeviceBindDeviceGuideUI) {
        this.f94171d = exdeviceBindDeviceGuideUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        ExdeviceBindDeviceGuideUI exdeviceBindDeviceGuideUI = this.f94171d;
        intent.putExtra("device_scan_mode", exdeviceBindDeviceGuideUI.f93641q);
        intent.putExtra("device_scan_conn_proto", exdeviceBindDeviceGuideUI.f93642r);
        intent.putExtra(TPDownloadProxyEnum.USER_DEVICE_ID, exdeviceBindDeviceGuideUI.f93643s);
        intent.putExtra("device_type", exdeviceBindDeviceGuideUI.f93644t);
        intent.putExtra("device_title", exdeviceBindDeviceGuideUI.f93645u);
        intent.putExtra("device_desc", exdeviceBindDeviceGuideUI.f93646v);
        intent.putExtra("device_icon_url", exdeviceBindDeviceGuideUI.f93647w);
        intent.putExtra("device_category_id", exdeviceBindDeviceGuideUI.f93648x);
        intent.putExtra("device_brand_name", exdeviceBindDeviceGuideUI.f93649y);
        intent.putExtra("bind_ticket", exdeviceBindDeviceGuideUI.f93650z);
        intent.putExtra("device_ble_simple_proto", exdeviceBindDeviceGuideUI.A);
        intent.putExtra("encryptKey", exdeviceBindDeviceGuideUI.C);
        intent.putExtra("jumpToBindDevice", true);
        boolean z16 = exdeviceBindDeviceGuideUI.E;
        if (z16 && !exdeviceBindDeviceGuideUI.D) {
            oq4.l.j(exdeviceBindDeviceGuideUI.getContext(), "exdevice", ".ui.ExdeviceBindDeviceUI", intent, null);
        } else if (exdeviceBindDeviceGuideUI.D && !z16) {
            intent.putExtra("exdevice_airkiss_open_type", 2);
            oq4.l.j(exdeviceBindDeviceGuideUI.getContext(), "exdevice", ".ui.ExdeviceConnectWifiUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceBindDeviceGuideUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
