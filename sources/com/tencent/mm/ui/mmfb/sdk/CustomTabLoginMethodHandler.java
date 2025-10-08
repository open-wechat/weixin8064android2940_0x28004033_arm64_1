package com.tencent.mm.ui.mmfb.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* loaded from: classes10.dex */
public class CustomTabLoginMethodHandler extends WebLoginMethodHandler {
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new e();

    /* renamed from: f, reason: collision with root package name */
    public String f196023f;

    /* renamed from: g, reason: collision with root package name */
    public final String f196024g;

    /* renamed from: h, reason: collision with root package name */
    public final String f196025h;

    public CustomTabLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        this.f196025h = "";
        this.f196024g = new BigInteger(100, new Random()).toString(32);
        this.f196025h = "fb290293790992170://authorize";
    }

    public static Map b(Parcel parcel) {
        int i16 = parcel.readInt();
        if (i16 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i17 = 0; i17 < i16; i17++) {
            map.put(parcel.readString(), parcel.readString());
        }
        return map;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f196024g);
    }

    public CustomTabLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.f196025h = "";
        this.f196024g = parcel.readString();
    }
}
