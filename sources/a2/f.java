package a2;

import android.graphics.Matrix;

/* loaded from: classes12.dex */
public abstract class f {
    public static final void a(float[] setFrom, Matrix matrix) {
        kotlin.jvm.internal.o.g(setFrom, "$this$setFrom");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        matrix.getValues(setFrom);
        float f16 = setFrom[0];
        float f17 = setFrom[1];
        float f18 = setFrom[2];
        float f19 = setFrom[3];
        float f26 = setFrom[4];
        float f27 = setFrom[5];
        float f28 = setFrom[6];
        float f29 = setFrom[7];
        float f36 = setFrom[8];
        setFrom[0] = f16;
        setFrom[1] = f19;
        setFrom[2] = 0.0f;
        setFrom[3] = f28;
        setFrom[4] = f17;
        setFrom[5] = f26;
        setFrom[6] = 0.0f;
        setFrom[7] = f29;
        setFrom[8] = 0.0f;
        setFrom[9] = 0.0f;
        setFrom[10] = 1.0f;
        setFrom[11] = 0.0f;
        setFrom[12] = f18;
        setFrom[13] = f27;
        setFrom[14] = 0.0f;
        setFrom[15] = f36;
    }
}
