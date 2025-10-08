package com.tencent.mm.feature.chatbot;

import android.os.Parcel;
import android.os.Parcelable;
import bw.e1;

/* loaded from: classes7.dex */
public class IChatBotAgreement$AgreementInfo implements Parcelable {
    public static final Parcelable.Creator<IChatBotAgreement$AgreementInfo> CREATOR = new e1();

    /* renamed from: d, reason: collision with root package name */
    public final int f62168d;

    /* renamed from: e, reason: collision with root package name */
    public final String f62169e;

    /* renamed from: f, reason: collision with root package name */
    public final String f62170f;

    /* renamed from: g, reason: collision with root package name */
    public final int f62171g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f62172h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f62173i;

    public IChatBotAgreement$AgreementInfo(int i16, String str, String str2, int i17, boolean z16, boolean z17) {
        this.f62168d = i16;
        this.f62169e = str;
        this.f62170f = str2;
        this.f62171g = i17;
        this.f62172h = z16;
        this.f62173i = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f62168d);
        parcel.writeString(this.f62169e);
        parcel.writeString(this.f62170f);
        parcel.writeInt(this.f62171g);
        parcel.writeInt(this.f62172h ? 1 : 0);
        parcel.writeInt(this.f62173i ? 1 : 0);
    }

    public IChatBotAgreement$AgreementInfo(Parcel parcel) {
        this.f62168d = parcel.readInt();
        this.f62169e = parcel.readString();
        this.f62170f = parcel.readString();
        this.f62171g = parcel.readInt();
        this.f62172h = parcel.readInt() != 0;
        this.f62173i = parcel.readInt() != 0;
    }
}
