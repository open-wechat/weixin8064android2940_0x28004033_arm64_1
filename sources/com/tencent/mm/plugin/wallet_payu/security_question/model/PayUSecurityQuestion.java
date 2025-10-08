package com.tencent.mm.plugin.wallet_payu.security_question.model;

import android.os.Parcel;
import android.os.Parcelable;
import qg4.d;

/* loaded from: classes10.dex */
public class PayUSecurityQuestion implements Parcelable {
    public static final Parcelable.Creator<PayUSecurityQuestion> CREATOR = new d();

    /* renamed from: d */
    public final String f171239d;

    /* renamed from: e */
    public final String f171240e;

    public PayUSecurityQuestion(String str, String str2) {
        this.f171239d = str;
        this.f171240e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f171239d);
        parcel.writeString(this.f171240e);
    }

    public PayUSecurityQuestion(Parcel parcel) {
        this.f171239d = parcel.readString();
        this.f171240e = parcel.readString();
    }
}
