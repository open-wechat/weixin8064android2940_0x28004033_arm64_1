package com.tencent.mm.plugin.finder.webview;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import java.util.ArrayList;

/* loaded from: classes6.dex */
class WebViewLongClickHelper$ImageQBarData implements Parcelable {
    public static final Parcelable.Creator<WebViewLongClickHelper$ImageQBarData> CREATOR = new h1();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f128611d;

    /* renamed from: e, reason: collision with root package name */
    public final String f128612e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f128613f;

    public WebViewLongClickHelper$ImageQBarData(ArrayList arrayList, String str, Boolean bool) {
        this.f128611d = arrayList;
        this.f128612e = str;
        this.f128613f = bool.booleanValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeTypedList(this.f128611d);
        parcel.writeString(this.f128612e);
        parcel.writeByte(this.f128613f ? (byte) 1 : (byte) 0);
    }

    public WebViewLongClickHelper$ImageQBarData(Parcel parcel) {
        this.f128611d = parcel.createTypedArrayList(ImageQBarDataBean.CREATOR);
        this.f128612e = parcel.readString();
        this.f128613f = parcel.readByte() != 0;
    }
}
