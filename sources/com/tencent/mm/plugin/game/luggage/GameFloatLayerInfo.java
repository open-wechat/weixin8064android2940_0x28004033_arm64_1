package com.tencent.mm.plugin.game.luggage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class GameFloatLayerInfo implements Parcelable {
    public static final Parcelable.Creator<GameFloatLayerInfo> CREATOR = new n();

    /* renamed from: d */
    public String f131064d;

    /* renamed from: e */
    public boolean f131065e;

    /* renamed from: f */
    public int f131066f;

    public GameFloatLayerInfo() {
        this.f131065e = false;
        this.f131066f = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f131064d);
        parcel.writeInt(this.f131065e ? 1 : 0);
        parcel.writeInt(this.f131066f);
    }

    public GameFloatLayerInfo(Parcel parcel, n nVar) {
        this.f131065e = false;
        this.f131066f = -1;
        this.f131064d = parcel.readString();
        this.f131065e = parcel.readInt() == 1;
        this.f131066f = parcel.readInt();
    }
}
