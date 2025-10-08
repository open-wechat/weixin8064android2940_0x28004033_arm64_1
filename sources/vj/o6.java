package vj;

import android.content.Context;
import android.os.Bundle;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import gf5.xc0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public interface o6 extends bv4.m {
    static boolean Ef(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isAvailable");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.isAvailable();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).isAvailable();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static void Gc(o6 o6Var, boolean z16, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAudioFloatBall");
        }
        if ((i16 & 2) != 0) {
            r9Var = null;
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        if ((i16 & 8) != 0) {
            fzVar = null;
        }
        if ((i16 & 16) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                n6Var.n(z16);
                return;
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            ((f74.h) n6Var2).n(z16);
        } else {
            kotlin.jvm.internal.o.o("mFallbackImpl");
            throw null;
        }
    }

    static void La(o6 o6Var, boolean z16, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCouldShowFloatBall");
        }
        if ((i16 & 2) != 0) {
            r9Var = null;
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        if ((i16 & 8) != 0) {
            fzVar = null;
        }
        if ((i16 & 16) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                n6Var.p(z16);
                return;
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            ((f74.h) n6Var2).p(z16);
        } else {
            kotlin.jvm.internal.o.o("mFallbackImpl");
            throw null;
        }
    }

    static boolean R7(o6 o6Var, String str, r9 r9Var, String str2, fz fzVar, String str3, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isPaused");
        }
        if ((i16 & 2) != 0) {
            r9Var = null;
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        if ((i16 & 8) != 0) {
            fzVar = null;
        }
        if ((i16 & 16) != 0) {
            str3 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str2, fzVar, str3)) {
                return n6Var.q(str);
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).q(str);
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static boolean Uf(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isPaused");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.u();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).u();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static boolean V9(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pause");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.pause();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            ((f74.h) n6Var2).pause();
            return true;
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static int b2(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDuration");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.getDuration();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).getDuration();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static boolean c5(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resume");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.resume();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).resume();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static r9 d7(o6 o6Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAudioFeatureInstanceType");
        }
        if ((i16 & 1) != 0) {
            str = null;
        }
        if ((i16 & 2) != 0) {
            fzVar = null;
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(null, str, fzVar, str2)) {
                return n6Var.getType();
            }
        }
        if (aVar.f226584e != null) {
            return r9.f383293d;
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static void d8(o6 o6Var, float f16, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPlayRate");
        }
        if ((i16 & 2) != 0) {
            r9Var = null;
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        if ((i16 & 8) != 0) {
            fzVar = null;
        }
        if ((i16 & 16) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                n6Var.d(f16);
                return;
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            ((f74.h) n6Var2).d(f16);
        } else {
            kotlin.jvm.internal.o.o("mFallbackImpl");
            throw null;
        }
    }

    static boolean fc(o6 o6Var, String clientId, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isPlaying");
        }
        if ((i16 & 2) != 0) {
            r9Var = null;
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        if ((i16 & 8) != 0) {
            fzVar = null;
        }
        if ((i16 & 16) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        aVar.getClass();
        kotlin.jvm.internal.o.g(clientId, "clientId");
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.e(clientId);
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).e(clientId);
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static Context ja(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStartActivityContext");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.x();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).x();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static float md(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPlayRate");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.b();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).b();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static /* synthetic */ kb0 t1(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: playingItem");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        return ((f74.a) o6Var).Fa(r9Var, str, fzVar, str2);
    }

    static do5.v ud(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getShutdownController");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.g();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).g();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static /* synthetic */ void y7(o6 o6Var, Context context, boolean z16, kb0 kb0Var, x74.e eVar, jx jxVar, Bundle bundle, vc0 vc0Var, a aVar, Boolean bool, di5.a aVar2, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToTingPlayerActivity");
        }
        ((f74.a) o6Var).ya(context, (i16 & 2) != 0 ? false : z16, (i16 & 4) != 0 ? null : kb0Var, (i16 & 8) != 0 ? null : eVar, (i16 & 16) != 0 ? null : jxVar, (i16 & 32) != 0 ? null : bundle, (i16 & 64) != 0 ? vc0.TingScene_UnDefined : vc0Var, (i16 & 128) != 0 ? a.f382938d : aVar, (i16 & 256) != 0 ? Boolean.FALSE : bool, (i16 & 512) != 0 ? null : aVar2, (i16 & 1024) == 0 ? str : null);
    }

    static xc0 za(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: playingTapInfo");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.y();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).y();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    static do5.j zc(o6 o6Var, r9 r9Var, String str, fz fzVar, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPlayCenterManager");
        }
        if ((i16 & 1) != 0) {
            r9Var = null;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            fzVar = null;
        }
        if ((i16 & 8) != 0) {
            str2 = null;
        }
        f74.a aVar = (f74.a) o6Var;
        ArrayList arrayList = aVar.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n6 n6Var = (n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.h();
            }
        }
        n6 n6Var2 = aVar.f226584e;
        if (n6Var2 != null) {
            return ((f74.h) n6Var2).h();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }
}
