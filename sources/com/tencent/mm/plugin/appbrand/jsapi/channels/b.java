package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b implements Parcelable.Creator {
    public b(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        String string = parcel.readString();
        JSONObject jSONObject = null;
        if (string != null) {
            try {
                jSONObject = new JSONObject(string);
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCommon", "EnterFinderResult#<init>, create JSONObject fail for " + string + " since " + e16, null);
            }
        }
        return new EnterFinderResult(i16, jSONObject);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new EnterFinderResult[i16];
    }
}
