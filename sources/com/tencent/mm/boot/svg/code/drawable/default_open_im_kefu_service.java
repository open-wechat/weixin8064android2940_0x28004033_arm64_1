package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_open_im_kefu_service extends c {
    private final int width = 144;
    private final int height = 144;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 144;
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
        paintInstancePaint3.setColor(-15432210);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 5.3725824f, 5.3725824f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.lineTo(132.0f, 0.0f);
        pathInstancePath.cubicTo(138.62741f, 0.0f, 144.0f, 5.3725824f, 144.0f, 12.0f);
        pathInstancePath.lineTo(144.0f, 132.0f);
        pathInstancePath.cubicTo(144.0f, 138.62741f, 138.62741f, 144.0f, 132.0f, 144.0f);
        pathInstancePath.lineTo(12.0f, 144.0f);
        pathInstancePath.cubicTo(5.3725824f, 144.0f, 0.0f, 138.62741f, 0.0f, 132.0f);
        pathInstancePath.lineTo(0.0f, 12.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 24.0f, 0.0f, 1.0f, 24.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(48.0f, 80.0f);
        pathInstancePath2.cubicTo(70.09139f, 80.0f, 88.0f, 64.77768f, 88.0f, 46.0f);
        pathInstancePath2.cubicTo(88.0f, 27.222319f, 70.09139f, 12.0f, 48.0f, 12.0f);
        pathInstancePath2.cubicTo(25.90861f, 12.0f, 8.0f, 27.222319f, 8.0f, 46.0f);
        pathInstancePath2.cubicTo(8.0f, 56.14562f, 13.227992f, 65.253334f, 21.519026f, 71.48293f);
        pathInstancePath2.lineTo(20.310637f, 81.878456f);
        pathInstancePath2.cubicTo(20.183098f, 82.97564f, 20.96915f, 83.96847f, 22.066332f, 84.09601f);
        pathInstancePath2.cubicTo(22.44153f, 84.13962f, 22.821411f, 84.07609f, 23.162004f, 83.91277f);
        pathInstancePath2.lineTo(35.093815f, 78.191345f);
        pathInstancePath2.cubicTo(39.14292f, 79.36389f, 43.484066f, 80.0f, 48.0f, 80.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
