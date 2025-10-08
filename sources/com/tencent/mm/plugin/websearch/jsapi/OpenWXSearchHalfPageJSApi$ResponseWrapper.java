package com.tencent.mm.plugin.websearch.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vh4.s;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/websearch/jsapi/OpenWXSearchHalfPageJSApi$ResponseWrapper", "Landroid/os/Parcelable;", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class OpenWXSearchHalfPageJSApi$ResponseWrapper implements Parcelable {
    public static final Parcelable.Creator<OpenWXSearchHalfPageJSApi$ResponseWrapper> CREATOR = new s();

    /* renamed from: d */
    public final Map f171553d;

    public OpenWXSearchHalfPageJSApi$ResponseWrapper(Map urlParams) {
        o.g(urlParams, "urlParams");
        this.f171553d = urlParams;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OpenWXSearchHalfPageJSApi$ResponseWrapper) && o.b(this.f171553d, ((OpenWXSearchHalfPageJSApi$ResponseWrapper) obj).f171553d);
    }

    public int hashCode() {
        return this.f171553d.hashCode();
    }

    public String toString() {
        return "ResponseWrapper(urlParams=" + this.f171553d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        Map map = this.f171553d;
        out.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            out.writeString((String) entry.getKey());
            out.writeString((String) entry.getValue());
        }
    }
}
