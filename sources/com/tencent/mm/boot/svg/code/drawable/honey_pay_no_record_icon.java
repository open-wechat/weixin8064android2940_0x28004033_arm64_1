package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class honey_pay_no_record_icon extends c {
    private final int width = 26;
    private final int height = 30;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 26;
        }
        if (i16 == 1) {
            return 30;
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
        canvas.save();
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -174.0f, 0.0f, 1.0f, -448.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-3684409);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(199.0f, 450.0f);
        pathInstancePath.cubicTo(199.55229f, 450.0f, 200.0f, 450.44772f, 200.0f, 451.0f);
        pathInstancePath.lineTo(200.0f, 477.0f);
        pathInstancePath.cubicTo(200.0f, 477.55228f, 199.55229f, 478.0f, 199.0f, 478.0f);
        pathInstancePath.lineTo(175.0f, 478.0f);
        pathInstancePath.cubicTo(174.44771f, 478.0f, 174.0f, 477.55228f, 174.0f, 477.0f);
        pathInstancePath.lineTo(174.0f, 451.0f);
        pathInstancePath.cubicTo(174.0f, 450.44772f, 174.44771f, 450.0f, 175.0f, 450.0f);
        pathInstancePath.lineTo(177.0f, 450.0f);
        pathInstancePath.cubicTo(177.55229f, 450.0f, 178.0f, 450.44772f, 178.0f, 451.0f);
        pathInstancePath.cubicTo(178.0f, 451.55228f, 177.55229f, 452.0f, 177.0f, 452.0f);
        pathInstancePath.lineTo(176.0f, 452.0f);
        pathInstancePath.lineTo(176.0f, 476.0f);
        pathInstancePath.lineTo(198.0f, 476.0f);
        pathInstancePath.lineTo(198.0f, 452.0f);
        pathInstancePath.lineTo(197.0f, 452.0f);
        pathInstancePath.cubicTo(196.44771f, 452.0f, 196.0f, 451.55228f, 196.0f, 451.0f);
        pathInstancePath.cubicTo(196.0f, 450.44772f, 196.44771f, 450.0f, 197.0f, 450.0f);
        pathInstancePath.lineTo(199.0f, 450.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(181.0f, 448.0f);
        pathInstancePath.cubicTo(181.55229f, 448.0f, 182.0f, 448.44772f, 182.0f, 449.0f);
        pathInstancePath.lineTo(182.0f, 453.0f);
        pathInstancePath.cubicTo(182.0f, 453.55228f, 181.55229f, 454.0f, 181.0f, 454.0f);
        pathInstancePath.cubicTo(180.44771f, 454.0f, 180.0f, 453.55228f, 180.0f, 453.0f);
        pathInstancePath.lineTo(180.0f, 449.0f);
        pathInstancePath.cubicTo(180.0f, 448.44772f, 180.44771f, 448.0f, 181.0f, 448.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(193.0f, 448.0f);
        pathInstancePath.cubicTo(193.55229f, 448.0f, 194.0f, 448.44772f, 194.0f, 449.0f);
        pathInstancePath.lineTo(194.0f, 453.0f);
        pathInstancePath.cubicTo(194.0f, 453.55228f, 193.55229f, 454.0f, 193.0f, 454.0f);
        pathInstancePath.cubicTo(192.44771f, 454.0f, 192.0f, 453.55228f, 192.0f, 453.0f);
        pathInstancePath.lineTo(192.0f, 449.0f);
        pathInstancePath.cubicTo(192.0f, 448.44772f, 192.44771f, 448.0f, 193.0f, 448.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(185.0f, 450.0f);
        pathInstancePath.lineTo(189.0f, 450.0f);
        pathInstancePath.cubicTo(189.55229f, 450.0f, 190.0f, 450.44772f, 190.0f, 451.0f);
        pathInstancePath.cubicTo(190.0f, 451.55228f, 189.55229f, 452.0f, 189.0f, 452.0f);
        pathInstancePath.lineTo(185.0f, 452.0f);
        pathInstancePath.cubicTo(184.44771f, 452.0f, 184.0f, 451.55228f, 184.0f, 451.0f);
        pathInstancePath.cubicTo(184.0f, 450.44772f, 184.44771f, 450.0f, 185.0f, 450.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(181.0f, 460.0f);
        pathInstancePath.lineTo(193.0f, 460.0f);
        pathInstancePath.cubicTo(193.55229f, 460.0f, 194.0f, 460.44772f, 194.0f, 461.0f);
        pathInstancePath.cubicTo(194.0f, 461.55228f, 193.55229f, 462.0f, 193.0f, 462.0f);
        pathInstancePath.lineTo(181.0f, 462.0f);
        pathInstancePath.cubicTo(180.44771f, 462.0f, 180.0f, 461.55228f, 180.0f, 461.0f);
        pathInstancePath.cubicTo(180.0f, 460.44772f, 180.44771f, 460.0f, 181.0f, 460.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(181.0f, 468.0f);
        pathInstancePath.lineTo(193.0f, 468.0f);
        pathInstancePath.cubicTo(193.55229f, 468.0f, 194.0f, 468.44772f, 194.0f, 469.0f);
        pathInstancePath.cubicTo(194.0f, 469.55228f, 193.55229f, 470.0f, 193.0f, 470.0f);
        pathInstancePath.lineTo(181.0f, 470.0f);
        pathInstancePath.cubicTo(180.44771f, 470.0f, 180.0f, 469.55228f, 180.0f, 469.0f);
        pathInstancePath.cubicTo(180.0f, 468.44772f, 180.44771f, 468.0f, 181.0f, 468.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
