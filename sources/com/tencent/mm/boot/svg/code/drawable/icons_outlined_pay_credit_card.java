package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_credit_card extends c {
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(63.02459f, 12.0f);
            pathInstancePath.cubicTo(64.66786f, 12.0f, 66.0f, 13.333893f, 66.0f, 15.002615f);
            pathInstancePath.lineTo(66.0f, 56.997383f);
            pathInstancePath.cubicTo(66.0f, 58.65568f, 64.63409f, 60.0f, 63.02459f, 60.0f);
            pathInstancePath.lineTo(8.9754095f, 60.0f);
            pathInstancePath.cubicTo(7.332136f, 60.0f, 6.0f, 58.666107f, 6.0f, 56.997383f);
            pathInstancePath.lineTo(6.0f, 15.002615f);
            pathInstancePath.cubicTo(6.0f, 13.3443165f, 7.3659167f, 12.0f, 8.9754095f, 12.0f);
            pathInstancePath.lineTo(63.02459f, 12.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(62.4f, 15.6f);
            pathInstancePath.lineTo(9.6f, 15.6f);
            pathInstancePath.lineTo(9.6f, 56.4f);
            pathInstancePath.lineTo(62.4f, 56.4f);
            pathInstancePath.lineTo(62.4f, 15.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(24.0f, 36.0f);
            pathInstancePath.cubicTo(25.656855f, 36.0f, 27.0f, 37.343147f, 27.0f, 39.0f);
            pathInstancePath.lineTo(27.0f, 45.0f);
            pathInstancePath.cubicTo(27.0f, 46.656853f, 25.656855f, 48.0f, 24.0f, 48.0f);
            pathInstancePath.lineTo(18.0f, 48.0f);
            pathInstancePath.cubicTo(16.343145f, 48.0f, 15.0f, 46.656853f, 15.0f, 45.0f);
            pathInstancePath.lineTo(15.0f, 39.0f);
            pathInstancePath.cubicTo(15.0f, 37.343147f, 16.343145f, 36.0f, 18.0f, 36.0f);
            pathInstancePath.lineTo(24.0f, 36.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.4f, 39.6f);
            pathInstancePath.lineTo(18.6f, 39.6f);
            pathInstancePath.lineTo(18.6f, 44.4f);
            pathInstancePath.lineTo(23.4f, 44.4f);
            pathInstancePath.lineTo(23.4f, 39.6f);
            pathInstancePath.close();
            pathInstancePath.moveTo(57.0f, 24.0f);
            pathInstancePath.lineTo(57.0f, 27.6f);
            pathInstancePath.lineTo(15.0f, 27.6f);
            pathInstancePath.lineTo(15.0f, 24.0f);
            pathInstancePath.lineTo(57.0f, 24.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
