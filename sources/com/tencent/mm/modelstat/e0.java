package com.tencent.mm.modelstat;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.n8;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes10.dex */
public abstract class e0 {
    public static void a(long j16, long j17, int i16) {
        v vVar = new v();
        vVar.f67445l = j16;
        vVar.f67457x = j17;
        vVar.f67434a = 12585984;
        c(vVar);
        d(vVar, i16);
        w0.da().e0(vVar);
    }

    public static void b(long j16, long j17, int i16) {
        v vVar = new v();
        vVar.f67446m = j16;
        vVar.f67458y = j17;
        vVar.f67434a = 12585984;
        c(vVar);
        d(vVar, i16);
        w0.da().e0(vVar);
    }

    public static void c(v vVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            n8.e(a3.f181960a);
        } else {
            n8.d();
        }
        long j16 = n8.f182371l;
        if (j16 <= 0) {
            j16 = 0;
        }
        vVar.f67447n = j16;
        long j17 = n8.f182370k;
        if (j17 <= 0) {
            j17 = 0;
        }
        vVar.f67459z = j17;
        long j18 = n8.f182373n;
        if (j18 <= 0) {
            j18 = 0;
        }
        vVar.f67448o = j18;
        long j19 = n8.f182372m;
        if (j19 <= 0) {
            j19 = 0;
        }
        vVar.A = j19;
        vVar.B = n8.b(0L);
        long j26 = n8.f182374o;
        if (j26 <= 0) {
            j26 = 0;
        }
        vVar.D = j26;
        long j27 = n8.f182377r;
        if (j27 <= 0) {
            j27 = 0;
        }
        vVar.C = j27;
        long j28 = n8.f182376q;
        vVar.E = j28 > 0 ? j28 : 0L;
        vVar.f67434a = vVar.f67434a | 8192 | TPMediaCodecProfileLevel.HEVCHighTierLevel62 | 4096 | TPMediaCodecProfileLevel.HEVCMainTierLevel62 | 134217728 | 536870912 | 67108864 | 268435456;
    }

    public static void d(v vVar, int i16) {
        if (i16 != 109) {
            if (i16 == 110) {
                vVar.f67452s = vVar.f67457x + vVar.f67458y;
                vVar.f67434a |= 131072;
                return;
            }
            if (i16 != 123) {
                if (i16 == 522) {
                    vVar.f67450q = vVar.f67457x + vVar.f67458y;
                    vVar.f67434a |= 32768;
                    return;
                }
                if (i16 == 127) {
                    vVar.f67454u = vVar.f67457x + vVar.f67458y;
                    vVar.f67434a |= 524288;
                    return;
                }
                if (i16 == 128) {
                    vVar.f67442i = vVar.f67445l + vVar.f67446m;
                    vVar.f67434a |= 128;
                    return;
                }
                if (i16 == 138 || i16 == 139) {
                    vVar.f67438e = vVar.f67445l + vVar.f67446m;
                    vVar.f67434a |= 8;
                    return;
                } else if (i16 == 149) {
                    vVar.f67456w = vVar.f67457x + vVar.f67458y;
                    vVar.f67434a |= 2097152;
                    return;
                } else {
                    if (i16 != 150) {
                        return;
                    }
                    vVar.f67444k = vVar.f67445l + vVar.f67446m;
                    vVar.f67434a |= 512;
                    return;
                }
            }
        }
        vVar.f67440g = vVar.f67445l + vVar.f67446m;
        vVar.f67434a |= 32;
    }
}
