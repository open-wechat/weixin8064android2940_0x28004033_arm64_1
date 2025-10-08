package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_star_identify_enterprise_sold extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.571429f, 0.0f, 1.0f, 3.571429f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-15432210);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(23.73465f, 0.9581761f);
        pathInstancePath.lineTo(26.126421f, 6.731255f);
        pathInstancePath.lineTo(31.898968f, 9.122494f);
        pathInstancePath.cubicTo(32.497654f, 9.370478f, 32.781956f, 10.05684f, 32.53397f, 10.655527f);
        pathInstancePath.lineTo(30.142637f, 16.42726f);
        pathInstancePath.lineTo(32.53397f, 22.201616f);
        pathInstancePath.cubicTo(32.781956f, 22.800303f, 32.497654f, 23.486666f, 31.898968f, 23.73465f);
        pathInstancePath.lineTo(26.125225f, 26.126146f);
        pathInstancePath.lineTo(23.73465f, 31.898968f);
        pathInstancePath.cubicTo(23.486666f, 32.497654f, 22.800303f, 32.781956f, 22.201616f, 32.53397f);
        pathInstancePath.lineTo(16.429222f, 30.142363f);
        pathInstancePath.lineTo(10.655527f, 32.53397f);
        pathInstancePath.cubicTo(10.05684f, 32.781956f, 9.370478f, 32.497654f, 9.122494f, 31.898968f);
        pathInstancePath.lineTo(6.7303348f, 26.124952f);
        pathInstancePath.lineTo(0.9581761f, 23.73465f);
        pathInstancePath.cubicTo(0.35948908f, 23.486666f, 0.07518837f, 22.800303f, 0.32317263f, 22.201616f);
        pathInstancePath.lineTo(2.7141187f, 16.428947f);
        pathInstancePath.lineTo(0.32317263f, 10.655527f);
        pathInstancePath.cubicTo(0.07518837f, 10.05684f, 0.35948908f, 9.370478f, 0.9581761f, 9.122494f);
        pathInstancePath.lineTo(6.731529f, 6.730061f);
        pathInstancePath.lineTo(9.122494f, 0.9581761f);
        pathInstancePath.cubicTo(9.370478f, 0.35948908f, 10.05684f, 0.07518837f, 10.655527f, 0.32317263f);
        pathInstancePath.lineTo(16.427532f, 2.7138445f);
        pathInstancePath.lineTo(22.201616f, 0.32317263f);
        pathInstancePath.cubicTo(22.800303f, 0.07518837f, 23.486666f, 0.35948908f, 23.73465f, 0.9581761f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.467633f, 19.994099f);
        pathInstancePath2.lineTo(23.799828f, 10.661904f);
        pathInstancePath2.lineTo(25.570707f, 12.432784f);
        pathInstancePath2.lineTo(15.225742f, 22.77345f);
        pathInstancePath2.cubicTo(14.809213f, 23.190039f, 14.133837f, 23.1899f, 13.717364f, 22.773252f);
        pathInstancePath2.cubicTo(13.717325f, 22.773214f, 13.717287f, 22.773176f, 13.717364f, 22.773022f);
        pathInstancePath2.lineTo(8.095238f, 17.14683f);
        pathInstancePath2.lineTo(8.095238f, 17.14683f);
        pathInstancePath2.lineTo(9.8578005f, 15.384266f);
        pathInstancePath2.lineTo(14.467633f, 19.994099f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
