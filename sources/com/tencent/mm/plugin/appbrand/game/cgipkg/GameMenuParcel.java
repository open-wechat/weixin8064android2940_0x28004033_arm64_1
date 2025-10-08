package com.tencent.mm.plugin.appbrand.game.cgipkg;

import android.os.Parcel;
import android.os.Parcelable;
import c31.a;
import com.tencent.mm.ipcinvoker.extension.c;
import wq4.e73;

/* loaded from: classes6.dex */
public class GameMenuParcel implements Parcelable {
    public static final Parcelable.Creator<GameMenuParcel> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final String f73757d;

    /* renamed from: e, reason: collision with root package name */
    public final e73 f73758e;

    public GameMenuParcel(Parcel parcel, a aVar) {
        this.f73757d = parcel.readString();
        this.f73758e = (e73) c.c("com.tencent.mm.ipcinvoker.wx_extension.MMProtoBufTransfer", parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73757d);
        c.d(this.f73758e, parcel);
    }
}
