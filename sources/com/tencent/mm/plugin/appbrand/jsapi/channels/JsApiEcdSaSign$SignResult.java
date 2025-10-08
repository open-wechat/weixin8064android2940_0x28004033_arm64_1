package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/channels/JsApiEcdSaSign$SignResult", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final /* data */ class JsApiEcdSaSign$SignResult implements Parcelable {
    public static final Parcelable.Creator<JsApiEcdSaSign$SignResult> CREATOR = new g();

    /* renamed from: d */
    public final String f75679d;

    /* renamed from: e */
    public final String f75680e;

    public JsApiEcdSaSign$SignResult(String signature, String suffix) {
        kotlin.jvm.internal.o.g(signature, "signature");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        this.f75679d = signature;
        this.f75680e = suffix;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiEcdSaSign$SignResult)) {
            return false;
        }
        JsApiEcdSaSign$SignResult jsApiEcdSaSign$SignResult = (JsApiEcdSaSign$SignResult) obj;
        return kotlin.jvm.internal.o.b(this.f75679d, jsApiEcdSaSign$SignResult.f75679d) && kotlin.jvm.internal.o.b(this.f75680e, jsApiEcdSaSign$SignResult.f75680e);
    }

    public int hashCode() {
        return (this.f75679d.hashCode() * 31) + this.f75680e.hashCode();
    }

    public String toString() {
        return "SignResult(signature=" + this.f75679d + ", suffix=" + this.f75680e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f75679d);
        out.writeString(this.f75680e);
    }
}
