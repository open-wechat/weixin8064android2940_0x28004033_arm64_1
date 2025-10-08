package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_vip_empty extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            pathInstancePath.moveTo(28.666666f, 6.0f);
            pathInstancePath.cubicTo(29.403046f, 6.0f, 30.0f, 6.596954f, 30.0f, 7.3333335f);
            pathInstancePath.lineTo(30.0f, 24.666666f);
            pathInstancePath.cubicTo(30.0f, 25.403046f, 29.403046f, 26.0f, 28.666666f, 26.0f);
            pathInstancePath.lineTo(3.3333333f, 26.0f);
            pathInstancePath.cubicTo(2.5969536f, 26.0f, 2.0f, 25.403046f, 2.0f, 24.666666f);
            pathInstancePath.lineTo(2.0f, 7.3333335f);
            pathInstancePath.cubicTo(2.0f, 6.596954f, 2.5969536f, 6.0f, 3.3333333f, 6.0f);
            pathInstancePath.lineTo(28.666666f, 6.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(28.4f, 7.6f);
            pathInstancePath.lineTo(3.6f, 7.6f);
            pathInstancePath.lineTo(3.6f, 24.4f);
            pathInstancePath.lineTo(28.4f, 24.4f);
            pathInstancePath.lineTo(28.4f, 7.6f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(10.666667f, 20.666666f);
            pathInstancePath2.lineTo(14.053333f, 11.146667f);
            pathInstancePath2.lineTo(12.36f, 11.146667f);
            pathInstancePath2.lineTo(9.746667f, 18.906666f);
            pathInstancePath2.lineTo(9.706667f, 18.906666f);
            pathInstancePath2.lineTo(7.0933332f, 11.146667f);
            pathInstancePath2.lineTo(5.4f, 11.146667f);
            pathInstancePath2.lineTo(8.786667f, 20.666666f);
            pathInstancePath2.lineTo(10.666667f, 20.666666f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(16.613333f, 20.666666f);
            pathInstancePath2.lineTo(16.613333f, 11.146667f);
            pathInstancePath2.lineTo(15.053333f, 11.146667f);
            pathInstancePath2.lineTo(15.053333f, 20.666666f);
            pathInstancePath2.lineTo(16.613333f, 20.666666f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(20.04f, 20.666666f);
            pathInstancePath2.lineTo(20.04f, 17.013332f);
            pathInstancePath2.lineTo(22.4f, 17.013332f);
            pathInstancePath2.cubicTo(24.72f, 17.013332f, 25.88f, 16.026667f, 25.88f, 14.066667f);
            pathInstancePath2.cubicTo(25.88f, 12.12f, 24.72f, 11.146667f, 22.426666f, 11.146667f);
            pathInstancePath2.lineTo(18.48f, 11.146667f);
            pathInstancePath2.lineTo(18.48f, 20.666666f);
            pathInstancePath2.lineTo(20.04f, 20.666666f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(22.306667f, 15.68f);
            pathInstancePath2.lineTo(20.04f, 15.68f);
            pathInstancePath2.lineTo(20.04f, 12.48f);
            pathInstancePath2.lineTo(22.306667f, 12.48f);
            pathInstancePath2.cubicTo(22.986668f, 12.48f, 23.493334f, 12.6f, 23.813334f, 12.853333f);
            pathInstancePath2.cubicTo(24.133333f, 13.093333f, 24.306667f, 13.493333f, 24.306667f, 14.066667f);
            pathInstancePath2.cubicTo(24.306667f, 14.64f, 24.146667f, 15.053333f, 23.826666f, 15.306666f);
            pathInstancePath2.cubicTo(23.506666f, 15.546667f, 23.0f, 15.68f, 22.306667f, 15.68f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
