package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_info extends c {
    private final int width = 29;
    private final int height = 27;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 29;
        }
        if (i16 == 1) {
            return 27;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -333.0f, 0.0f, 1.0f, -227.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16268960);
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 335.0f, 0.0f, 1.0f, 229.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.0f, 24.0f);
            pathInstancePath.cubicTo(5.372583f, 24.0f, 0.0f, 18.627417f, 0.0f, 12.0f);
            pathInstancePath.cubicTo(0.0f, 5.372583f, 5.372583f, 0.0f, 12.0f, 0.0f);
            pathInstancePath.cubicTo(18.627417f, 0.0f, 24.0f, 5.372583f, 24.0f, 12.0f);
            pathInstancePath.cubicTo(24.0f, 18.627417f, 18.627417f, 24.0f, 12.0f, 24.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 22.56f);
            pathInstancePath.cubicTo(17.832127f, 22.56f, 22.56f, 17.832127f, 22.56f, 12.0f);
            pathInstancePath.cubicTo(22.56f, 6.167873f, 17.832127f, 1.44f, 12.0f, 1.44f);
            pathInstancePath.cubicTo(6.167873f, 1.44f, 1.44f, 6.167873f, 1.44f, 12.0f);
            pathInstancePath.cubicTo(1.44f, 17.832127f, 6.167873f, 22.56f, 12.0f, 22.56f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.28f, 9.6f);
            pathInstancePath.lineTo(12.719999f, 9.6f);
            pathInstancePath.lineTo(12.719999f, 18.0f);
            pathInstancePath.lineTo(11.28f, 18.0f);
            pathInstancePath.lineTo(11.28f, 9.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 8.4f);
            pathInstancePath.cubicTo(11.337258f, 8.4f, 10.8f, 7.8627415f, 10.8f, 7.2f);
            pathInstancePath.cubicTo(10.8f, 6.537258f, 11.337258f, 6.0f, 12.0f, 6.0f);
            pathInstancePath.cubicTo(12.662742f, 6.0f, 13.2f, 6.537258f, 13.2f, 7.2f);
            pathInstancePath.cubicTo(13.2f, 7.8627415f, 12.662742f, 8.4f, 12.0f, 8.4f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(14211288);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(333.0f, 227.0f);
            pathInstancePath2.lineTo(362.0f, 227.0f);
            pathInstancePath2.lineTo(362.0f, 254.0f);
            pathInstancePath2.lineTo(333.0f, 254.0f);
            pathInstancePath2.lineTo(333.0f, 227.0f);
            pathInstancePath2.close();
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
