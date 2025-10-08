package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import q51.w1;

/* loaded from: classes12.dex */
public class fav_list_img_default extends c {
    private final int width = w1.CTRL_INDEX;
    private final int height = 414;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return w1.CTRL_INDEX;
        }
        if (i16 == 1) {
            return 414;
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
            paintInstancePaint3.setColor(-1315861);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 225.0f, 0.0f, 1.0f, 114.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(228.0f, 119.822876f);
            pathInstancePath.lineTo(228.0f, 12.0f);
            pathInstancePath.lineTo(12.0f, 12.0f);
            pathInstancePath.lineTo(12.0f, 119.51874f);
            pathInstancePath.lineTo(80.73831f, 55.335876f);
            pathInstancePath.lineTo(162.56027f, 130.40851f);
            pathInstancePath.lineTo(150.84477f, 106.321465f);
            pathInstancePath.lineTo(184.2155f, 80.51195f);
            pathInstancePath.lineTo(228.0f, 119.822876f);
            pathInstancePath.lineTo(228.0f, 119.822876f);
            pathInstancePath.close();
            pathInstancePath.moveTo(5.9924946f, 0.0f);
            pathInstancePath.cubicTo(2.6829312f, 0.0f, 0.0f, 2.6830428f, 0.0f, 6.004041f);
            pathInstancePath.lineTo(0.0f, 179.99596f);
            pathInstancePath.cubicTo(0.0f, 183.3119f, 2.6953125f, 186.0f, 5.9924946f, 186.0f);
            pathInstancePath.lineTo(234.0075f, 186.0f);
            pathInstancePath.cubicTo(237.31706f, 186.0f, 240.0f, 183.31696f, 240.0f, 179.99596f);
            pathInstancePath.lineTo(240.0f, 6.004041f);
            pathInstancePath.cubicTo(240.0f, 2.6881008f, 237.30469f, 0.0f, 234.0075f, 0.0f);
            pathInstancePath.lineTo(5.9924946f, 0.0f);
            pathInstancePath.lineTo(5.9924946f, 0.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
