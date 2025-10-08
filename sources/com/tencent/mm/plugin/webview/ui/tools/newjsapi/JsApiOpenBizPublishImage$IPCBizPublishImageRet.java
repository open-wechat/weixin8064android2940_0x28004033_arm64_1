package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenBizPublishImage$IPCBizPublishImageRet", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class JsApiOpenBizPublishImage$IPCBizPublishImageRet implements Parcelable {
    public static final Parcelable.Creator<JsApiOpenBizPublishImage$IPCBizPublishImageRet> CREATOR = new g5();

    /* renamed from: d, reason: collision with root package name */
    public final boolean f175825d;

    /* renamed from: e, reason: collision with root package name */
    public final String f175826e;

    /* renamed from: f, reason: collision with root package name */
    public final IPCString f175827f;

    public JsApiOpenBizPublishImage$IPCBizPublishImageRet(boolean z16, String errMsg, IPCString extraData) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        this.f175825d = z16;
        this.f175826e = errMsg;
        this.f175827f = extraData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiOpenBizPublishImage$IPCBizPublishImageRet)) {
            return false;
        }
        JsApiOpenBizPublishImage$IPCBizPublishImageRet jsApiOpenBizPublishImage$IPCBizPublishImageRet = (JsApiOpenBizPublishImage$IPCBizPublishImageRet) obj;
        return this.f175825d == jsApiOpenBizPublishImage$IPCBizPublishImageRet.f175825d && kotlin.jvm.internal.o.b(this.f175826e, jsApiOpenBizPublishImage$IPCBizPublishImageRet.f175826e) && kotlin.jvm.internal.o.b(this.f175827f, jsApiOpenBizPublishImage$IPCBizPublishImageRet.f175827f);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f175825d) * 31) + this.f175826e.hashCode()) * 31) + this.f175827f.hashCode();
    }

    public String toString() {
        return "IPCBizPublishImageRet(isSuc=" + this.f175825d + ", errMsg=" + this.f175826e + ", extraData=" + this.f175827f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f175825d ? 1 : 0);
        out.writeString(this.f175826e);
        out.writeParcelable(this.f175827f, i16);
    }
}
