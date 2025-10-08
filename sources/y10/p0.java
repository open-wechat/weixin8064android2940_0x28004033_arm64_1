package y10;

import android.graphics.Matrix;
import android.graphics.Rect;

/* loaded from: classes10.dex */
public interface p0 {
    static void a(p0 p0Var, String input, int i16, Matrix matrix, Rect clipRect, Rect contentRect, Rect viewRect, int i17, boolean z16, di5.p callback, int i18, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: post");
        }
        if ((i18 & 128) != 0) {
            z16 = false;
        }
        lt2.h hVar = (lt2.h) p0Var;
        hVar.getClass();
        kotlin.jvm.internal.o.g(input, "input");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        kotlin.jvm.internal.o.g(clipRect, "clipRect");
        kotlin.jvm.internal.o.g(contentRect, "contentRect");
        kotlin.jvm.internal.o.g(viewRect, "viewRect");
        kotlin.jvm.internal.o.g(callback, "callback");
        lt2.e eVar = z16 ? new lt2.e(hVar, hVar.f300427c, i17, callback) : i16 == 1 ? new lt2.e(hVar, hVar.f300425a, i17, callback) : new lt2.e(hVar, hVar.f300426b, i17, callback);
        eVar.f300416i = clipRect;
        eVar.f300417m = viewRect;
        eVar.f300418n = contentRect;
        eVar.f300413f = input;
        eVar.f300415h = matrix;
        eVar.f300414g = i16;
        hVar.f300428d.execute(eVar);
    }
}
