package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_outlined_arrow extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
        Canvas canvas = (Canvas) objArr[0];
        Looper looper = (Looper) objArr[1];
        Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
        float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
        Paint paintInstancePaint = c.instancePaint(looper);
        paintInstancePaint.setFlags(385);
        paintInstancePaint.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint2 = c.instancePaint(looper);
        paintInstancePaint2.setFlags(385);
        paintInstancePaint2.setStyle(Paint.Style.STROKE);
        paintInstancePaint.setColor(-16777216);
        paintInstancePaint2.setStrokeWidth(1.0f);
        paintInstancePaint2.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint2.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint2.setStrokeMiter(4.0f);
        paintInstancePaint2.setPathEffect(null);
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 6.123234E-17f, 1.0f, 7.757359f, -1.0f, 6.123234E-17f, 18.792892f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.792893f, 3.4926407f);
        pathInstancePath.lineTo(13.792893f, 4.9926405f);
        pathInstancePath.lineTo(2.664f, 4.992f);
        pathInstancePath.lineTo(5.0961943f, 7.424621f);
        pathInstancePath.lineTo(4.035534f, 8.485281f);
        pathInstancePath.lineTo(0.14644662f, 4.5961943f);
        pathInstancePath.cubicTo(-0.048815537f, 4.400932f, -0.048815537f, 4.0843496f, 0.14644662f, 3.8890872f);
        pathInstancePath.lineTo(0.8535534f, 3.1819806f);
        pathInstancePath.lineTo(0.854f, 3.182f);
        pathInstancePath.lineTo(4.035534f, -7.1054274E-15f);
        pathInstancePath.lineTo(5.0961943f, 1.0606601f);
        pathInstancePath.lineTo(2.664f, 3.492f);
        pathInstancePath.lineTo(13.792893f, 3.4926407f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
