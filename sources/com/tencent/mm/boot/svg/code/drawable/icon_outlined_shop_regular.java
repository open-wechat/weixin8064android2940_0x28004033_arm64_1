package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_shop_regular extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.0f, 7.0f);
        pathInstancePath.lineTo(8.0f, 6.0f);
        pathInstancePath.cubicTo(8.0f, 3.79086f, 9.79086f, 2.0f, 12.0f, 2.0f);
        pathInstancePath.cubicTo(14.2091f, 2.0f, 16.0f, 3.79086f, 16.0f, 6.0f);
        pathInstancePath.lineTo(16.0f, 7.0f);
        pathInstancePath.lineTo(18.9991f, 7.0f);
        pathInstancePath.cubicTo(19.5519f, 7.0f, 20.0f, 7.44892f, 20.0f, 8.00748f);
        pathInstancePath.lineTo(20.0f, 20.0081f);
        pathInstancePath.cubicTo(20.0f, 21.1082f, 19.1055f, 22.0f, 18.0059f, 22.0f);
        pathInstancePath.lineTo(5.99406f, 22.0f);
        pathInstancePath.cubicTo(4.89277f, 22.0f, 4.0f, 21.1066f, 4.0f, 20.0081f);
        pathInstancePath.lineTo(4.0f, 8.00748f);
        pathInstancePath.cubicTo(4.0f, 7.45107f, 4.44463f, 7.0f, 5.00087f, 7.0f);
        pathInstancePath.lineTo(8.0f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.2f, 7.0f);
        pathInstancePath.lineTo(14.8f, 7.0f);
        pathInstancePath.lineTo(14.8f, 6.0f);
        pathInstancePath.cubicTo(14.8f, 4.4536f, 13.5464f, 3.2f, 12.0f, 3.2f);
        pathInstancePath.cubicTo(10.4536f, 3.2f, 9.2f, 4.4536f, 9.2f, 6.0f);
        pathInstancePath.lineTo(9.2f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.0f, 8.2f);
        pathInstancePath.lineTo(5.2f, 8.2f);
        pathInstancePath.lineTo(5.2f, 20.0081f);
        pathInstancePath.cubicTo(5.2f, 20.4443f, 5.55592f, 20.8f, 5.99406f, 20.8f);
        pathInstancePath.lineTo(18.0059f, 20.8f);
        pathInstancePath.cubicTo(18.4438f, 20.8f, 18.8f, 20.4444f, 18.8f, 20.0081f);
        pathInstancePath.lineTo(18.8f, 8.2f);
        pathInstancePath.lineTo(16.0f, 8.2f);
        pathInstancePath.lineTo(16.0f, 11.0f);
        pathInstancePath.lineTo(14.8f, 11.0f);
        pathInstancePath.lineTo(14.8f, 8.2f);
        pathInstancePath.lineTo(9.2f, 8.2f);
        pathInstancePath.lineTo(9.2f, 11.0f);
        pathInstancePath.lineTo(8.0f, 11.0f);
        pathInstancePath.lineTo(8.0f, 8.2f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
