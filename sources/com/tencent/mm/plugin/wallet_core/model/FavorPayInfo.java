package com.tencent.mm.plugin.wallet_core.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rf4.e0;

/* loaded from: classes10.dex */
public class FavorPayInfo implements Parcelable {
    public static final Parcelable.Creator<FavorPayInfo> CREATOR = new e0();

    /* renamed from: d */
    public String f169635d;

    /* renamed from: e */
    public int f169636e;

    /* renamed from: f */
    public String f169637f;

    /* renamed from: g */
    public String f169638g;

    /* renamed from: h */
    public String f169639h;

    /* renamed from: i */
    public List f169640i;

    public FavorPayInfo() {
        this.f169640i = new LinkedList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(String.format("FavorPayInfo %s isNeedBankPay %s needBankType %s defaultFavorCompId %s changeBankcardTips %s", this.f169635d, Integer.valueOf(this.f169636e), this.f169637f, this.f169638g, this.f169639h));
        if (this.f169640i != null) {
            stringBuffer.append("bind_serial_list :");
            Iterator it = this.f169640i.iterator();
            while (it.hasNext()) {
                stringBuffer.append(((String) it.next()) + ",");
            }
        }
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f169635d);
        parcel.writeInt(this.f169636e);
        parcel.writeString(this.f169637f);
        parcel.writeString(this.f169638g);
        parcel.writeString(this.f169639h);
        parcel.writeStringList(this.f169640i);
    }

    public FavorPayInfo(Parcel parcel) {
        this.f169640i = new LinkedList();
        this.f169635d = parcel.readString();
        this.f169636e = parcel.readInt();
        this.f169637f = parcel.readString();
        this.f169638g = parcel.readString();
        this.f169639h = parcel.readString();
        this.f169640i = parcel.createStringArrayList();
    }
}
