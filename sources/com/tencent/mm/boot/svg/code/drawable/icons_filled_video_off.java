package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_video_off extends c {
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
        pathInstancePath.moveTo(2.12978f, 5.24512f);
        pathInstancePath.cubicTo(1.55598f, 5.24512f, 1.09082f, 5.71028f, 1.09082f, 6.28408f);
        pathInstancePath.lineTo(1.09082f, 17.7127f);
        pathInstancePath.cubicTo(1.09082f, 18.2865f, 1.55598f, 18.7516f, 2.12978f, 18.7516f);
        pathInstancePath.lineTo(10.2083f, 18.7516f);
        pathInstancePath.cubicTo(10.0883f, 18.2518f, 10.0248f, 17.7301f, 10.0248f, 17.1935f);
        pathInstancePath.cubicTo(10.0248f, 13.5211f, 13.0018f, 10.5441f, 16.6741f, 10.5441f);
        pathInstancePath.cubicTo(16.8493f, 10.5441f, 17.0229f, 10.5509f, 17.1947f, 10.5642f);
        pathInstancePath.lineTo(17.1947f, 6.28408f);
        pathInstancePath.cubicTo(17.1947f, 5.71028f, 16.7296f, 5.24512f, 16.1558f, 5.24512f);
        pathInstancePath.lineTo(2.12978f, 5.24512f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(22.909f, 8.0782f);
        pathInstancePath2.lineTo(22.909f, 14.8774f);
        pathInstancePath2.cubicTo(22.1454f, 12.8226f, 20.395f, 11.2475f, 18.2337f, 10.728f);
        pathInstancePath2.lineTo(18.2337f, 9.92044f);
        pathInstancePath2.lineTo(21.1798f, 7.30167f);
        pathInstancePath2.cubicTo(21.8498f, 6.70609f, 22.909f, 7.18174f, 22.909f, 8.0782f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-436207616);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(22.2548f, 17.4116f);
        pathInstancePath3.cubicTo(22.2548f, 14.3991f, 19.8127f, 11.957f, 16.8002f, 11.957f);
        pathInstancePath3.cubicTo(13.7878f, 11.957f, 11.3457f, 14.3991f, 11.3457f, 17.4116f);
        pathInstancePath3.cubicTo(11.3457f, 20.424f, 13.7878f, 22.8661f, 16.8002f, 22.8661f);
        pathInstancePath3.cubicTo(19.8127f, 22.8661f, 22.2548f, 20.424f, 22.2548f, 17.4116f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(12.6544f, 17.4107f);
        pathInstancePath3.cubicTo(12.6544f, 16.5025f, 12.9465f, 15.6625f, 13.4418f, 14.9795f);
        pathInstancePath3.lineTo(19.2311f, 20.7687f);
        pathInstancePath3.cubicTo(18.5481f, 21.2641f, 17.7081f, 21.5562f, 16.7998f, 21.5562f);
        pathInstancePath3.cubicTo(14.5104f, 21.5562f, 12.6544f, 19.7002f, 12.6544f, 17.4107f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(20.1569f, 19.8432f);
        pathInstancePath3.lineTo(14.3673f, 14.0536f);
        pathInstancePath3.cubicTo(15.0505f, 13.5577f, 15.891f, 13.2653f, 16.7998f, 13.2653f);
        pathInstancePath3.cubicTo(19.0893f, 13.2653f, 20.9453f, 15.1213f, 20.9453f, 17.4107f);
        pathInstancePath3.cubicTo(20.9453f, 18.3195f, 20.6528f, 19.16f, 20.1569f, 19.8432f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
