package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a1 implements Parcelable.Creator {
    public a1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        l1 l1Var;
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        k1 k1Var = l1.f75718e;
        int i16 = parcel.readInt();
        k1Var.getClass();
        l1[] l1VarArrValues = l1.values();
        int length = l1VarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                l1Var = null;
                break;
            }
            l1Var = l1VarArrValues[i17];
            if (i16 == l1Var.f75722d) {
                break;
            }
            i17++;
        }
        if (l1Var == null) {
            l1Var = l1.f75719f;
        }
        int i18 = parcel.readInt();
        String string = parcel.readString();
        if (string != null) {
            try {
                jSONObject = new JSONObject(string);
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.JsApiOpenChannelsActivity", "OpenFinderFeedResult#<init>, create JSONObject fail for " + string + " since " + e16, null);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        return new OpenFinderFeedResult(l1Var, i18, jSONObject);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OpenFinderFeedResult[i16];
    }
}
