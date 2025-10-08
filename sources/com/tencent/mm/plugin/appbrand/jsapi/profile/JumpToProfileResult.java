package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/profile/JumpToProfileResult;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class JumpToProfileResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<JumpToProfileResult> CREATOR = new x();

    /* renamed from: d */
    public final z f77877d;

    /* renamed from: e */
    public final String f77878e;

    public JumpToProfileResult(z type, String errMsg) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f77877d = type;
        this.f77878e = errMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JumpToProfileResult)) {
            return false;
        }
        JumpToProfileResult jumpToProfileResult = (JumpToProfileResult) obj;
        return this.f77877d == jumpToProfileResult.f77877d && kotlin.jvm.internal.o.b(this.f77878e, jumpToProfileResult.f77878e);
    }

    public int hashCode() {
        return (this.f77877d.hashCode() * 31) + this.f77878e.hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
    }

    public String toString() {
        return "JumpToProfileResult(type=" + this.f77877d + ", errMsg=" + this.f77878e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        z zVar = this.f77877d;
        kotlin.jvm.internal.o.g(zVar, "<this>");
        out.writeInt(zVar.f77950d);
        out.writeString(this.f77878e);
    }
}
