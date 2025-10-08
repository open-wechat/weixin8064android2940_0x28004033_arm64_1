package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outline_miniprogram_order extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(56.30078f, 5.144531f);
        pathInstancePath.cubicTo(59.44922f, 5.144531f, 61.527344f, 7.042969f, 61.703125f, 10.085938f);
        pathInstancePath.lineTo(61.714844f, 10.507812f);
        pathInstancePath.lineTo(61.710938f, 24.371094f);
        pathInstancePath.lineTo(58.11328f, 27.96875f);
        pathInstancePath.lineTo(58.11328f, 10.507812f);
        pathInstancePath.cubicTo(58.11328f, 9.328125f, 57.695312f, 8.820312f, 56.589844f, 8.75f);
        pathInstancePath.lineTo(56.30078f, 8.742188f);
        pathInstancePath.lineTo(15.699219f, 8.742188f);
        pathInstancePath.cubicTo(14.476562f, 8.742188f, 13.964844f, 9.15625f, 13.894531f, 10.226562f);
        pathInstancePath.lineTo(13.886719f, 10.507812f);
        pathInstancePath.lineTo(13.886719f, 61.492188f);
        pathInstancePath.cubicTo(13.886719f, 62.671875f, 14.304688f, 63.179688f, 15.410156f, 63.25f);
        pathInstancePath.lineTo(15.699219f, 63.257812f);
        pathInstancePath.lineTo(56.30078f, 63.257812f);
        pathInstancePath.cubicTo(57.523438f, 63.257812f, 58.035156f, 62.84375f, 58.10547f, 61.773438f);
        pathInstancePath.lineTo(58.11328f, 61.492188f);
        pathInstancePath.lineTo(58.11328f, 46.15625f);
        pathInstancePath.lineTo(61.710938f, 42.554688f);
        pathInstancePath.lineTo(61.714844f, 61.492188f);
        pathInstancePath.cubicTo(61.714844f, 64.63672f, 59.773438f, 66.67578f, 56.722656f, 66.84375f);
        pathInstancePath.lineTo(56.30078f, 66.85547f);
        pathInstancePath.lineTo(15.699219f, 66.85547f);
        pathInstancePath.cubicTo(12.550781f, 66.85547f, 10.472656f, 64.95703f, 10.296875f, 61.914062f);
        pathInstancePath.lineTo(10.285156f, 61.492188f);
        pathInstancePath.lineTo(10.285156f, 10.507812f);
        pathInstancePath.cubicTo(10.285156f, 7.363281f, 12.226562f, 5.324219f, 15.277344f, 5.15625f);
        pathInstancePath.lineTo(15.699219f, 5.144531f);
        pathInstancePath.close();
        pathInstancePath.moveTo(56.30078f, 5.144531f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(20.570312f, 18.0f);
        pathInstancePath2.lineTo(51.429688f, 18.0f);
        pathInstancePath2.lineTo(51.429688f, 21.601562f);
        pathInstancePath2.lineTo(20.570312f, 21.601562f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(20.570312f, 18.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(20.570312f, 30.855469f);
        pathInstancePath3.lineTo(46.285156f, 30.855469f);
        pathInstancePath3.lineTo(46.285156f, 34.45703f);
        pathInstancePath3.lineTo(20.570312f, 34.45703f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(20.570312f, 30.855469f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint6.setColor(-16268704);
        paintInstancePaint6.setStrokeWidth(1.2f);
        paintInstancePaint6.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint6.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint6.setStrokeMiter(4.0f);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 2.12132f, 2.12132f, -12.080901f, -2.12132f, 2.12132f, 45.478657f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(21.428877f, 14.583318f);
        pathInstancePath4.lineTo(11.142683f, 14.583318f);
        pathInstancePath4.lineTo(11.142683f, 10.298324f);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(34.804688f, 42.296875f);
        pathInstancePath5.lineTo(42.621094f, 50.117188f);
        pathInstancePath5.lineTo(63.16797f, 29.570312f);
        pathInstancePath5.lineTo(65.71484f, 32.117188f);
        pathInstancePath5.lineTo(42.621094f, 55.20703f);
        pathInstancePath5.lineTo(32.257812f, 44.84375f);
        pathInstancePath5.close();
        pathInstancePath5.moveTo(34.804688f, 42.296875f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 1);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
