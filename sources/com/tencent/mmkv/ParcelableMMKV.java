package com.tencent.mmkv;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import fb5.i;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class ParcelableMMKV implements Parcelable {
    public static final Parcelable.Creator<ParcelableMMKV> CREATOR = new i();

    /* renamed from: d, reason: collision with root package name */
    public final String f201795d;

    /* renamed from: e, reason: collision with root package name */
    public final int f201796e;

    /* renamed from: f, reason: collision with root package name */
    public final int f201797f;

    /* renamed from: g, reason: collision with root package name */
    public final String f201798g;

    public ParcelableMMKV(MMKV mmkv) {
        this.f201796e = -1;
        this.f201797f = -1;
        this.f201798g = null;
        this.f201795d = mmkv.mmapID();
        this.f201796e = mmkv.ashmemFD();
        this.f201797f = mmkv.ashmemMetaFD();
        this.f201798g = mmkv.cryptKey();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) throws IOException {
        try {
            parcel.writeString(this.f201795d);
            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(this.f201796e);
            ParcelFileDescriptor parcelFileDescriptorFromFd2 = ParcelFileDescriptor.fromFd(this.f201797f);
            int i17 = i16 | 1;
            parcelFileDescriptorFromFd.writeToParcel(parcel, i17);
            parcelFileDescriptorFromFd2.writeToParcel(parcel, i17);
            String str = this.f201798g;
            if (str != null) {
                parcel.writeString(str);
            }
        } catch (IOException unused) {
        }
    }

    public ParcelableMMKV(String str, int i16, int i17, String str2, i iVar) {
        this.f201796e = -1;
        this.f201797f = -1;
        this.f201798g = null;
        this.f201795d = str;
        this.f201796e = i16;
        this.f201797f = i17;
        this.f201798g = str2;
    }
}
