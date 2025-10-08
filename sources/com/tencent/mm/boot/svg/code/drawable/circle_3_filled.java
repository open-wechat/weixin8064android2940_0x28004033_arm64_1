package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class circle_3_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(16.4963f, 9.78201f);
            pathInstancePath.cubicTo(17.5344f, 7.50339f, 16.6898f, 4.76572f, 14.4767f, 3.48802f);
            pathInstancePath.cubicTo(12.124f, 2.12969f, 9.11565f, 2.93578f, 7.75732f, 5.28848f);
            pathInstancePath.cubicTo(6.39899f, 7.64118f, 7.20508f, 10.6496f, 9.55778f, 12.0079f);
            pathInstancePath.cubicTo(10.1574f, 12.3541f, 10.7995f, 12.5596f, 11.4461f, 12.6349f);
            pathInstancePath.cubicTo(12.5839f, 10.8492f, 14.5049f, 9.83462f, 16.4963f, 9.78201f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-16777216);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(6.57186f, 11.3989f);
            pathInstancePath2.cubicTo(4.06194f, 11.641f, 2.09961f, 13.756f, 2.09961f, 16.3294f);
            pathInstancePath2.cubicTo(2.09961f, 19.0653f, 4.31742f, 21.2831f, 7.05322f, 21.2831f);
            pathInstancePath2.cubicTo(9.78903f, 21.2831f, 12.0068f, 19.0653f, 12.0068f, 16.3294f);
            pathInstancePath2.cubicTo(12.0068f, 15.6322f, 11.8628f, 14.9687f, 11.6028f, 14.3669f);
            pathInstancePath2.cubicTo(9.47261f, 14.2737f, 7.62049f, 13.1092f, 6.57186f, 11.3989f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-16777216);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(19.3657f, 12.0453f);
            pathInstancePath3.cubicTo(17.137f, 10.7586f, 14.3241f, 11.4005f, 12.8596f, 13.4532f);
            pathInstancePath3.cubicTo(13.8164f, 15.2164f, 13.8988f, 17.4027f, 12.9144f, 19.2941f);
            pathInstancePath3.cubicTo(13.3056f, 19.8201f, 13.8082f, 20.2766f, 14.412f, 20.6252f);
            pathInstancePath3.cubicTo(16.7813f, 21.9931f, 19.8109f, 21.1814f, 21.1788f, 18.8121f);
            pathInstancePath3.cubicTo(22.5467f, 16.4428f, 21.7349f, 13.4132f, 19.3657f, 12.0453f);
            pathInstancePath3.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
