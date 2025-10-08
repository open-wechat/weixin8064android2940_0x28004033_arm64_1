package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "kotlin.jvm.PlatformType", "data", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class o0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final o0 f75587a = new o0();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            m2.s("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "isReachMaxCount#MainProcess, data is null", null);
            return new IPCBoolean(false);
        }
        bundle.setClassLoader(WCBluetoothBackgroundApp.class.getClassLoader());
        WCBluetoothBackgroundApp wCBluetoothBackgroundApp = (WCBluetoothBackgroundApp) bundle.getParcelable("app");
        if (wCBluetoothBackgroundApp == null) {
            m2.s("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "isReachMaxCount#MainProcess, app is null", null);
            return new IPCBoolean(false);
        }
        int i16 = bundle.getInt("maxCount");
        HashSet hashSet = k0.f75580b;
        ph5.h0.z(hashSet, j0.f75575d);
        boolean z16 = true;
        if (hashSet.contains(wCBluetoothBackgroundApp)) {
            m2.j("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "canIEnableBackgroundSupport, backgroundApps contains me", null);
        } else {
            boolean z17 = i16 >= hashSet.size() + 1;
            m2.j("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "canIEnableBackgroundSupport, can: " + z17, null);
            z16 = z17;
        }
        return new IPCBoolean(z16);
    }
}
