package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/JsApiGamelifeManager$GetGameLifeRedCountData", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class JsApiGamelifeManager$GetGameLifeRedCountData implements Parcelable {
    public static final Parcelable.Creator<JsApiGamelifeManager$GetGameLifeRedCountData> CREATOR = new o5();

    /* renamed from: d */
    public final int f74101d;

    /* renamed from: e */
    public final String f74102e;

    /* renamed from: f */
    public final boolean f74103f;

    public JsApiGamelifeManager$GetGameLifeRedCountData(int i16, String errmsg, boolean z16) {
        kotlin.jvm.internal.o.g(errmsg, "errmsg");
        this.f74101d = i16;
        this.f74102e = errmsg;
        this.f74103f = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f74101d);
        out.writeString(this.f74102e);
        out.writeInt(this.f74103f ? 1 : 0);
    }
}
