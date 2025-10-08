package com.tencent.mm.msgsubscription;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lw0.c;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/msgsubscription/SubscribeMsgRequestResult;", "Landroid/os/Parcelable;", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class SubscribeMsgRequestResult implements Parcelable {
    public static final Parcelable.Creator<SubscribeMsgRequestResult> CREATOR = new c();

    /* renamed from: d */
    public final boolean f67661d;

    /* renamed from: e */
    public final String f67662e;

    /* renamed from: f */
    public final String f67663f;

    /* renamed from: g */
    public final int f67664g;

    /* renamed from: h */
    public final ArrayList f67665h;

    /* renamed from: i */
    public final boolean f67666i;

    /* renamed from: m */
    public final boolean f67667m;

    /* renamed from: n */
    public final WordingInfo f67668n;

    /* renamed from: o */
    public boolean f67669o;

    /* renamed from: p */
    public final boolean f67670p;

    /* renamed from: q */
    public final boolean f67671q;

    /* renamed from: r */
    public final byte[] f67672r;

    /* renamed from: s */
    public final int f67673s;

    /* renamed from: t */
    public final ShowInfo f67674t;

    /* renamed from: u */
    public final String f67675u;

    /* renamed from: v */
    public final String f67676v;

    /* renamed from: w */
    public final int f67677w;

    /* renamed from: x */
    public final String f67678x;

    /* renamed from: y */
    public final boolean f67679y;

    /* renamed from: z */
    public final String f67680z;

    public SubscribeMsgRequestResult(boolean z16, String appIconUrl, String appName, int i16, ArrayList subscribeMsgItems, boolean z17, boolean z18, WordingInfo wordingInfo, boolean z19, boolean z26, boolean z27, byte[] buffer, int i17, ShowInfo showInfo, String str, String str2, int i18, String wxaErrorMessage, boolean z28, String extData) {
        o.g(appIconUrl, "appIconUrl");
        o.g(appName, "appName");
        o.g(subscribeMsgItems, "subscribeMsgItems");
        o.g(buffer, "buffer");
        o.g(wxaErrorMessage, "wxaErrorMessage");
        o.g(extData, "extData");
        this.f67661d = z16;
        this.f67662e = appIconUrl;
        this.f67663f = appName;
        this.f67664g = i16;
        this.f67665h = subscribeMsgItems;
        this.f67666i = z17;
        this.f67667m = z18;
        this.f67668n = wordingInfo;
        this.f67669o = z19;
        this.f67670p = z26;
        this.f67671q = z27;
        this.f67672r = buffer;
        this.f67673s = i17;
        this.f67674t = showInfo;
        this.f67675u = str;
        this.f67676v = str2;
        this.f67677w = i18;
        this.f67678x = wxaErrorMessage;
        this.f67679y = z28;
        this.f67680z = extData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("SubscribeMsgRequestResult(alwaysChosenStatus=");
        sb6.append(this.f67661d);
        sb6.append(", appIconUrl='");
        sb6.append(this.f67662e);
        sb6.append("', appName='");
        sb6.append(this.f67663f);
        sb6.append("', cacheMaxSize=");
        sb6.append(this.f67664g);
        sb6.append(", subscribeMsgItems=");
        sb6.append(this.f67665h);
        sb6.append(", notShowAlways=");
        sb6.append(this.f67666i);
        sb6.append(", notShowReject=");
        sb6.append(this.f67667m);
        sb6.append(", wordingInfo=");
        sb6.append(this.f67668n);
        sb6.append(", isOpened=");
        sb6.append(this.f67669o);
        sb6.append(", showEntry=");
        sb6.append(this.f67670p);
        sb6.append(", buffer=");
        String string = Arrays.toString(this.f67672r);
        o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", showStyle=");
        sb6.append(this.f67673s);
        sb6.append(", showInfo=");
        sb6.append(this.f67674t);
        sb6.append(", mainDescription=");
        sb6.append(this.f67675u);
        sb6.append(", subDescription=");
        sb6.append(this.f67676v);
        sb6.append(", wxaErrorCode=");
        sb6.append(this.f67677w);
        sb6.append(", wxaErrorMessage='");
        sb6.append(this.f67678x);
        sb6.append("', wxaUserCancel=");
        sb6.append(this.f67679y);
        sb6.append(", extData='");
        sb6.append(this.f67680z);
        sb6.append("')");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeByte(this.f67661d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f67662e);
        parcel.writeString(this.f67663f);
        parcel.writeInt(this.f67664g);
        parcel.writeParcelable(this.f67668n, i16);
        parcel.writeList(this.f67665h);
        parcel.writeByte(this.f67666i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f67669o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f67670p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f67671q ? (byte) 1 : (byte) 0);
        byte[] bArr = this.f67672r;
        parcel.writeInt(bArr.length);
        parcel.writeByteArray(bArr);
        parcel.writeInt(this.f67673s);
        parcel.writeParcelable(this.f67674t, i16);
        String str = this.f67675u;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = this.f67676v;
        parcel.writeString(str2 != null ? str2 : "");
        parcel.writeInt(this.f67677w);
        parcel.writeString(this.f67678x);
        parcel.writeByte(this.f67679y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f67667m ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f67680z);
    }

    public SubscribeMsgRequestResult(Parcel parcel) {
        o.g(parcel, "parcel");
        this.f67661d = parcel.readByte() != 0;
        String string = parcel.readString();
        this.f67662e = string == null ? "" : string;
        String string2 = parcel.readString();
        this.f67663f = string2 == null ? "" : string2;
        this.f67664g = parcel.readInt();
        this.f67668n = (WordingInfo) parcel.readParcelable(WordingInfo.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, SubscribeMsgTmpItem.class.getClassLoader());
        this.f67665h = arrayList;
        this.f67666i = parcel.readByte() != 0;
        this.f67669o = parcel.readByte() != 0;
        this.f67670p = parcel.readByte() != 0;
        this.f67671q = parcel.readByte() != 0;
        byte[] bArr = new byte[parcel.readInt()];
        this.f67672r = bArr;
        parcel.readByteArray(bArr);
        this.f67673s = parcel.readInt();
        this.f67674t = (ShowInfo) parcel.readParcelable(ShowInfo.class.getClassLoader());
        String string3 = parcel.readString();
        this.f67675u = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.f67676v = string4 == null ? "" : string4;
        this.f67677w = parcel.readInt();
        String string5 = parcel.readString();
        this.f67678x = string5 == null ? "" : string5;
        this.f67679y = parcel.readByte() != 0;
        this.f67667m = parcel.readByte() != 0;
        String string6 = parcel.readString();
        this.f67680z = string6 != null ? string6 : "";
    }
}
