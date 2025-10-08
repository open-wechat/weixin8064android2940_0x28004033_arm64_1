package com.tencent.mm.plugin.order.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import ud3.s;

/* loaded from: classes10.dex */
public class ProductSectionItem implements Parcelable {
    public static final Parcelable.Creator<ProductSectionItem> CREATER = new s();

    /* renamed from: d, reason: collision with root package name */
    public String f144008d;

    /* renamed from: e, reason: collision with root package name */
    public String f144009e;

    /* renamed from: f, reason: collision with root package name */
    public List f144010f;

    /* renamed from: g, reason: collision with root package name */
    public int f144011g;

    /* renamed from: h, reason: collision with root package name */
    public String f144012h;

    /* renamed from: i, reason: collision with root package name */
    public String f144013i;

    /* renamed from: m, reason: collision with root package name */
    public String f144014m;

    /* renamed from: n, reason: collision with root package name */
    public int f144015n;

    public static class Skus implements Parcelable {
        public static final Parcelable.Creator<Skus> CREATER = new b();

        /* renamed from: d, reason: collision with root package name */
        public String f144016d;

        /* renamed from: e, reason: collision with root package name */
        public String f144017e;

        public Skus(Parcel parcel) {
            this.f144016d = parcel.readString();
            this.f144017e = parcel.readString();
        }

        public static String a(List list) {
            if (list == null || list.size() == 0) {
                return "";
            }
            StringBuilder sb6 = new StringBuilder();
            for (int i16 = 0; i16 < list.size(); i16++) {
                Skus skus = (Skus) list.get(i16);
                if (i16 != 0) {
                    sb6.append("\u3001");
                }
                sb6.append(skus.f144017e);
            }
            return sb6.toString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f144016d);
            parcel.writeString(this.f144017e);
        }
    }

    public ProductSectionItem(Parcel parcel) {
        this.f144008d = parcel.readString();
        this.f144009e = parcel.readString();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            this.f144010f = new ArrayList();
            for (int i17 = 0; i17 < i16; i17++) {
                Skus skus = new Skus();
                skus.f144016d = parcel.readString();
                skus.f144017e = parcel.readString();
                this.f144010f.add(skus);
            }
        }
        this.f144011g = parcel.readInt();
        this.f144012h = parcel.readString();
        this.f144013i = parcel.readString();
        this.f144014m = parcel.readString();
        this.f144015n = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f144008d);
        parcel.writeString(this.f144009e);
        List list = this.f144010f;
        if (list != null) {
            parcel.writeInt(list.size());
            for (int i17 = 0; i17 < this.f144010f.size(); i17++) {
                Skus skus = (Skus) this.f144010f.get(i17);
                parcel.writeString(skus.f144016d);
                parcel.writeString(skus.f144017e);
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f144011g);
        parcel.writeString(this.f144012h);
        parcel.writeString(this.f144013i);
        parcel.writeString(this.f144014m);
        parcel.writeInt(this.f144015n);
    }
}
