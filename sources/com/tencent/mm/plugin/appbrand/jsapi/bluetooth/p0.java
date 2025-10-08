package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Landroid/os/Bundle;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class p0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f75588d = new p0();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            m2.s("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "record#MainProcess, data is null", null);
            return;
        }
        bundle.setClassLoader(WCBluetoothBackgroundApp.class.getClassLoader());
        boolean z16 = bundle.getBoolean("enable");
        WCBluetoothBackgroundApp wCBluetoothBackgroundApp = (WCBluetoothBackgroundApp) bundle.getParcelable("app");
        if (wCBluetoothBackgroundApp == null) {
            m2.s("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "record#MainProcess, app is null", null);
            return;
        }
        wCBluetoothBackgroundApp.toString();
        if (z16) {
            synchronized (k0.f75579a) {
                k0.f75580b.add(wCBluetoothBackgroundApp);
            }
        } else {
            synchronized (k0.f75579a) {
                k0.f75580b.remove(wCBluetoothBackgroundApp);
            }
        }
    }
}
