package com.tencent.mm.plugin.wallet.api;

import android.os.Parcel;
import android.os.Parcelable;
import ge4.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/wallet/api/JsApiRequestWCPayRealnameVerifyParameter;", "Landroid/os/Parcelable;", "wallet-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiRequestWCPayRealnameVerifyParameter implements Parcelable {
    public static final Parcelable.Creator<JsApiRequestWCPayRealnameVerifyParameter> CREATOR = new c();

    /* renamed from: d */
    public final String f167528d;

    /* renamed from: e */
    public final String f167529e;

    public JsApiRequestWCPayRealnameVerifyParameter(String scene, String token) {
        o.g(scene, "scene");
        o.g(token, "token");
        this.f167528d = scene;
        this.f167529e = token;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiRequestWCPayRealnameVerifyParameter)) {
            return false;
        }
        JsApiRequestWCPayRealnameVerifyParameter jsApiRequestWCPayRealnameVerifyParameter = (JsApiRequestWCPayRealnameVerifyParameter) obj;
        return o.b(this.f167528d, jsApiRequestWCPayRealnameVerifyParameter.f167528d) && o.b(this.f167529e, jsApiRequestWCPayRealnameVerifyParameter.f167529e);
    }

    public int hashCode() {
        return (this.f167528d.hashCode() * 31) + this.f167529e.hashCode();
    }

    public String toString() {
        return "JsApiRequestWCPayRealnameVerifyParameter(scene=" + this.f167528d + ", token=" + this.f167529e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f167528d);
        out.writeString(this.f167529e);
    }
}
