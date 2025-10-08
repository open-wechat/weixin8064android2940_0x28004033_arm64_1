package com.tencent.mm.plugin.remittance.mobile.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import wq4.l90;
import zk3.g;

/* loaded from: classes10.dex */
public class NetSceneMobileRemitGetRecvInfo$DelayOptionParcel implements Parcelable {
    public static final Parcelable.Creator<NetSceneMobileRemitGetRecvInfo$DelayOptionParcel> CREATOR = new g();

    /* renamed from: d, reason: collision with root package name */
    public final String f147246d;

    /* renamed from: e, reason: collision with root package name */
    public final int f147247e;

    public NetSceneMobileRemitGetRecvInfo$DelayOptionParcel(l90 l90Var) {
        this.f147246d = l90Var.f403858d;
        this.f147247e = l90Var.f403859e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f147246d);
        parcel.writeInt(this.f147247e);
    }

    public NetSceneMobileRemitGetRecvInfo$DelayOptionParcel(Parcel parcel) {
        this.f147246d = parcel.readString();
        this.f147247e = parcel.readInt();
    }
}
