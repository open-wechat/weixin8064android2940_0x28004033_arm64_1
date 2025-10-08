package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pay_transfer extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            paintInstancePaint3.setColor(-16777216);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 14.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(52.015984f, 26.5f);
            pathInstancePath.cubicTo(52.84441f, 26.5f, 53.515984f, 27.171574f, 53.515984f, 28.0f);
            pathInstancePath.cubicTo(53.515984f, 28.470095f, 53.295597f, 28.913002f, 52.920616f, 29.19651f);
            pathInstancePath.lineTo(34.561848f, 43.076824f);
            pathInstancePath.cubicTo(34.033195f, 43.476513f, 33.280624f, 43.37197f, 32.88093f, 42.84332f);
            pathInstancePath.cubicTo(32.647045f, 42.53397f, 32.577076f, 42.130657f, 32.693104f, 41.7606f);
            pathInstancePath.lineTo(35.596638f, 32.5f);
            pathInstancePath.lineTo(1.5f, 32.5f);
            pathInstancePath.lineTo(1.5f, 26.5f);
            pathInstancePath.lineTo(52.015984f, 26.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(21.115791f, 1.1566801f);
            pathInstancePath.cubicTo(21.349678f, 1.4660312f, 21.419645f, 1.8693439f, 21.30362f, 2.2393975f);
            pathInstancePath.lineTo(18.400084f, 11.5f);
            pathInstancePath.lineTo(52.5f, 11.5f);
            pathInstancePath.lineTo(52.5f, 17.5f);
            pathInstancePath.lineTo(1.9807396f, 17.5f);
            pathInstancePath.cubicTo(1.1523125f, 17.5f, 0.48073965f, 16.828426f, 0.48073965f, 16.0f);
            pathInstancePath.cubicTo(0.48073965f, 15.529904f, 0.70112365f, 15.086998f, 1.0761067f, 14.803489f);
            pathInstancePath.lineTo(19.434875f, 0.92317754f);
            pathInstancePath.cubicTo(19.963528f, 0.52348554f, 20.716099f, 0.6280282f, 21.115791f, 1.1566801f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
