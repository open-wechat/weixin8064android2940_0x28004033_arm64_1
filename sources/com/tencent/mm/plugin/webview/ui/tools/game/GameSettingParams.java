package com.tencent.mm.plugin.webview.ui.tools.game;

import android.os.Parcel;
import android.os.Parcelable;
import kk4.w;

/* loaded from: classes6.dex */
public class GameSettingParams implements Parcelable {
    public static final Parcelable.Creator<GameSettingParams> CREATOR = new w();

    /* renamed from: d */
    public String f174721d;

    /* renamed from: e */
    public String f174722e;

    /* renamed from: f */
    public String f174723f;

    public GameSettingParams(Parcel parcel, w wVar) {
        this.f174721d = parcel.readString();
        this.f174722e = parcel.readString();
        this.f174723f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f174721d);
        parcel.writeString(this.f174722e);
        parcel.writeString(this.f174723f);
    }
}
