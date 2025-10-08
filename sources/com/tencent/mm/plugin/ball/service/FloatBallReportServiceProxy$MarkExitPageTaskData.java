package com.tencent.mm.plugin.ball.service;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/ball/service/FloatBallReportServiceProxy$MarkExitPageTaskData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/ball/service/p", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
final class FloatBallReportServiceProxy$MarkExitPageTaskData implements Parcelable {
    public static final p CREATOR = new p(null);

    /* renamed from: d */
    public final int f87686d;

    /* renamed from: e */
    public final boolean f87687e;

    /* renamed from: f */
    public final boolean f87688f;

    public FloatBallReportServiceProxy$MarkExitPageTaskData(int i16, boolean z16, boolean z17) {
        this.f87686d = i16;
        this.f87687e = z16;
        this.f87688f = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeInt(this.f87686d);
        parcel.writeByte(this.f87687e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f87688f ? (byte) 1 : (byte) 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallReportServiceProxy$MarkExitPageTaskData(Parcel parcel) {
        this(0, false, false);
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f87686d = parcel.readInt();
        this.f87687e = parcel.readByte() != 0;
        this.f87688f = parcel.readByte() != 0;
    }
}
