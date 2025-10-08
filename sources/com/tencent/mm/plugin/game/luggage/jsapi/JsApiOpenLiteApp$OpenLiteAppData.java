package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
class JsApiOpenLiteApp$OpenLiteAppData implements Parcelable {
    public static final Parcelable.Creator<JsApiOpenLiteApp$OpenLiteAppData> CREATOR = new y2();

    /* renamed from: d */
    public final String f131168d;

    /* renamed from: e */
    public final String f131169e;

    /* renamed from: f */
    public final String f131170f;

    /* renamed from: g */
    public final Boolean f131171g;

    /* renamed from: h */
    public final Boolean f131172h;

    public JsApiOpenLiteApp$OpenLiteAppData(String str, String str2, String str3, Boolean bool, Boolean bool2) {
        this.f131168d = str;
        this.f131169e = str2;
        this.f131170f = str3;
        this.f131171g = bool;
        this.f131172h = bool2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f131168d);
        parcel.writeString(this.f131169e);
        parcel.writeString(this.f131170f);
        parcel.writeByte(this.f131171g.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f131172h.booleanValue() ? (byte) 1 : (byte) 0);
    }

    public JsApiOpenLiteApp$OpenLiteAppData(Parcel parcel) {
        this.f131168d = parcel.readString();
        this.f131169e = parcel.readString();
        this.f131170f = parcel.readString();
        this.f131171g = Boolean.valueOf(parcel.readByte() != 0);
        this.f131172h = Boolean.valueOf(parcel.readByte() != 0);
    }
}
