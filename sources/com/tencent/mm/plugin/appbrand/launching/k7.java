package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class k7 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        b71.j jVar;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        int i16 = parcel.readInt();
        String string2 = parcel.readString();
        int i17 = parcel.readInt();
        Iterator it = ((ph5.h) l7.f79888a).iterator();
        while (true) {
            if (!it.hasNext()) {
                jVar = null;
                break;
            }
            b71.j jVar2 = (b71.j) it.next();
            if (i17 == jVar2.ordinal()) {
                jVar = jVar2;
                break;
            }
        }
        return new IPCUpdateStateNotifier$UpdateStateArgsParcelized(string, i16, string2, jVar, parcel.readString(), parcel.readString(), (WxaPkgWrappingInfo) parcel.readParcelable(IPCUpdateStateNotifier$UpdateStateArgsParcelized.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCUpdateStateNotifier$UpdateStateArgsParcelized[i16];
    }
}
