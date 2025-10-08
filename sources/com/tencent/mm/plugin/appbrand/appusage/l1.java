package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Bundle;
import android.os.Parcel;
import com.tencent.wcdb.core.Database;

/* loaded from: classes8.dex */
final class l1 implements com.tencent.mm.ipcinvoker.k0 {
    private l1() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("count");
        int i17 = bundle.getInt("versionType", Integer.MAX_VALUE);
        long j16 = bundle.getLong("maxUpdateTime", Database.DictDefaultMatchValue);
        Parcel parcelObtain = Parcel.obtain();
        try {
            if (j16 != Database.DictDefaultMatchValue) {
                parcelObtain.writeTypedList(((a6) bv4.n0.c(a6.class)).ad(j16, i16));
            } else {
                parcelObtain.writeTypedList(((a6) bv4.n0.c(a6.class)).y9(i16, i17));
            }
        } catch (Exception unused) {
            parcelObtain.setDataPosition(0);
            parcelObtain.writeTypedList(null);
        }
        return parcelObtain;
    }
}
