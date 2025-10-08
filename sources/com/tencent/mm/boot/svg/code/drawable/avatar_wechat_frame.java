package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class avatar_wechat_frame extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        paintInstancePaint3.setColor(-372399);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 5.3725824f, 5.3725824f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.lineTo(108.0f, 0.0f);
        pathInstancePath.cubicTo(114.62742f, 0.0f, 120.0f, 5.3725824f, 120.0f, 12.0f);
        pathInstancePath.lineTo(120.0f, 108.0f);
        pathInstancePath.cubicTo(120.0f, 114.62742f, 114.62742f, 120.0f, 108.0f, 120.0f);
        pathInstancePath.lineTo(12.0f, 120.0f);
        pathInstancePath.cubicTo(5.3725824f, 120.0f, 0.0f, 114.62742f, 0.0f, 108.0f);
        pathInstancePath.lineTo(0.0f, 12.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 23.0f, 0.0f, 1.0f, 41.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(56.837322f, 34.38223f);
        pathInstancePath2.lineTo(56.837322f, 4.36973f);
        pathInstancePath2.lineTo(14.724756f, 4.36973f);
        pathInstancePath2.lineTo(14.724756f, 34.38223f);
        pathInstancePath2.lineTo(56.837322f, 34.38223f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(10.331462f, 1.1368684E-13f);
        pathInstancePath2.lineTo(61.230618f, 1.1368684E-13f);
        pathInstancePath2.lineTo(61.230618f, 38.7517f);
        pathInstancePath2.lineTo(10.331462f, 38.7517f);
        pathInstancePath2.lineTo(10.331462f, 1.1368684E-13f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(4.393229f, 38.7517f);
        pathInstancePath2.lineTo(1.6966473f, 38.7517f);
        pathInstancePath2.cubicTo(2.2737368E-13f, 38.7517f, 2.2746995E-13f, 37.909233f, 2.2746995E-13f, 37.909233f);
        pathInstancePath2.lineTo(2.489629f, 0.842595f);
        pathInstancePath2.cubicTo(2.515041f, 0.3670758f, 2.9129448f, -0.00428691f, 3.3924437f, -9.633928E-14f);
        pathInstancePath2.lineTo(6.938233f, -3.6742225E-5f);
        pathInstancePath2.lineTo(4.393229f, 38.7517f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(67.16885f, 38.7517f);
        pathInstancePath2.lineTo(64.62385f, -3.6742225E-5f);
        pathInstancePath2.lineTo(68.16964f, -9.633928E-14f);
        pathInstancePath2.cubicTo(68.64913f, -0.00428691f, 69.047035f, 0.3670758f, 69.07245f, 0.842595f);
        pathInstancePath2.lineTo(71.56208f, 37.909233f);
        pathInstancePath2.cubicTo(71.56208f, 37.909233f, 71.56208f, 38.7517f, 69.86543f, 38.7517f);
        pathInstancePath2.lineTo(67.16885f, 38.7517f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
