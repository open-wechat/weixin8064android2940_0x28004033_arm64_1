package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.tencentmap.mapsdk.map.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.TencentMapInitializer;

@cv4.b
/* loaded from: classes11.dex */
public class x extends bv4.w implements c13.g {
    public static SoSoMapView aa(Context context) {
        SoSoMapView soSoMapView;
        boolean zEqualsIgnoreCase = "CN".equalsIgnoreCase((String) rg0.j1.u().d().l(274436, null));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MapFactoryImp", "chinaReg:%b", Boolean.valueOf(zEqualsIgnoreCase));
        boolean z16 = !zEqualsIgnoreCase;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MapFactoryImp", "isOverseasUser:%b", Boolean.valueOf(z16));
        TencentMapInitializer.setAgreePrivacy(true);
        if (z16) {
            TencentMapOptions tencentMapOptions = new TencentMapOptions();
            tencentMapOptions.setServiceProtocol(1, Integer.valueOf(R.raw.sdk_protocol));
            soSoMapView = new SoSoMapView(context, tencentMapOptions);
        } else {
            soSoMapView = new SoSoMapView(context);
        }
        soSoMapView.setId(R.id.ghr);
        return soSoMapView;
    }
}
