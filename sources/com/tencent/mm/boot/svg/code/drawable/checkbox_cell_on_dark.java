package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_cell_on_dark extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16268960);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(22.0f, 11.135802f);
            pathInstancePath.cubicTo(22.0f, 4.924741f, 17.07526f, 0.0f, 10.864198f, 0.0f);
            pathInstancePath.cubicTo(4.924741f, 0.0f, 0.0f, 4.924741f, 0.0f, 11.135802f);
            pathInstancePath.cubicTo(0.0f, 17.07526f, 4.924741f, 22.0f, 10.864198f, 22.0f);
            pathInstancePath.cubicTo(17.07526f, 22.0f, 22.0f, 17.07526f, 22.0f, 11.135802f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(9.363961f, 14.313708f);
            pathInstancePath2.lineTo(6.0606604f, 11.010407f);
            pathInstancePath2.lineTo(5.0f, 12.071068f);
            pathInstancePath2.lineTo(8.656855f, 15.727922f);
            pathInstancePath2.cubicTo(9.047379f, 16.118446f, 9.680544f, 16.118446f, 10.071068f, 15.727922f);
            pathInstancePath2.lineTo(17.738329f, 8.06066f);
            pathInstancePath2.lineTo(17.738329f, 8.06066f);
            pathInstancePath2.lineTo(16.67767f, 7.0f);
            pathInstancePath2.lineTo(9.363961f, 14.313708f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
