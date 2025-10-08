package n92;

import di5.l;
import kotlin.jvm.internal.o;
import ld2.u;
import r82.m1;
import r82.o2;
import r82.u1;
import wq4.sq1;

/* loaded from: classes3.dex */
public interface a {
    static void D1(a aVar, sq1 songInfo, l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeSing");
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        o2 o2Var = (o2) aVar;
        o2Var.getClass();
        o.g(songInfo, "songInfo");
        u.d(o2Var, null, null, new u1(o2Var, songInfo, lVar, null), 3, null);
    }

    static /* synthetic */ void K1(a aVar, sq1 sq1Var, l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cutSing");
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        ((o2) aVar).S3(sq1Var, lVar);
    }

    static void c0(a aVar, sq1 songInfo, l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pauseSing");
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        o2 o2Var = (o2) aVar;
        o2Var.getClass();
        o.g(songInfo, "songInfo");
        u.d(o2Var, null, null, new m1(o2Var, songInfo, lVar, null), 3, null);
    }
}
