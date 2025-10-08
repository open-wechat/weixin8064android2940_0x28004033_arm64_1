package com.tencent.mm.plugin.appbrand.jsapi.address;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import w31.a;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/address/AddressSelectorContract$AddressNode", "Landroid/os/Parcelable;", "appbrand-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class AddressSelectorContract$AddressNode implements Parcelable {
    public static final Parcelable.Creator<AddressSelectorContract$AddressNode> CREATOR = new a();

    /* renamed from: d */
    public final String f74294d;

    /* renamed from: e */
    public final int f74295e;

    public AddressSelectorContract$AddressNode(String name, int i16) {
        o.g(name, "name");
        this.f74294d = name;
        this.f74295e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressSelectorContract$AddressNode)) {
            return false;
        }
        AddressSelectorContract$AddressNode addressSelectorContract$AddressNode = (AddressSelectorContract$AddressNode) obj;
        return o.b(this.f74294d, addressSelectorContract$AddressNode.f74294d) && this.f74295e == addressSelectorContract$AddressNode.f74295e;
    }

    public int hashCode() {
        return (this.f74294d.hashCode() * 31) + Integer.hashCode(this.f74295e);
    }

    public String toString() {
        return "AddressNode(name=" + this.f74294d + ", code=" + this.f74295e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f74294d);
        out.writeInt(this.f74295e);
    }
}
