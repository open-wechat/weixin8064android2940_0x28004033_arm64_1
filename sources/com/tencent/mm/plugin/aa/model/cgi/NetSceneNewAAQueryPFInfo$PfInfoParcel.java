package com.tencent.mm.plugin.aa.model.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import jz0.n;
import wq4.fl4;

/* loaded from: classes7.dex */
public class NetSceneNewAAQueryPFInfo$PfInfoParcel implements Parcelable {
    public static final Parcelable.Creator<NetSceneNewAAQueryPFInfo$PfInfoParcel> CREATOR = new n();

    /* renamed from: d, reason: collision with root package name */
    public long f68235d;

    /* renamed from: e, reason: collision with root package name */
    public String f68236e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f68237f;

    /* renamed from: g, reason: collision with root package name */
    public String f68238g;

    /* renamed from: h, reason: collision with root package name */
    public String f68239h;

    /* renamed from: i, reason: collision with root package name */
    public NetSceneNewAAQueryPFInfo$SessionIdListParcel f68240i;

    /* renamed from: m, reason: collision with root package name */
    public String f68241m;

    /* renamed from: n, reason: collision with root package name */
    public NetSceneNewAAQueryPFInfo$AAOperationInfoParcel f68242n;

    /* renamed from: o, reason: collision with root package name */
    public fl4 f68243o;

    public NetSceneNewAAQueryPFInfo$PfInfoParcel() {
        this.f68237f = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PfInfoParcel{amount=" + this.f68235d + ", receiver_username='" + this.f68236e + "', payer_list=" + this.f68237f + ", pic_url='" + this.f68238g + "', remark='" + this.f68239h + "', sessionid_list=" + this.f68240i + ", pic_sign='" + this.f68241m + "', operation_info=" + this.f68242n + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f68235d);
        parcel.writeString(this.f68236e);
        parcel.writeTypedList(this.f68237f);
        parcel.writeString(this.f68238g);
        parcel.writeString(this.f68239h);
        parcel.writeParcelable(this.f68240i, i16);
        parcel.writeString(this.f68241m);
        parcel.writeParcelable(this.f68242n, i16);
        fl4 fl4Var = this.f68243o;
        if (fl4Var == null) {
            parcel.writeInt(0);
            return;
        }
        try {
            byte[] byteArray = fl4Var.toByteArray();
            parcel.writeInt(byteArray.length);
            parcel.writeByteArray(byteArray, 0, byteArray.length);
        } catch (IOException e16) {
            m2.n("MicroMsg.Aa.NetSceneNewAAQueryPFInfo", e16, "", new Object[0]);
        }
    }

    public NetSceneNewAAQueryPFInfo$PfInfoParcel(Parcel parcel) {
        this.f68237f = new ArrayList();
        this.f68235d = parcel.readLong();
        this.f68236e = parcel.readString();
        this.f68237f = parcel.createTypedArrayList(NetSceneNewAAQueryPFInfo$AALaunchItemParcel.CREATOR);
        this.f68238g = parcel.readString();
        this.f68239h = parcel.readString();
        this.f68240i = (NetSceneNewAAQueryPFInfo$SessionIdListParcel) parcel.readParcelable(NetSceneNewAAQueryPFInfo$SessionIdListParcel.class.getClassLoader());
        this.f68241m = parcel.readString();
        this.f68242n = (NetSceneNewAAQueryPFInfo$AAOperationInfoParcel) parcel.readParcelable(NetSceneNewAAQueryPFInfo$AAOperationInfoParcel.class.getClassLoader());
        int i16 = parcel.readInt();
        if (i16 >= 0) {
            byte[] bArr = new byte[i16];
            parcel.readByteArray(bArr);
            fl4 fl4Var = new fl4();
            try {
                fl4Var.parseFrom(bArr);
                this.f68243o = fl4Var;
            } catch (IOException e16) {
                m2.n("MicroMsg.Aa.NetSceneNewAAQueryPFInfo", e16, "", new Object[0]);
            }
        }
    }
}
