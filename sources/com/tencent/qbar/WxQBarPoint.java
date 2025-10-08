package com.tencent.qbar;

import android.os.Parcel;
import android.os.Parcelable;
import gc5.t0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/qbar/WxQBarPoint;", "Lcom/tencent/qbar/QbarNative$QBarPoint;", "Landroid/os/Parcelable;", "CREATOR", "gc5/t0", "scan-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class WxQBarPoint extends QbarNative$QBarPoint implements Parcelable {
    public static final t0 CREATOR = new t0(null);

    public WxQBarPoint(Parcel parcel) {
        o.g(parcel, "parcel");
        this.point_cnt = parcel.readInt();
        this.f201847x0 = parcel.readFloat();
        this.f201848x1 = parcel.readFloat();
        this.f201849x2 = parcel.readFloat();
        this.f201850x3 = parcel.readFloat();
        this.f201851y0 = parcel.readFloat();
        this.f201852y1 = parcel.readFloat();
        this.f201853y2 = parcel.readFloat();
        this.f201854y3 = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.point_cnt);
        parcel.writeFloat(this.f201847x0);
        parcel.writeFloat(this.f201848x1);
        parcel.writeFloat(this.f201849x2);
        parcel.writeFloat(this.f201850x3);
        parcel.writeFloat(this.f201851y0);
        parcel.writeFloat(this.f201852y1);
        parcel.writeFloat(this.f201853y2);
        parcel.writeFloat(this.f201854y3);
    }

    public WxQBarPoint(QbarNative$QBarPoint qbarNative$QBarPoint) {
        if (qbarNative$QBarPoint == null) {
            return;
        }
        this.point_cnt = qbarNative$QBarPoint.point_cnt;
        this.f201847x0 = qbarNative$QBarPoint.f201847x0;
        this.f201848x1 = qbarNative$QBarPoint.f201848x1;
        this.f201849x2 = qbarNative$QBarPoint.f201849x2;
        this.f201850x3 = qbarNative$QBarPoint.f201850x3;
        this.f201851y0 = qbarNative$QBarPoint.f201851y0;
        this.f201852y1 = qbarNative$QBarPoint.f201852y1;
        this.f201853y2 = qbarNative$QBarPoint.f201853y2;
        this.f201854y3 = qbarNative$QBarPoint.f201854y3;
    }
}
