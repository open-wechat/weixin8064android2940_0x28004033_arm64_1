package lw1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public abstract class b {
    public static c a(int i16) {
        if (i16 == 1) {
            return new mw1.b();
        }
        if (i16 == 2) {
            return new mw1.a();
        }
        m2.e("EdgeComputingDataCacheFactory", "[EdgeComputingDataCacheFactory] create error type : " + i16, null);
        return null;
    }
}
