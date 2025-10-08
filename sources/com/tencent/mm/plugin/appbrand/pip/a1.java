package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a1 implements Parcelable.Creator {
    public a1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        PipStablePos pipStablePos;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        try {
            String string = parcel.readString();
            Point point = (Point) parcel.readParcelable(Point.class.getClassLoader());
            if (string == null || point == null) {
                m2.s("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "createFromParcel fail, appId: " + string + ", point: " + point, null);
                pipStablePos = y0.f82472a;
            } else {
                pipStablePos = new PipStablePos(string, point);
            }
            return pipStablePos;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "createFromParcel fail since " + e16, null);
            return y0.f82472a;
        }
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new PipStablePos[i16];
    }
}
