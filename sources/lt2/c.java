package lt2;

import android.graphics.Matrix;
import android.graphics.Rect;
import kotlin.jvm.internal.o;
import y10.n0;
import y10.o0;

/* loaded from: classes10.dex */
public final class c implements a {
    public c(n0 config) {
        o.g(config, "config");
    }

    @Override // lt2.a
    public Object a(Object obj, int i16, Matrix matrix, Rect clipRect, Rect contentRect, Rect viewRect) {
        String input = (String) obj;
        o.g(input, "input");
        o.g(matrix, "matrix");
        o.g(clipRect, "clipRect");
        o.g(contentRect, "contentRect");
        o.g(viewRect, "viewRect");
        return new o0(-1);
    }
}
