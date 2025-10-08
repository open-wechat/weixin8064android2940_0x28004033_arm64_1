package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import java.util.ArrayList;

/* loaded from: classes6.dex */
class WebViewLongClickHelper$ImageQBarData implements Parcelable {
    public static final Parcelable.Creator<WebViewLongClickHelper$ImageQBarData> CREATOR = new u5();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f173725d;

    /* renamed from: e, reason: collision with root package name */
    public final String f173726e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f173727f;

    public WebViewLongClickHelper$ImageQBarData(ArrayList arrayList, String str, Boolean bool) {
        this.f173725d = arrayList;
        this.f173726e = str;
        this.f173727f = bool.booleanValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeTypedList(this.f173725d);
        parcel.writeString(this.f173726e);
        parcel.writeByte(this.f173727f ? (byte) 1 : (byte) 0);
    }

    public WebViewLongClickHelper$ImageQBarData(Parcel parcel) {
        this.f173725d = parcel.createTypedArrayList(ImageQBarDataBean.CREATOR);
        this.f173726e = parcel.readString();
        this.f173727f = parcel.readByte() != 0;
    }
}
