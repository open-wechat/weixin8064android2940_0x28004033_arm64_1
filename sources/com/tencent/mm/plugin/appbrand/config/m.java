package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;

/* loaded from: classes3.dex */
public final class m implements Parcelable.Creator {
    public m(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        kotlin.jvm.internal.o.d(string);
        String string2 = parcel.readString();
        kotlin.jvm.internal.o.d(string2);
        return new HalfScreenConfig.CustomSubjectInfo(string, string2);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HalfScreenConfig.CustomSubjectInfo[i16];
    }
}
