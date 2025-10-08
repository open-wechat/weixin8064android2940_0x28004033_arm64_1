package com.tencent.mm.plugin.appbrand.message;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import ca1.k1;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes6.dex */
public class WxaAppMsgChannelList implements Parcelable {
    public static final Parcelable.Creator<WxaAppMsgChannelList> CREATOR = new k1();

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f81052d;

    public WxaAppMsgChannelList() {
        this.f81052d = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        if (Build.VERSION.SDK_INT >= 29) {
            parcel.writeParcelableList(this.f81052d, i16);
            return;
        }
        WxaAppMsgChannel[] wxaAppMsgChannelArr = new WxaAppMsgChannel[this.f81052d.size()];
        this.f81052d.toArray(wxaAppMsgChannelArr);
        parcel.writeParcelableArray(wxaAppMsgChannelArr, i16);
    }

    public WxaAppMsgChannelList(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f81052d = arrayList;
        if (Build.VERSION.SDK_INT >= 29) {
            parcel.readParcelableList(arrayList, WxaAppMsgChannel.class.getClassLoader());
            return;
        }
        Parcelable[] parcelableArray = parcel.readParcelableArray(WxaAppMsgChannel.class.getClassLoader());
        if (parcelableArray == null || parcelableArray.length <= 0) {
            return;
        }
        for (WxaAppMsgChannel wxaAppMsgChannel : (WxaAppMsgChannel[]) Arrays.copyOf(parcelableArray, parcelableArray.length, WxaAppMsgChannel[].class)) {
            this.f81052d.add(wxaAppMsgChannel);
        }
    }
}
