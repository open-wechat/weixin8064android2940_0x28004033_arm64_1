package com.tencent.mm.ui.chatting;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes15.dex */
public class ya implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        QQMailHistoryExporter$ImageSpanData qQMailHistoryExporter$ImageSpanData = new QQMailHistoryExporter$ImageSpanData();
        qQMailHistoryExporter$ImageSpanData.f186668d = parcel.readInt();
        qQMailHistoryExporter$ImageSpanData.f186669e = parcel.readInt();
        qQMailHistoryExporter$ImageSpanData.f186670f = parcel.readString();
        qQMailHistoryExporter$ImageSpanData.f186671g = parcel.readInt();
        return qQMailHistoryExporter$ImageSpanData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new QQMailHistoryExporter$ImageSpanData[i16];
    }
}
