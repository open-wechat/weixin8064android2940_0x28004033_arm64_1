package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.bluetooth.BluetoothAdapter;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h1 extends se.e {

    /* renamed from: u, reason: collision with root package name */
    public static volatile Boolean f76643u;

    static {
        try {
            m2.j("MicroMsg.TencentLocationManagerWxImp", "printBluetoothEnable open:%b", Boolean.valueOf(BluetoothAdapter.getDefaultAdapter().isEnabled()));
        } catch (Exception e16) {
            m2.n("MicroMsg.TencentLocationManagerWxImp", e16, "", new Object[0]);
            m2.j("MicroMsg.TencentLocationManagerWxImp", "printBluetoothEnable fail", null);
        }
        try {
            m2.j("MicroMsg.TencentLocationManagerWxImp", "isGPSEnable " + l2.a() + ", isNetworkEnable:" + l2.b(), null);
        } catch (Exception e17) {
            m2.n("MicroMsg.TencentLocationManagerWxImp", e17, "", new Object[0]);
        }
        m2.j("MicroMsg.TencentLocationManagerWxImp", "Imei:%s", vn.w0.g(true));
    }
}
