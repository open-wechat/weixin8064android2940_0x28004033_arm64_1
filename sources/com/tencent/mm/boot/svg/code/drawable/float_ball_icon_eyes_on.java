package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_eyes_on extends c {
    private final int width = 18;
    private final int height = 18;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 18;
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
                paintInstancePaint3.setColor(-1);
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(1.7998f, 9.00001f);
                pathInstancePath.cubicTo(3.12719f, 6.28209f, 5.8529f, 4.4182f, 8.99981f, 4.4182f);
                pathInstancePath.cubicTo(12.1468f, 4.4182f, 14.8725f, 6.28209f, 16.1998f, 9.00001f);
                pathInstancePath.cubicTo(14.8725f, 11.7179f, 12.1468f, 13.5818f, 8.99981f, 13.5818f);
                pathInstancePath.cubicTo(5.8529f, 13.5818f, 3.12719f, 11.7179f, 1.7998f, 9.00001f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.2907f, 8.99995f);
                pathInstancePath.cubicTo(11.2907f, 10.2652f, 10.265f, 11.2908f, 8.99976f, 11.2908f);
                pathInstancePath.cubicTo(7.73452f, 11.2908f, 6.70885f, 10.2652f, 6.70885f, 8.99995f);
                pathInstancePath.cubicTo(6.70885f, 7.73471f, 7.73452f, 6.70903f, 8.99976f, 6.70903f);
                pathInstancePath.cubicTo(10.265f, 6.70903f, 11.2907f, 7.73471f, 11.2907f, 8.99995f);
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
