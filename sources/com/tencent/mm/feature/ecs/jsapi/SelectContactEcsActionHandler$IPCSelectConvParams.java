package com.tencent.mm.feature.ecs.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zx.d0;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCSelectConvParams", "Landroid/os/Parcelable;", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class SelectContactEcsActionHandler$IPCSelectConvParams implements Parcelable {
    public static final Parcelable.Creator<SelectContactEcsActionHandler$IPCSelectConvParams> CREATOR = new d0();

    /* renamed from: d */
    public final String f62193d;

    public SelectContactEcsActionHandler$IPCSelectConvParams(String str) {
        this.f62193d = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SelectContactEcsActionHandler$IPCSelectConvParams) && o.b(this.f62193d, ((SelectContactEcsActionHandler$IPCSelectConvParams) obj).f62193d);
    }

    public int hashCode() {
        String str = this.f62193d;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "IPCSelectConvParams(blackList=" + this.f62193d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f62193d);
    }
}
