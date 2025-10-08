package v52;

import android.content.Context;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.f40;
import dz0.o7;
import dz0.p7;
import pp2.za;
import wq4.al2;

/* loaded from: classes2.dex */
public interface d5 extends bv4.m {
    static /* synthetic */ void M8(d5 d5Var, String str, ImageView imageView, oe2.o1 o1Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
        }
        if ((i16 & 4) != 0) {
            o1Var = oe2.o1.C;
        }
        ((p7) d5Var).ga(str, imageView, o1Var);
    }

    static /* synthetic */ void U7(d5 d5Var, String str, ImageView imageView, oe2.o1 o1Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadBgBlurImageRadius100");
        }
        if ((i16 & 4) != 0) {
            o1Var = oe2.o1.F;
        }
        ((p7) d5Var).da(str, imageView, o1Var);
    }

    static /* synthetic */ void Z8(d5 d5Var, String str, ImageView imageView, String str2, oe2.o1 o1Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadImage");
        }
        if ((i16 & 8) != 0) {
            o1Var = oe2.o1.C;
        }
        ((p7) d5Var).fa(str, imageView, str2, o1Var);
    }

    static void k6(d5 d5Var, String str, ImageView imageView, String str2, oe2.o1 loaderType, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadBgBlurImageRadius100");
        }
        if ((i16 & 8) != 0) {
            loaderType = oe2.o1.F;
        }
        ((p7) d5Var).getClass();
        kotlin.jvm.internal.o.g(loaderType, "loaderType");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderUtilService", "#loadBgBlurImageRadius100 url=" + str + " md5Source=" + str2, null);
        if ((str == null || str.length() == 0) || imageView == null) {
            return;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.b().b(new oe2.t0(str, str2, "blur_100", f40.f119622f), p1Var.h(loaderType));
        o7 o7Var = o7.f217313a;
        cVarB.getClass();
        cVarB.f247285d = o7Var;
        cVarB.c(imageView);
    }

    static /* synthetic */ za sc(d5 d5Var, String str, Context context, boolean z16, al2 al2Var, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newMoreLiveListWidget");
        }
        if ((i17 & 16) != 0) {
            i16 = 101;
        }
        return ((p7) d5Var).ma(str, context, z16, al2Var, i16);
    }
}
