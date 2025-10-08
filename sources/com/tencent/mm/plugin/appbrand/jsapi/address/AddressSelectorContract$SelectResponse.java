package com.tencent.mm.plugin.appbrand.jsapi.address;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import w31.e;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/address/AddressSelectorContract$SelectResponse", "Landroid/os/Parcelable;", "appbrand-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class AddressSelectorContract$SelectResponse implements Parcelable {
    public static final Parcelable.Creator<AddressSelectorContract$SelectResponse> CREATOR = new e();

    /* renamed from: d */
    public final ArrayList f74299d;

    /* renamed from: e */
    public final int f74300e;

    public AddressSelectorContract$SelectResponse(ArrayList list, int i16) {
        o.g(list, "list");
        this.f74299d = list;
        this.f74300e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressSelectorContract$SelectResponse)) {
            return false;
        }
        AddressSelectorContract$SelectResponse addressSelectorContract$SelectResponse = (AddressSelectorContract$SelectResponse) obj;
        return o.b(this.f74299d, addressSelectorContract$SelectResponse.f74299d) && this.f74300e == addressSelectorContract$SelectResponse.f74300e;
    }

    public int hashCode() {
        return (this.f74299d.hashCode() * 31) + Integer.hashCode(this.f74300e);
    }

    public String toString() {
        return "SelectResponse(list=" + this.f74299d + ", postcode=" + this.f74300e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        ArrayList arrayList = this.f74299d;
        out.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AddressSelectorContract$AddressNode) it.next()).writeToParcel(out, i16);
        }
        out.writeInt(this.f74300e);
    }
}
