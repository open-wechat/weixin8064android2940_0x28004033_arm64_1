package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class free_float_entrance_icon extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 12;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
                Canvas canvas = (Canvas) objArr[0];
                Looper looper = (Looper) objArr[1];
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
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
                paintInstancePaint3.setColor(-2130706433);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(6.0f, 0.750244f);
                pathInstancePath.cubicTo(7.24264f, 0.750244f, 8.25f, 1.7576f, 8.25f, 3.00024f);
                pathInstancePath.lineTo(8.2496f, 4.24944f);
                pathInstancePath.lineTo(9.45013f, 4.25024f);
                pathInstancePath.cubicTo(9.75381f, 4.25024f, 10.0f, 4.49711f, 10.0f, 4.80443f);
                pathInstancePath.lineTo(10.0f, 10.1961f);
                pathInstancePath.cubicTo(10.0f, 10.5021f, 9.7518f, 10.7502f, 9.45013f, 10.7502f);
                pathInstancePath.lineTo(2.54987f, 10.7502f);
                pathInstancePath.cubicTo(2.24619f, 10.7502f, 2.0f, 10.5034f, 2.0f, 10.1961f);
                pathInstancePath.lineTo(2.0f, 4.80443f);
                pathInstancePath.cubicTo(2.0f, 4.49836f, 2.2482f, 4.25024f, 2.54987f, 4.25024f);
                pathInstancePath.lineTo(3.7496f, 4.24944f);
                pathInstancePath.lineTo(3.75f, 3.00024f);
                pathInstancePath.cubicTo(3.75f, 1.7576f, 4.75736f, 0.750244f, 6.0f, 0.750244f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.0f, 6.25024f);
                pathInstancePath.cubicTo(5.58579f, 6.25024f, 5.25f, 6.58603f, 5.25f, 7.00024f);
                pathInstancePath.cubicTo(5.25f, 7.30784f, 5.43517f, 7.57219f, 5.70013f, 7.68789f);
                pathInstancePath.lineTo(5.7f, 8.75024f);
                pathInstancePath.lineTo(6.3f, 8.75024f);
                pathInstancePath.lineTo(6.30104f, 7.68738f);
                pathInstancePath.cubicTo(6.56537f, 7.57141f, 6.75f, 7.30739f, 6.75f, 7.00024f);
                pathInstancePath.cubicTo(6.75f, 6.58603f, 6.41421f, 6.25024f, 6.0f, 6.25024f);
                pathInstancePath.close();
                pathInstancePath.moveTo(6.0f, 1.50024f);
                pathInstancePath.cubicTo(5.17157f, 1.50024f, 4.5f, 2.17182f, 4.5f, 3.00024f);
                pathInstancePath.lineTo(4.4996f, 4.24944f);
                pathInstancePath.lineTo(7.4996f, 4.24944f);
                pathInstancePath.lineTo(7.5f, 3.00024f);
                pathInstancePath.cubicTo(7.5f, 2.17182f, 6.82843f, 1.50024f, 6.0f, 1.50024f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
