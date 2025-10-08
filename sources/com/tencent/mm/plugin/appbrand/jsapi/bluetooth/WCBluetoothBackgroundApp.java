package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/bluetooth/WCBluetoothBackgroundApp;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final /* data */ class WCBluetoothBackgroundApp implements Parcelable {
    public static final Parcelable.Creator<WCBluetoothBackgroundApp> CREATOR = new i0();

    /* renamed from: d */
    public final String f75540d;

    /* renamed from: e */
    public final int f75541e;

    public WCBluetoothBackgroundApp(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f75540d = appId;
        this.f75541e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WCBluetoothBackgroundApp)) {
            return false;
        }
        WCBluetoothBackgroundApp wCBluetoothBackgroundApp = (WCBluetoothBackgroundApp) obj;
        return kotlin.jvm.internal.o.b(this.f75540d, wCBluetoothBackgroundApp.f75540d) && this.f75541e == wCBluetoothBackgroundApp.f75541e;
    }

    public int hashCode() {
        return (this.f75540d.hashCode() * 31) + Integer.hashCode(this.f75541e);
    }

    public String toString() {
        return "WCBluetoothBackgroundApp(appId=" + this.f75540d + ", versionType=" + this.f75541e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f75540d);
        out.writeInt(this.f75541e);
    }
}
