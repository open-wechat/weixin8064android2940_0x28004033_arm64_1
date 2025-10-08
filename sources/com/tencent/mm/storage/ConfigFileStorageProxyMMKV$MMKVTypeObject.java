package com.tencent.mm.storage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public class ConfigFileStorageProxyMMKV$MMKVTypeObject implements Parcelable {
    public static final Parcelable.Creator<ConfigFileStorageProxyMMKV$MMKVTypeObject> CREATOR = new o2();

    /* renamed from: d, reason: collision with root package name */
    public final String f183220d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f183221e;

    public ConfigFileStorageProxyMMKV$MMKVTypeObject(String str, Object obj) {
        this.f183220d = str;
        if (obj instanceof LinkedHashMap) {
            this.f183221e = new p2(obj);
        } else {
            this.f183221e = obj;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("type = ");
        sb6.append(this.f183220d);
        sb6.append(" object = ");
        Object obj = this.f183221e;
        sb6.append(obj != null ? obj.toString() : "");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        try {
            parcel.writeString(this.f183220d);
            parcel.writeValue(this.f183221e);
        } catch (RuntimeException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConfigFileStorageProxyMMKV", e16, "", new Object[0]);
        }
    }

    public ConfigFileStorageProxyMMKV$MMKVTypeObject(Parcel parcel) {
        try {
            String string = parcel.readString();
            this.f183220d = string;
            try {
                if (!TextUtils.equals(string, HashMap.class.getSimpleName()) && !TextUtils.equals(string, HashSet.class.getSimpleName())) {
                    TextUtils.equals(string, LinkedHashMap.class.getSimpleName());
                }
                Object value = parcel.readValue(null);
                if (value instanceof p2) {
                    this.f183221e = ((p2) value).f183675d;
                } else {
                    this.f183221e = value;
                }
            } catch (Exception e16) {
                ql3.f.INSTANCE.idkeyStat(1041L, 44L, 1L, true);
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConfigFileStorageProxyMMKV", e16, "MMKVTypeObject readValue error", new Object[0]);
            }
        } catch (RuntimeException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConfigFileStorageProxyMMKV", e17, "", new Object[0]);
        }
    }
}
