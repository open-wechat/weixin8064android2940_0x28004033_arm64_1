package kj3;

import android.graphics.Matrix;

/* loaded from: classes10.dex */
public interface n {
    static /* synthetic */ lj3.a g(n nVar, Matrix matrix, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createEditorItem");
        }
        if ((i16 & 1) != 0) {
            matrix = null;
        }
        return nVar.o(matrix);
    }

    a f();

    lj3.a o(Matrix matrix);
}
