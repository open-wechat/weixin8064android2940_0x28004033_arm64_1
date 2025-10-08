package com.tencent.mm.plugin.aa.model.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import jz0.o;

/* loaded from: classes7.dex */
public class NetSceneNewAAQueryPFInfo$SessionIdListParcel implements Parcelable {
    public static final Parcelable.Creator<NetSceneNewAAQueryPFInfo$SessionIdListParcel> CREATOR = new o();

    /* renamed from: d */
    public final ArrayList f68244d;

    /* renamed from: e */
    public final ArrayList f68245e;

    public NetSceneNewAAQueryPFInfo$SessionIdListParcel() {
        this.f68244d = new ArrayList();
        this.f68245e = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SessionIdListParcel{username=" + this.f68244d + ", groupid=" + this.f68245e + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeStringList(this.f68244d);
        parcel.writeStringList(this.f68245e);
    }

    public NetSceneNewAAQueryPFInfo$SessionIdListParcel(Parcel parcel) {
        this.f68244d = new ArrayList();
        this.f68245e = new ArrayList();
        this.f68244d = parcel.createStringArrayList();
        this.f68245e = parcel.createStringArrayList();
    }
}
