package com.tencent.mm.plugin.remittance.mobile.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import wq4.xm3;
import zk3.e;

/* loaded from: classes10.dex */
public class NetSceneMobileRemitGetRecord$HisRcvrParcel implements Parcelable {
    public static final Parcelable.Creator<NetSceneMobileRemitGetRecord$HisRcvrParcel> CREATOR = new e();

    /* renamed from: d, reason: collision with root package name */
    public final String f147240d;

    /* renamed from: e, reason: collision with root package name */
    public final String f147241e;

    /* renamed from: f, reason: collision with root package name */
    public final String f147242f;

    /* renamed from: g, reason: collision with root package name */
    public final String f147243g;

    /* renamed from: h, reason: collision with root package name */
    public final long f147244h;

    /* renamed from: i, reason: collision with root package name */
    public final int f147245i;

    public NetSceneMobileRemitGetRecord$HisRcvrParcel(xm3 xm3Var) {
        this.f147240d = xm3Var.f414470d;
        this.f147241e = xm3Var.f414471e;
        this.f147242f = xm3Var.f414472f;
        this.f147243g = xm3Var.f414473g;
        this.f147244h = xm3Var.f414474h;
        this.f147245i = xm3Var.f414475i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f147240d);
        parcel.writeString(this.f147241e);
        parcel.writeString(this.f147242f);
        parcel.writeString(this.f147243g);
        parcel.writeLong(this.f147244h);
        parcel.writeInt(this.f147245i);
    }

    public NetSceneMobileRemitGetRecord$HisRcvrParcel(Parcel parcel) {
        this.f147240d = parcel.readString();
        this.f147241e = parcel.readString();
        this.f147242f = parcel.readString();
        this.f147243g = parcel.readString();
        this.f147244h = parcel.readLong();
        this.f147245i = parcel.readInt();
    }
}
