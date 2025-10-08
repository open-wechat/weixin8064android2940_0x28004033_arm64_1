package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_selected_game extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-15616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 6.4f);
        pathInstancePath.cubicTo(0.0f, 2.8653774f, 2.8653774f, 0.0f, 6.4f, 0.0f);
        pathInstancePath.lineTo(41.6f, 0.0f);
        pathInstancePath.cubicTo(45.13462f, 0.0f, 48.0f, 2.8653774f, 48.0f, 6.4f);
        pathInstancePath.lineTo(48.0f, 41.6f);
        pathInstancePath.cubicTo(48.0f, 45.13462f, 45.13462f, 48.0f, 41.6f, 48.0f);
        pathInstancePath.lineTo(6.4f, 48.0f);
        pathInstancePath.cubicTo(2.8653774f, 48.0f, 0.0f, 45.13462f, 0.0f, 41.6f);
        pathInstancePath.lineTo(0.0f, 6.4f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(37.20189f, 9.6f);
        pathInstancePath2.lineTo(41.72737f, 14.1254835f);
        pathInstancePath2.lineTo(23.89f, 31.962f);
        pathInstancePath2.lineTo(23.91362f, 31.98589f);
        pathInstancePath2.lineTo(19.388138f, 36.51137f);
        pathInstancePath2.lineTo(6.4f, 23.523235f);
        pathInstancePath2.lineTo(10.925484f, 18.997753f);
        pathInstancePath2.lineTo(19.365f, 27.437f);
        pathInstancePath2.lineTo(37.20189f, 9.6f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
