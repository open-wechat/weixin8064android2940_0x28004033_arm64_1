package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_video_call_off extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.0f, 0.0f, 24.0f, 0.0f, -1.0f, 24.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(2.575379f, 2.4540584f);
                pathInstancePath2.lineTo(19.545942f, 19.424622f);
                pathInstancePath2.lineTo(18.485281f, 20.485281f);
                pathInstancePath2.lineTo(1.5147187f, 3.5147185f);
                pathInstancePath2.lineTo(2.575379f, 2.4540584f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(2.053839f, 6.1754637f);
                pathInstancePath2.lineTo(14.378f, 18.499058f);
                pathInstancePath2.lineTo(3.0f, 18.5f);
                pathInstancePath2.cubicTo(2.4477153f, 18.5f, 2.0f, 18.052284f, 2.0f, 17.5f);
                pathInstancePath2.lineTo(2.0f, 6.5f);
                pathInstancePath2.cubicTo(2.0f, 6.3864017f, 2.0189416f, 6.2772274f, 2.053839f, 6.1754637f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(22.780869f, 7.4559298f);
                pathInstancePath2.cubicTo(22.92272f, 7.633243f, 23.0f, 7.8535533f, 23.0f, 8.080625f);
                pathInstancePath2.lineTo(23.0f, 15.919375f);
                pathInstancePath2.cubicTo(23.0f, 16.47166f, 22.552284f, 16.919374f, 22.0f, 16.919374f);
                pathInstancePath2.cubicTo(21.772928f, 16.919374f, 21.552618f, 16.842094f, 21.375305f, 16.700245f);
                pathInstancePath2.lineTo(18.0f, 14.0f);
                pathInstancePath2.lineTo(18.0f, 10.0f);
                pathInstancePath2.lineTo(21.375305f, 7.299756f);
                pathInstancePath2.cubicTo(21.806566f, 6.9547467f, 22.43586f, 7.0246677f, 22.780869f, 7.4559298f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(5.619f, 5.4990582f);
                pathInstancePath2.lineTo(16.0f, 5.5f);
                pathInstancePath2.cubicTo(16.552284f, 5.5f, 17.0f, 5.9477153f, 17.0f, 6.5f);
                pathInstancePath2.lineTo(17.0f, 16.879059f);
                pathInstancePath2.lineTo(5.619f, 5.4990582f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
