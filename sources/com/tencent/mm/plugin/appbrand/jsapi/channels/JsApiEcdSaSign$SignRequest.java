package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/channels/JsApiEcdSaSign$SignRequest", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final /* data */ class JsApiEcdSaSign$SignRequest implements Parcelable {
    public static final Parcelable.Creator<JsApiEcdSaSign$SignRequest> CREATOR = new f();

    /* renamed from: d */
    public final String f75678d;

    public JsApiEcdSaSign$SignRequest(String params) {
        kotlin.jvm.internal.o.g(params, "params");
        this.f75678d = params;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JsApiEcdSaSign$SignRequest) && kotlin.jvm.internal.o.b(this.f75678d, ((JsApiEcdSaSign$SignRequest) obj).f75678d);
    }

    public int hashCode() {
        return this.f75678d.hashCode();
    }

    public String toString() {
        return "SignRequest(params=" + this.f75678d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f75678d);
    }
}
