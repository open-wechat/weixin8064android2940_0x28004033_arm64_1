package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class slippery_course_regular extends c {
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
        pathInstancePath.moveTo(19.9553f, 8.5999f);
        pathInstancePath.cubicTo(19.6659f, 10.5245f, 18.0053f, 12.0f, 16.0f, 12.0f);
        pathInstancePath.cubicTo(13.9948f, 12.0f, 12.3341f, 10.5245f, 12.0447f, 8.5999f);
        pathInstancePath.lineTo(2.0f, 8.5999f);
        pathInstancePath.lineTo(2.0f, 7.3999f);
        pathInstancePath.lineTo(12.0447f, 7.3999f);
        pathInstancePath.cubicTo(12.3342f, 5.47544f, 13.9948f, 4.0f, 16.0f, 4.0f);
        pathInstancePath.cubicTo(18.0193f, 4.0f, 19.6891f, 5.49628f, 19.9612f, 7.44059f);
        pathInstancePath.cubicTo(19.9593f, 7.42701f, 19.9573f, 7.41344f, 19.9553f, 7.3999f);
        pathInstancePath.lineTo(22.0f, 7.3999f);
        pathInstancePath.lineTo(22.0f, 8.5999f);
        pathInstancePath.lineTo(19.9553f, 8.5999f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.8f, 8.0f);
        pathInstancePath.cubicTo(18.8f, 9.5464f, 17.5464f, 10.8f, 16.0f, 10.8f);
        pathInstancePath.cubicTo(14.4536f, 10.8f, 13.2f, 9.5464f, 13.2f, 8.0f);
        pathInstancePath.cubicTo(13.2f, 6.4536f, 14.4536f, 5.2f, 16.0f, 5.2f);
        pathInstancePath.cubicTo(17.5464f, 5.2f, 18.8f, 6.4536f, 18.8f, 8.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.0039f, 17.0f);
        pathInstancePath2.cubicTo(11.0039f, 18.6569f, 9.66076f, 20.0f, 8.00391f, 20.0f);
        pathInstancePath2.cubicTo(6.55785f, 20.0f, 5.35076f, 18.9769f, 5.06701f, 17.615f);
        pathInstancePath2.lineTo(2.0f, 17.615f);
        pathInstancePath2.lineTo(2.0f, 16.415f);
        pathInstancePath2.lineTo(5.0609f, 16.415f);
        pathInstancePath2.cubicTo(5.33303f, 15.0382f, 6.54722f, 14.0f, 8.00391f, 14.0f);
        pathInstancePath2.cubicTo(9.66076f, 14.0f, 11.0039f, 15.3431f, 11.0039f, 17.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(9.80391f, 17.0f);
        pathInstancePath2.cubicTo(9.80391f, 17.9941f, 8.99802f, 18.8f, 8.00391f, 18.8f);
        pathInstancePath2.cubicTo(7.00979f, 18.8f, 6.20391f, 17.9941f, 6.20391f, 17.0f);
        pathInstancePath2.cubicTo(6.20391f, 16.0059f, 7.00979f, 15.2f, 8.00391f, 15.2f);
        pathInstancePath2.cubicTo(8.99802f, 15.2f, 9.80391f, 16.0059f, 9.80391f, 17.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(11.0039f, 17.0f);
        pathInstancePath3.cubicTo(11.0039f, 17.2108f, 10.9827f, 17.4165f, 10.9413f, 17.615f);
        pathInstancePath3.lineTo(22.0f, 17.615f);
        pathInstancePath3.lineTo(22.0f, 16.415f);
        pathInstancePath3.lineTo(10.9474f, 16.415f);
        pathInstancePath3.cubicTo(10.9848f, 16.6042f, 11.0039f, 16.7998f, 11.0039f, 17.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
