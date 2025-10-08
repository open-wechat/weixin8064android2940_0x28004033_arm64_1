package com.tencent.mm.openim.api;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.tencent.mm.openim.model.IOpenIMKefuConfirmController$ConfirmResultReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import mx0.k0;
import wq4.k4;

/* loaded from: classes7.dex */
public class OpenIMKefuStartConversationRequest implements Parcelable {
    public static final Parcelable.Creator<OpenIMKefuStartConversationRequest> CREATOR = new k0();

    /* renamed from: d, reason: collision with root package name */
    public Context f68085d;

    /* renamed from: e, reason: collision with root package name */
    public long f68086e;

    /* renamed from: f, reason: collision with root package name */
    public int f68087f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f68088g;

    /* renamed from: h, reason: collision with root package name */
    public int f68089h;

    /* renamed from: i, reason: collision with root package name */
    public k4 f68090i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f68091m;

    /* renamed from: n, reason: collision with root package name */
    public final ResultReceiver f68092n;

    /* renamed from: o, reason: collision with root package name */
    public ResultReceiver f68093o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f68094p;

    /* renamed from: q, reason: collision with root package name */
    public String f68095q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f68096r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f68097s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f68098t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f68099u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f68100v;

    /* renamed from: w, reason: collision with root package name */
    public Intent f68101w;

    /* renamed from: x, reason: collision with root package name */
    public final Intent f68102x;

    /* renamed from: y, reason: collision with root package name */
    public String f68103y;

    public OpenIMKefuStartConversationRequest() {
        this.f68085d = null;
        this.f68086e = 0L;
        this.f68088g = false;
        this.f68091m = false;
        this.f68094p = false;
        this.f68095q = "";
        this.f68100v = true;
        this.f68102x = new Intent();
        this.f68103y = "";
        this.f68089h = 2;
        this.f68096r = false;
        this.f68097s = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        Object[] objArr = new Object[11];
        objArr[0] = Integer.valueOf(this.f68087f);
        objArr[1] = Boolean.valueOf(this.f68088g);
        k4 k4Var = this.f68090i;
        objArr[2] = k4Var != null ? k4Var.f402867d : "null";
        objArr[3] = Integer.valueOf(this.f68089h);
        objArr[4] = Boolean.valueOf(this.f68096r);
        objArr[5] = Boolean.valueOf(this.f68097s);
        k4 k4Var2 = this.f68090i;
        objArr[6] = k4Var2 != null ? k4Var2.f402871h : "null";
        objArr[7] = Boolean.valueOf(this.f68100v);
        objArr[8] = Boolean.valueOf(this.f68091m);
        objArr[9] = Boolean.valueOf(this.f68092n != null);
        objArr[10] = Boolean.valueOf(this.f68093o != null);
        return String.format("OpenIMKefuStartConversationRequest {getContactScene: %s, skipAppBrandBindStateCheck: %b, url: %s, uiMode: %s, needConversationList: %s, needChattingAnim: %s, username: %s, needUpdateTicket: %s, isStartingHalfActivity: %s receiver:%s halfScreenActionObserver:%s}", objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f68086e);
        parcel.writeInt(this.f68087f);
        parcel.writeByte(this.f68088g ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f68089h);
        parcel.writeByte(this.f68094p ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f68095q);
        parcel.writeByte(this.f68096r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f68097s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f68100v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f68098t ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f68099u ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f68102x, i16);
        parcel.writeString(this.f68103y);
        try {
            k4 k4Var = this.f68090i;
            if (k4Var != null) {
                byte[] byteArray = k4Var.toByteArray();
                if (byteArray != null) {
                    parcel.writeInt(byteArray.length);
                    parcel.writeByteArray(byteArray);
                } else {
                    parcel.writeInt(0);
                    parcel.writeByteArray(new byte[0]);
                }
            } else {
                parcel.writeInt(0);
            }
        } catch (Exception e16) {
            m2.n("", e16, "OpenIMKefuStartConversationRequest writeToParcel exception", new Object[0]);
        }
        parcel.writeByte(this.f68091m ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f68092n, i16);
        parcel.writeParcelable(this.f68093o, i16);
    }

    public OpenIMKefuStartConversationRequest(Parcel parcel, k0 k0Var) {
        this.f68085d = null;
        this.f68086e = 0L;
        this.f68088g = false;
        this.f68091m = false;
        this.f68094p = false;
        this.f68095q = "";
        this.f68100v = true;
        this.f68102x = new Intent();
        this.f68103y = "";
        this.f68086e = parcel.readLong();
        this.f68087f = parcel.readInt();
        this.f68088g = parcel.readByte() != 0;
        this.f68089h = parcel.readInt();
        this.f68094p = parcel.readByte() != 0;
        this.f68095q = parcel.readString();
        this.f68096r = parcel.readByte() != 0;
        this.f68097s = parcel.readByte() != 0;
        this.f68100v = parcel.readByte() != 0;
        this.f68098t = parcel.readByte() != 0;
        this.f68099u = parcel.readByte() != 0;
        this.f68102x = (Intent) parcel.readParcelable(IOpenIMKefuConfirmController$ConfirmResultReceiver.class.getClassLoader());
        this.f68103y = parcel.readString();
        try {
            int i16 = parcel.readInt();
            if (i16 > 0) {
                byte[] bArr = new byte[i16];
                parcel.readByteArray(bArr);
                k4 k4Var = new k4();
                this.f68090i = k4Var;
                k4Var.parseFrom(bArr);
            }
        } catch (Exception e16) {
            m2.n("", e16, "OpenIMKefuStartConversationRequest parse exception", new Object[0]);
        }
        this.f68091m = parcel.readByte() != 0;
        this.f68092n = (ResultReceiver) parcel.readParcelable(getClass().getClassLoader());
        this.f68093o = (ResultReceiver) parcel.readParcelable(getClass().getClassLoader());
    }
}
