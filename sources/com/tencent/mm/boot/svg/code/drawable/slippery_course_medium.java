package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class slippery_course_medium extends c {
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
        pathInstancePath.moveTo(19.8984f, 8.8999f);
        pathInstancePath.cubicTo(19.4901f, 10.6757f, 17.8997f, 12.0f, 16.0f, 12.0f);
        pathInstancePath.cubicTo(14.1003f, 12.0f, 12.5099f, 10.6757f, 12.1016f, 8.8999f);
        pathInstancePath.lineTo(2.0f, 8.8999f);
        pathInstancePath.lineTo(2.0f, 7.3999f);
        pathInstancePath.lineTo(12.0447f, 7.3999f);
        pathInstancePath.cubicTo(12.3342f, 5.47544f, 13.9948f, 4.0f, 16.0f, 4.0f);
        pathInstancePath.cubicTo(18.0193f, 4.0f, 19.6891f, 5.49628f, 19.9612f, 7.44059f);
        pathInstancePath.cubicTo(19.9593f, 7.42701f, 19.9573f, 7.41344f, 19.9553f, 7.3999f);
        pathInstancePath.lineTo(22.0f, 7.3999f);
        pathInstancePath.lineTo(22.0f, 8.8999f);
        pathInstancePath.lineTo(19.8984f, 8.8999f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.5f, 8.0f);
        pathInstancePath.cubicTo(18.5f, 9.38071f, 17.3807f, 10.5f, 16.0f, 10.5f);
        pathInstancePath.cubicTo(14.6193f, 10.5f, 13.5f, 9.38071f, 13.5f, 8.0f);
        pathInstancePath.cubicTo(13.5f, 6.61929f, 14.6193f, 5.5f, 16.0f, 5.5f);
        pathInstancePath.cubicTo(17.3807f, 5.5f, 18.5f, 6.61929f, 18.5f, 8.0f);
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
        pathInstancePath2.cubicTo(6.66615f, 20.0f, 5.53291f, 19.1244f, 5.14601f, 17.915f);
        pathInstancePath2.lineTo(2.0f, 17.915f);
        pathInstancePath2.lineTo(2.0f, 16.415f);
        pathInstancePath2.lineTo(5.0609f, 16.415f);
        pathInstancePath2.cubicTo(5.33303f, 15.0382f, 6.54722f, 14.0f, 8.00391f, 14.0f);
        pathInstancePath2.cubicTo(9.66076f, 14.0f, 11.0039f, 15.3431f, 11.0039f, 17.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(9.50391f, 17.0f);
        pathInstancePath2.cubicTo(9.50391f, 17.8284f, 8.83233f, 18.5f, 8.00391f, 18.5f);
        pathInstancePath2.cubicTo(7.17548f, 18.5f, 6.50391f, 17.8284f, 6.50391f, 17.0f);
        pathInstancePath2.cubicTo(6.50391f, 16.1716f, 7.17548f, 15.5f, 8.00391f, 15.5f);
        pathInstancePath2.cubicTo(8.83233f, 15.5f, 9.50391f, 16.1716f, 9.50391f, 17.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(11.0039f, 17.0f);
        pathInstancePath3.cubicTo(11.0039f, 17.3191f, 10.9546f, 17.6266f, 10.8623f, 17.915f);
        pathInstancePath3.lineTo(22.0f, 17.915f);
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
