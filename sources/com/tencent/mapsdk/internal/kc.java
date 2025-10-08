package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.core.utils.cache.DiskCache;
import com.tencent.mapsdk.core.utils.cache.MemoryCache;
import com.tencent.mapsdk.internal.jy;
import com.tencent.mapsdk.internal.ke;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class kc {

    /* renamed from: a */
    private static ka f31502a = new ka();

    public static String a(String str) {
        return f31502a.f31496a.a(str);
    }

    private static <D extends jz> kf<D> b(int i16, Class<D> cls, jy.a... aVarArr) {
        return a(a(i16, cls, aVarArr));
    }

    private static <D extends jz> jw<D> c(int i16, Class<D> cls, jy.a... aVarArr) {
        jy jyVarA = a(i16, cls, aVarArr);
        if (jyVarA instanceof jw) {
            return (jw) jyVarA;
        }
        return null;
    }

    private static <D extends jz> jw<D> b(jy<D> jyVar) {
        if (jyVar instanceof jw) {
            return (jw) jyVar;
        }
        return null;
    }

    public static <D extends jz> jy<D> a(int i16, Class<D> cls, jy.a... aVarArr) {
        jy<D> jyVarA = null;
        if (cls != null && aVarArr != null && aVarArr.length != 0) {
            kb kbVar = new kb(i16);
            boolean z16 = aVarArr.length > 1;
            for (jy.a aVar : aVarArr) {
                if (aVar instanceof MemoryCache.a) {
                    jyVarA = f31502a.a(cls, (MemoryCache.a) aVar, MemoryCache.class);
                } else if (aVar instanceof ke.c) {
                    ke.c cVar = (ke.c) aVar;
                    ke.a aVar2 = cVar.f31511j;
                    if (aVar2 == ke.a.DISK) {
                        jyVarA = f31502a.a(cls, cVar, DiskCache.class);
                    } else if (aVar2 == ke.a.DB) {
                        jyVarA = f31502a.a(cls, cVar, kd.class);
                    }
                }
                if (z16 && jyVarA != null) {
                    kbVar.f31499a.addAll(Arrays.asList(jyVarA));
                }
            }
            if (z16) {
                return kbVar;
            }
        }
        return jyVarA;
    }

    public static <D extends jz> kf<D> a(jy<D> jyVar) {
        if (jyVar instanceof kf) {
            return (kf) jyVar;
        }
        return null;
    }
}
