package cj2;

import com.tencent.mm.autogen.mmdata.rpt.FinderPrefetchDataStruct;
import fk2.f3;

/* loaded from: classes14.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f24080a = new g();

    public static void a(g gVar, int i16, int i17, int i18, int i19, boolean z16, int i26, boolean z17, int i27, Object obj) {
        if ((i27 & 1) != 0) {
            i16 = 0;
        }
        if ((i27 & 2) != 0) {
            i17 = 0;
        }
        if ((i27 & 4) != 0) {
            i18 = 0;
        }
        if ((i27 & 8) != 0) {
            i19 = 0;
        }
        if ((i27 & 16) != 0) {
            z16 = false;
        }
        if ((i27 & 32) != 0) {
            i26 = 0;
        }
        if ((i27 & 64) != 0) {
            z17 = false;
        }
        gVar.getClass();
        FinderPrefetchDataStruct finderPrefetchDataStruct = new FinderPrefetchDataStruct();
        finderPrefetchDataStruct.f54781d = i16;
        finderPrefetchDataStruct.f54782e = i17;
        finderPrefetchDataStruct.f54783f = i18;
        finderPrefetchDataStruct.f54784g = i19;
        finderPrefetchDataStruct.f54785h = z16 ? 1L : 0L;
        finderPrefetchDataStruct.f54786i = i26;
        finderPrefetchDataStruct.f54787j = z17 ? 1L : 0L;
        finderPrefetchDataStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderPrefetchDataStruct);
    }
}
