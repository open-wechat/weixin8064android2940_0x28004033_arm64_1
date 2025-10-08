package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class p3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        String string = parcel.readString();
        String string2 = parcel.readString();
        int i17 = parcel.readInt();
        String string3 = parcel.readString();
        l3 l3VarA = string3 != null ? l3.f85522f.a(string3) : null;
        String string4 = parcel.readString();
        long j16 = parcel.readLong();
        long j17 = parcel.readLong();
        String string5 = parcel.readString();
        try {
            jSONObject = new JSONObject(com.tencent.mm.plugin.appbrand.utils.j1.a(parcel.readString(), "{}"));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSONObjectParceler", "create JSONObject failure since " + e16, null);
            jSONObject = new JSONObject();
        }
        return new WxaPkgV8SnapshotInfo(i16, string, string2, i17, l3VarA, string4, j16, j17, string5, jSONObject, parcel.readInt() != 0, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WxaPkgV8SnapshotInfo[i16];
    }
}
