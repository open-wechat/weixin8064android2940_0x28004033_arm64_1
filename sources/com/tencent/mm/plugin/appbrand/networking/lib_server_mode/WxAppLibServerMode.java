package com.tencent.mm.plugin.appbrand.networking.lib_server_mode;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import la1.h;
import la1.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/networking/lib_server_mode/WxAppLibServerMode;", "Landroid/os/Parcelable;", "la1/j", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class WxAppLibServerMode implements Parcelable {

    /* renamed from: d */
    public final boolean f81123d;

    /* renamed from: e */
    public final j f81124e;

    /* renamed from: f */
    public static final WxAppLibServerMode f81122f = new WxAppLibServerMode(false, j.f297006f);
    public static final Parcelable.Creator<WxAppLibServerMode> CREATOR = new h();

    public WxAppLibServerMode(boolean z16, j reason) {
        o.g(reason, "reason");
        this.f81123d = z16;
        this.f81124e = reason;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxAppLibServerMode)) {
            return false;
        }
        WxAppLibServerMode wxAppLibServerMode = (WxAppLibServerMode) obj;
        return this.f81123d == wxAppLibServerMode.f81123d && this.f81124e == wxAppLibServerMode.f81124e;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f81123d) * 31) + this.f81124e.hashCode();
    }

    public String toString() {
        return "WxAppLibServerMode(switch:" + this.f81123d + ", reason:" + this.f81124e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeByte(this.f81123d ? (byte) 1 : (byte) 0);
        dest.writeInt(this.f81124e.f297009d);
    }
}
