package com.google.android.gms.internal.measurement;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mapsdk.internal.rv;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes14.dex */
public final class zzacc {
    protected static final Charset UTF_8 = Charset.forName(rv.f32703b);
    private static final Charset ISO_8859_1 = Charset.forName(KindaConfigCacheStg.SAVE_CHARSET);
    public static final Object zzbxg = new Object();

    public static boolean equals(int[] iArr, int[] iArr2) {
        return (iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2);
    }

    public static int hashCode(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return 0;
        }
        return Arrays.hashCode(iArr);
    }

    public static void zza(zzaby zzabyVar, zzaby zzabyVar2) {
        zzaca zzacaVar = zzabyVar.zzbww;
        if (zzacaVar != null) {
            zzabyVar2.zzbww = (zzaca) zzacaVar.clone();
        }
    }

    public static boolean equals(long[] jArr, long[] jArr2) {
        return (jArr == null || jArr.length == 0) ? jArr2 == null || jArr2.length == 0 : Arrays.equals(jArr, jArr2);
    }

    public static int hashCode(long[] jArr) {
        if (jArr == null || jArr.length == 0) {
            return 0;
        }
        return Arrays.hashCode(jArr);
    }

    public static boolean equals(Object[] objArr, Object[] objArr2) {
        int length = objArr == null ? 0 : objArr.length;
        int length2 = objArr2 == null ? 0 : objArr2.length;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            if (i16 >= length || objArr[i16] != null) {
                while (i17 < length2 && objArr2[i17] == null) {
                    i17++;
                }
                boolean z16 = i16 >= length;
                boolean z17 = i17 >= length2;
                if (z16 && z17) {
                    return true;
                }
                if (z16 != z17 || !objArr[i16].equals(objArr2[i17])) {
                    return false;
                }
                i16++;
                i17++;
            } else {
                i16++;
            }
        }
    }

    public static int hashCode(Object[] objArr) {
        int length = objArr == null ? 0 : objArr.length;
        int iHashCode = 0;
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = objArr[i16];
            if (obj != null) {
                iHashCode = (iHashCode * 31) + obj.hashCode();
            }
        }
        return iHashCode;
    }
}
