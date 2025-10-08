package com.tencent.mm.plugin.appbrand.appstorage;

import android.os.Parcel;
import android.text.TextUtils;

/* loaded from: classes8.dex */
public abstract class r1 {
    public static ICommLibReader a(Parcel parcel) {
        String string = parcel.readString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (ICommLibReader) parcel.readParcelable(Class.forName(string).getClassLoader());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.ICommLibReader.ParcelHelper", "readFromParcel e=%s", e16);
            return null;
        }
    }

    public static void b(ICommLibReader iCommLibReader, Parcel parcel, int i16) {
        if (iCommLibReader == null) {
            parcel.writeString(null);
        } else {
            parcel.writeString(iCommLibReader.getClass().getName());
            parcel.writeParcelable(iCommLibReader, i16);
        }
    }
}
