package com.tencent.mm.plugin.ball.service;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public final class p implements Parcelable.Creator {
    public p(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new FloatBallReportServiceProxy$MarkExitPageTaskData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new FloatBallReportServiceProxy$MarkExitPageTaskData[i16];
    }
}
