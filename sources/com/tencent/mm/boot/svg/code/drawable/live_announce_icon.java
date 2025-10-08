package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class live_announce_icon extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.2716f, 18.7008f);
        pathInstancePath.cubicTo(20.085f, 18.7008f, 19.8997f, 18.6703f, 19.7228f, 18.6103f);
        pathInstancePath.lineTo(13.4135f, 16.4216f);
        pathInstancePath.lineTo(14.9814f, 19.4379f);
        pathInstancePath.cubicTo(15.4255f, 20.2924f, 15.1006f, 21.3492f, 14.2557f, 21.7984f);
        pathInstancePath.cubicTo(14.0076f, 21.9302f, 13.7316f, 21.9991f, 13.4515f, 21.9991f);
        pathInstancePath.lineTo(10.8165f, 21.9991f);
        pathInstancePath.cubicTo(10.11f, 21.9991f, 9.47469f, 21.5643f, 9.21201f, 20.9011f);
        pathInstancePath.lineTo(6.91156f, 15.0945f);
        pathInstancePath.lineTo(6.69136f, 15.0945f);
        pathInstancePath.lineTo(6.69136f, 15.0946f);
        pathInstancePath.cubicTo(4.10039f, 15.0946f, 2.0f, 12.9705f, 2.0f, 10.3502f);
        pathInstancePath.cubicTo(2.0f, 7.72996f, 4.10039f, 5.60583f, 6.69136f, 5.60583f);
        pathInstancePath.lineTo(6.69136f, 5.60577f);
        pathInstancePath.lineTo(9.58808f, 5.60577f);
        pathInstancePath.lineTo(19.7228f, 2.08996f);
        pathInstancePath.cubicTo(20.6279f, 1.78342f, 21.6074f, 2.27699f, 21.9105f, 3.19239f);
        pathInstancePath.cubicTo(21.9698f, 3.3713f, 22.0f, 3.55874f, 22.0f, 3.74743f);
        pathInstancePath.lineTo(22.0f, 16.9529f);
        pathInstancePath.cubicTo(22.0f, 17.9182f, 21.2262f, 18.7008f, 20.2716f, 18.7008f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.58808f, 15.0945f);
        pathInstancePath.lineTo(11.3717f, 15.7133f);
        pathInstancePath.lineTo(13.67f, 20.135f);
        pathInstancePath.cubicTo(13.7335f, 20.257f, 13.687f, 20.408f, 13.5663f, 20.4722f);
        pathInstancePath.cubicTo(13.5309f, 20.491f, 13.4915f, 20.5009f, 13.4515f, 20.5009f);
        pathInstancePath.lineTo(10.8165f, 20.5009f);
        pathInstancePath.cubicTo(10.7156f, 20.5009f, 10.6248f, 20.4388f, 10.5873f, 20.344f);
        pathInstancePath.lineTo(8.50814f, 15.0945f);
        pathInstancePath.lineTo(9.58808f, 15.0945f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.69136f, 7.104f);
        pathInstancePath.lineTo(6.69136f, 7.10406f);
        pathInstancePath.cubicTo(4.91859f, 7.10406f, 3.48148f, 8.55741f, 3.48148f, 10.3502f);
        pathInstancePath.cubicTo(3.48148f, 12.143f, 4.91859f, 13.5964f, 6.69136f, 13.5964f);
        pathInstancePath.lineTo(6.69136f, 13.5963f);
        pathInstancePath.lineTo(8.37032f, 13.5963f);
        pathInstancePath.lineTo(8.37032f, 7.104f);
        pathInstancePath.lineTo(6.69136f, 7.104f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.8518f, 7.09628f);
        pathInstancePath.lineTo(20.1932f, 3.51065f);
        pathInstancePath.cubicTo(20.3225f, 3.46685f, 20.4624f, 3.53737f, 20.5057f, 3.66814f);
        pathInstancePath.cubicTo(20.5142f, 3.6937f, 20.5185f, 3.72047f, 20.5185f, 3.74743f);
        pathInstancePath.lineTo(20.5185f, 16.9529f);
        pathInstancePath.cubicTo(20.5185f, 17.0908f, 20.408f, 17.2026f, 20.2716f, 17.2026f);
        pathInstancePath.cubicTo(20.245f, 17.2026f, 20.2185f, 17.1982f, 20.1932f, 17.1897f);
        pathInstancePath.lineTo(9.8518f, 13.604f);
        pathInstancePath.lineTo(9.8518f, 7.09628f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
