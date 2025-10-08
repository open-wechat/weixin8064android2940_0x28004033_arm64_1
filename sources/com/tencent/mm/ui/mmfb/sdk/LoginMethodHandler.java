package com.tencent.mm.ui.mmfb.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
abstract class LoginMethodHandler implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public Map f196048d;

    /* renamed from: e, reason: collision with root package name */
    public LoginClient f196049e;

    public LoginMethodHandler(LoginClient loginClient) {
        this.f196049e = loginClient;
    }

    public static void a(Parcel parcel, Map map) {
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeString((String) entry.getValue());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        a(parcel, this.f196048d);
    }

    public LoginMethodHandler(Parcel parcel) {
        HashMap map;
        int i16 = parcel.readInt();
        if (i16 < 0) {
            map = null;
        } else {
            HashMap map2 = new HashMap();
            for (int i17 = 0; i17 < i16; i17++) {
                map2.put(parcel.readString(), parcel.readString());
            }
            map = map2;
        }
        this.f196048d = map;
    }
}
