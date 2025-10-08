package com.tencent.mm.plugin.appbrand.jsapi.address;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import w31.c;
import w31.d;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/address/AddressSelectorContract$SelectRequest", "Landroid/os/Parcelable;", "appbrand-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class AddressSelectorContract$SelectRequest implements Parcelable {
    public static final Parcelable.Creator<AddressSelectorContract$SelectRequest> CREATOR = new d();

    /* renamed from: d */
    public final c f74296d;

    /* renamed from: e */
    public final ArrayList f74297e;

    /* renamed from: f */
    public final boolean f74298f;

    public AddressSelectorContract$SelectRequest(c mode, ArrayList arrayList, boolean z16) {
        o.g(mode, "mode");
        this.f74296d = mode;
        this.f74297e = arrayList;
        this.f74298f = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressSelectorContract$SelectRequest)) {
            return false;
        }
        AddressSelectorContract$SelectRequest addressSelectorContract$SelectRequest = (AddressSelectorContract$SelectRequest) obj;
        return this.f74296d == addressSelectorContract$SelectRequest.f74296d && o.b(this.f74297e, addressSelectorContract$SelectRequest.f74297e) && this.f74298f == addressSelectorContract$SelectRequest.f74298f;
    }

    public int hashCode() {
        int iHashCode = this.f74296d.hashCode() * 31;
        ArrayList arrayList = this.f74297e;
        return ((iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + Boolean.hashCode(this.f74298f);
    }

    public String toString() {
        return "SelectRequest(mode=" + this.f74296d + ", current=" + this.f74297e + ", autoLocation=" + this.f74298f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        c cVar = this.f74296d;
        o.g(cVar, "<this>");
        out.writeInt(cVar.ordinal());
        out.writeStringList(this.f74297e);
        out.writeInt(this.f74298f ? 1 : 0);
    }
}
