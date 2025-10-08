package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_icons_outlined_arrow_down extends c {
    private final int width = 24;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 24;
        }
        if (i16 == 1) {
            return 12;
        }
        if (i16 == 2) {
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 6.123234E-17f, -1.0f, 18.015514f, 1.0f, 6.123234E-17f, -5.973946f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(8.428004f, 0.5961624f);
            pathInstancePath.lineTo(9.488665f, -0.46449777f);
            pathInstancePath.lineTo(15.267562f, 5.3143992f);
            pathInstancePath.cubicTo(15.657687f, 5.7045245f, 15.661147f, 6.3335824f, 15.267562f, 6.727168f);
            pathInstancePath.lineTo(9.488665f, 12.506065f);
            pathInstancePath.lineTo(8.428004f, 11.445405f);
            pathInstancePath.lineTo(13.852626f, 6.0207834f);
            pathInstancePath.lineTo(8.428004f, 0.5961624f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
