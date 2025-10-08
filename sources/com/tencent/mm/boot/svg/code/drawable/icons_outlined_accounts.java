package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class icons_outlined_accounts extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
        paintInstancePaint7.setStrokeWidth(0.6f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(36.0f, 61.65f);
        pathInstancePath.cubicTo(50.166103f, 61.65f, 61.65f, 50.166103f, 61.65f, 36.0f);
        pathInstancePath.cubicTo(61.65f, 21.833897f, 50.166103f, 10.35f, 36.0f, 10.35f);
        pathInstancePath.cubicTo(21.833897f, 10.35f, 10.35f, 21.833897f, 10.35f, 36.0f);
        pathInstancePath.cubicTo(10.35f, 50.166103f, 21.833897f, 61.65f, 36.0f, 61.65f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 66.0f);
        pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
        pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
        pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
        pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint6);
        canvas.drawPath(pathInstancePath, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint5, looper);
        paintInstancePaint8.setStrokeWidth(1.2f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 19.0f, 0.0f, 1.0f, 22.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.125f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint4, looper);
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint8, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(32.50999f, 16.8125f);
        pathInstancePath2.cubicTo(33.027756f, 16.8125f, 33.44749f, 17.232233f, 33.44749f, 17.75f);
        pathInstancePath2.cubicTo(33.44749f, 18.04381f, 33.30975f, 18.320625f, 33.075386f, 18.49782f);
        pathInstancePath2.lineTo(21.601154f, 27.173014f);
        pathInstancePath2.cubicTo(21.270746f, 27.422821f, 20.80039f, 27.357483f, 20.550583f, 27.027075f);
        pathInstancePath2.cubicTo(20.404402f, 26.83373f, 20.360674f, 26.58166f, 20.43319f, 26.350376f);
        pathInstancePath2.lineTo(22.2479f, 20.5625f);
        pathInstancePath2.lineTo(0.9375f, 20.5625f);
        pathInstancePath2.lineTo(0.9375f, 16.8125f);
        pathInstancePath2.lineTo(32.50999f, 16.8125f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.197369f, 0.97292507f);
        pathInstancePath2.cubicTo(13.343549f, 1.1662695f, 13.387278f, 1.41834f, 13.314762f, 1.6496235f);
        pathInstancePath2.lineTo(11.5000515f, 7.4375f);
        pathInstancePath2.lineTo(32.8125f, 7.4375f);
        pathInstancePath2.lineTo(32.8125f, 11.1875f);
        pathInstancePath2.lineTo(1.2379622f, 11.1875f);
        pathInstancePath2.cubicTo(0.7201953f, 11.1875f, 0.30046228f, 10.767767f, 0.30046228f, 10.25f);
        pathInstancePath2.cubicTo(0.30046228f, 9.95619f, 0.43820226f, 9.679374f, 0.67256665f, 9.50218f);
        pathInstancePath2.lineTo(12.146797f, 0.82698596f);
        pathInstancePath2.cubicTo(12.477204f, 0.5771785f, 12.947561f, 0.6425176f, 13.197369f, 0.97292507f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint9);
        canvas.drawPath(pathInstancePath2, paintInstancePaint10);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
