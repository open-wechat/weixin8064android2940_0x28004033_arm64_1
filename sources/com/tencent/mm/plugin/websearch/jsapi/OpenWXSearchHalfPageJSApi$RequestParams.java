package com.tencent.mm.plugin.websearch.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vh4.r;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/websearch/jsapi/OpenWXSearchHalfPageJSApi$RequestParams", "Landroid/os/Parcelable;", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class OpenWXSearchHalfPageJSApi$RequestParams implements Parcelable {
    public static final Parcelable.Creator<OpenWXSearchHalfPageJSApi$RequestParams> CREATOR = new r();

    /* renamed from: d */
    public final int f171551d;

    /* renamed from: e */
    public final int f171552e;

    public OpenWXSearchHalfPageJSApi$RequestParams(int i16, int i17) {
        this.f171551d = i16;
        this.f171552e = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenWXSearchHalfPageJSApi$RequestParams)) {
            return false;
        }
        OpenWXSearchHalfPageJSApi$RequestParams openWXSearchHalfPageJSApi$RequestParams = (OpenWXSearchHalfPageJSApi$RequestParams) obj;
        return this.f171551d == openWXSearchHalfPageJSApi$RequestParams.f171551d && this.f171552e == openWXSearchHalfPageJSApi$RequestParams.f171552e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f171551d) * 31) + Integer.hashCode(this.f171552e);
    }

    public String toString() {
        return "RequestParams(scene=" + this.f171551d + ", type=" + this.f171552e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f171551d);
        out.writeInt(this.f171552e);
    }
}
