package com.tencent.mm.ui.widget.snackbar;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: classes9.dex */
class Snack implements Parcelable {
    public static final Parcelable.Creator<Snack> CREATOR = new a();

    /* renamed from: d */
    public final String f199039d;

    /* renamed from: e */
    public final String f199040e;

    /* renamed from: f */
    public final int f199041f;

    /* renamed from: g */
    public final Parcelable f199042g;

    /* renamed from: h */
    public final int f199043h;

    /* renamed from: i */
    public final int f199044i;

    /* renamed from: m */
    public final int f199045m;

    /* renamed from: n */
    public final View f199046n;

    public Snack(String str, String str2, int i16, Parcelable parcelable, int i17, int i18, int i19, View view) {
        this.f199039d = str;
        this.f199040e = str2;
        this.f199041f = i16;
        this.f199042g = parcelable;
        this.f199043h = i17;
        this.f199044i = i18;
        this.f199045m = i19;
        this.f199046n = view;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f199039d);
        parcel.writeString(this.f199040e);
        parcel.writeInt(this.f199041f);
        parcel.writeParcelable(this.f199042g, 0);
        parcel.writeInt(this.f199043h);
        parcel.writeInt(this.f199044i);
        parcel.writeInt(this.f199045m);
    }

    public Snack(Parcel parcel) {
        this.f199039d = parcel.readString();
        this.f199040e = parcel.readString();
        this.f199041f = parcel.readInt();
        this.f199042g = parcel.readParcelable(parcel.getClass().getClassLoader());
        this.f199043h = (short) parcel.readInt();
        this.f199044i = parcel.readInt();
        this.f199045m = parcel.readInt();
    }
}
