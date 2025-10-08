package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class da implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        ModularizingPkgRetrieverContract$IPCCallResult modularizingPkgRetrieverContract$IPCCallResult = new ModularizingPkgRetrieverContract$IPCCallResult(0, null, null, false, 0, null, 62, null);
        int i16 = source.readInt();
        modularizingPkgRetrieverContract$IPCCallResult.f79574d = i16;
        if (i16 == 1) {
            modularizingPkgRetrieverContract$IPCCallResult.f79575e = (WxaPkgLoadProgress) source.readParcelable(WxaPkgLoadProgress.class.getClassLoader());
        } else if (i16 == 2) {
            int i17 = source.readInt();
            ArrayList arrayList = new ArrayList(i17);
            for (int i18 = 0; i18 < i17; i18++) {
                String string = source.readString();
                ClassLoader classLoader = kotlin.jvm.internal.o.b(string, ModulePkgInfo.class.getName()) ? ModulePkgInfo.class.getClassLoader() : kotlin.jvm.internal.o.b(string, WxaPluginPkgInfo.class.getName()) ? WxaPluginPkgInfo.class.getClassLoader() : null;
                kotlin.jvm.internal.o.d(classLoader);
                Parcelable parcelable = source.readParcelable(classLoader);
                kotlin.jvm.internal.o.e(parcelable, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.IPkgInfo");
                arrayList.add((IPkgInfo) parcelable);
            }
            modularizingPkgRetrieverContract$IPCCallResult.f79576f = arrayList;
            modularizingPkgRetrieverContract$IPCCallResult.f79577g = source.readByte() > 0;
            modularizingPkgRetrieverContract$IPCCallResult.f79578h = source.readInt();
            modularizingPkgRetrieverContract$IPCCallResult.f79579i = source.readString();
        }
        return modularizingPkgRetrieverContract$IPCCallResult;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ModularizingPkgRetrieverContract$IPCCallResult[i16];
    }
}
