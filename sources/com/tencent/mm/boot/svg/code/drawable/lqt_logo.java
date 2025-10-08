package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lqt_logo extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        paintInstancePaint3.setColor(-526345);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(24.0f, 0.0f);
        pathInstancePath.cubicTo(37.254837f, 0.0f, 48.0f, 10.745165f, 48.0f, 24.0f);
        pathInstancePath.cubicTo(48.0f, 37.254837f, 37.254837f, 48.0f, 24.0f, 48.0f);
        pathInstancePath.cubicTo(10.745165f, 48.0f, 0.0f, 37.254837f, 0.0f, 24.0f);
        pathInstancePath.cubicTo(0.0f, 10.745165f, 10.745165f, 0.0f, 24.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.5f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(9.433333f, 4.0E-4f);
        pathInstancePath2.lineTo(5.284f, 4.0E-4f);
        pathInstancePath2.cubicTo(5.06f, 4.0E-4f, 4.848f, 0.1004f, 4.7106667f, 0.27373335f);
        pathInstancePath2.lineTo(-4.5593158E-14f, 6.183067f);
        pathInstancePath2.lineTo(6.616f, 6.183067f);
        pathInstancePath2.lineTo(9.433333f, 4.0E-4f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(26.6664f, 6.182667f);
        pathInstancePath3.lineTo(21.687733f, 0.26f);
        pathInstancePath3.cubicTo(21.549067f, 0.096f, 21.343733f, -3.7895614E-14f, 21.1264f, -3.7895614E-14f);
        pathInstancePath3.lineTo(17.255733f, -3.7895614E-14f);
        pathInstancePath3.lineTo(20.0744f, 6.182667f);
        pathInstancePath3.lineTo(26.6664f, 6.182667f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(15.438533f, 4.0E-4f);
        pathInstancePath4.lineTo(11.250533f, 4.0E-4f);
        pathInstancePath4.lineTo(8.4332f, 6.183067f);
        pathInstancePath4.lineTo(18.254534f, 6.183067f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(0.020666666f, 7.8377333f);
        pathInstancePath5.lineTo(10.602f, 21.751066f);
        pathInstancePath5.lineTo(6.4686666f, 7.8377333f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(8.187333f, 7.8377333f);
        pathInstancePath6.lineTo(12.871333f, 23.6404f);
        pathInstancePath6.cubicTo(12.919333f, 23.845734f, 13.11f, 24.0004f, 13.340667f, 24.0004f);
        pathInstancePath6.cubicTo(13.57f, 24.0004f, 13.763333f, 23.845734f, 13.811334f, 23.6404f);
        pathInstancePath6.lineTo(18.492666f, 7.8377333f);
        pathInstancePath6.lineTo(8.187333f, 7.8377333f);
        pathInstancePath6.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath6, 2);
        canvas.drawPath(pathInstancePath6, paintInstancePaint9);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath7 = c.instancePath(looper);
        pathInstancePath7.moveTo(26.6664f, 7.8377333f);
        pathInstancePath7.lineTo(16.083733f, 21.751066f);
        pathInstancePath7.lineTo(20.217066f, 7.8377333f);
        pathInstancePath7.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath7, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath7, 2);
        canvas.drawPath(pathInstancePath7, paintInstancePaint10);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
