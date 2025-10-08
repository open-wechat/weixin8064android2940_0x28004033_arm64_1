package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class shopping_bag_filled extends c {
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
        pathInstancePath.moveTo(7.5f, 7.0f);
        pathInstancePath.lineTo(7.5f, 6.5f);
        pathInstancePath.cubicTo(7.5f, 4.01472f, 9.51472f, 2.0f, 12.0f, 2.0f);
        pathInstancePath.cubicTo(14.4853f, 2.0f, 16.5f, 4.01472f, 16.5f, 6.5f);
        pathInstancePath.lineTo(16.5f, 7.0f);
        pathInstancePath.lineTo(18.9991f, 7.0f);
        pathInstancePath.cubicTo(19.5519f, 7.0f, 20.0f, 7.44892f, 20.0f, 8.00748f);
        pathInstancePath.lineTo(20.0f, 20.0081f);
        pathInstancePath.cubicTo(20.0f, 21.1082f, 19.1055f, 22.0f, 18.0059f, 22.0f);
        pathInstancePath.lineTo(5.99406f, 22.0f);
        pathInstancePath.cubicTo(4.89277f, 22.0f, 4.0f, 21.1066f, 4.0f, 20.0081f);
        pathInstancePath.lineTo(4.0f, 8.00748f);
        pathInstancePath.cubicTo(4.0f, 7.45107f, 4.44463f, 7.0f, 5.00087f, 7.0f);
        pathInstancePath.lineTo(7.5f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.0f, 7.0f);
        pathInstancePath.lineTo(15.0f, 7.0f);
        pathInstancePath.lineTo(15.0f, 6.5f);
        pathInstancePath.cubicTo(15.0f, 4.84315f, 13.6569f, 3.5f, 12.0f, 3.5f);
        pathInstancePath.cubicTo(10.3431f, 3.5f, 9.0f, 4.84315f, 9.0f, 6.5f);
        pathInstancePath.lineTo(9.0f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.5f, 7.0f);
        pathInstancePath.lineTo(7.5f, 11.0f);
        pathInstancePath.lineTo(9.0f, 11.0f);
        pathInstancePath.lineTo(9.0f, 7.0f);
        pathInstancePath.lineTo(7.5f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0f, 7.0f);
        pathInstancePath.lineTo(15.0f, 11.0f);
        pathInstancePath.lineTo(16.5f, 11.0f);
        pathInstancePath.lineTo(16.5f, 7.0f);
        pathInstancePath.lineTo(15.0f, 7.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
