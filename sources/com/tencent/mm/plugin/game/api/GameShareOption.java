package com.tencent.mm.plugin.game.api;

import android.os.Parcel;
import android.os.Parcelable;
import vt2.z0;

/* loaded from: classes6.dex */
public class GameShareOption implements Parcelable {
    public static final Parcelable.Creator<GameShareOption> CREATOR = new z0();

    /* renamed from: d */
    public final int f130289d;

    /* renamed from: e */
    public final String f130290e;

    /* renamed from: f */
    public final boolean f130291f;

    public GameShareOption(int i16, String str, boolean z16) {
        this.f130291f = false;
        this.f130289d = i16;
        this.f130290e = str;
        this.f130291f = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f130289d);
        parcel.writeString(this.f130290e);
        parcel.writeInt(this.f130291f ? 1 : 0);
    }

    public GameShareOption(Parcel parcel) {
        this.f130291f = false;
        this.f130289d = parcel.readInt();
        this.f130290e = parcel.readString();
        this.f130291f = parcel.readInt() == 1;
    }
}
