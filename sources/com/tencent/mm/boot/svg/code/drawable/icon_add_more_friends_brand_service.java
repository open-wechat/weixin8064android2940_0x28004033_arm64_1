package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_add_more_friends_brand_service extends c {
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
        paintInstancePaint3.setColor(-40634);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.889f, 6.4473f);
        pathInstancePath.lineTo(14.2209f, 6.4473f);
        pathInstancePath.lineTo(14.2209f, 3.10989f);
        pathInstancePath.cubicTo(14.2209f, 2.49662f, 13.7231f, 1.9989f, 13.1099f, 1.9989f);
        pathInstancePath.lineTo(3.11099f, 1.9989f);
        pathInstancePath.cubicTo(2.49772f, 1.9989f, 2.0f, 2.49662f, 2.0f, 3.10989f);
        pathInstancePath.lineTo(2.0f, 16.4417f);
        pathInstancePath.cubicTo(2.0f, 17.055f, 2.49772f, 17.5527f, 3.11099f, 17.5527f);
        pathInstancePath.lineTo(12.2633f, 17.5527f);
        pathInstancePath.lineTo(10.7013f, 20.348f);
        pathInstancePath.cubicTo(10.288f, 21.0879f, 10.8235f, 22.0011f, 11.6723f, 22.0011f);
        pathInstancePath.lineTo(20.889f, 22.0011f);
        pathInstancePath.cubicTo(21.5023f, 22.0011f, 22.0f, 21.5034f, 22.0f, 20.8901f);
        pathInstancePath.lineTo(22.0f, 7.55828f);
        pathInstancePath.cubicTo(22.0f, 6.94502f, 21.5023f, 6.4473f, 20.889f, 6.4473f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.33319f, 3.33431f);
        pathInstancePath.lineTo(12.8877f, 3.33431f);
        pathInstancePath.lineTo(12.8877f, 16.2218f);
        pathInstancePath.lineTo(3.33319f, 16.2218f);
        pathInstancePath.lineTo(3.33319f, 3.33431f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.6668f, 20.6679f);
        pathInstancePath.lineTo(12.05f, 20.6679f);
        pathInstancePath.lineTo(14.0453f, 17.095f);
        pathInstancePath.cubicTo(14.1187f, 16.9661f, 14.1653f, 16.8261f, 14.192f, 16.6817f);
        pathInstancePath.cubicTo(14.1964f, 16.6617f, 14.1986f, 16.6417f, 14.2009f, 16.6217f);
        pathInstancePath.cubicTo(14.2053f, 16.5928f, 14.2075f, 16.5639f, 14.2098f, 16.5373f);
        pathInstancePath.cubicTo(14.212f, 16.5062f, 14.2186f, 16.4751f, 14.2186f, 16.444f);
        pathInstancePath.lineTo(14.2186f, 15.8329f);
        pathInstancePath.lineTo(17.9716f, 15.8329f);
        pathInstancePath.lineTo(17.9716f, 14.4997f);
        pathInstancePath.lineTo(14.2186f, 14.4997f);
        pathInstancePath.lineTo(14.2186f, 12.3511f);
        pathInstancePath.lineTo(18.9892f, 12.3511f);
        pathInstancePath.lineTo(18.9892f, 11.0179f);
        pathInstancePath.lineTo(14.2186f, 11.0179f);
        pathInstancePath.lineTo(14.2186f, 7.7827f);
        pathInstancePath.lineTo(20.6646f, 7.7827f);
        pathInstancePath.lineTo(20.6646f, 20.6702f);
        pathInstancePath.lineTo(20.6668f, 20.6679f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-40634);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.3324f, 5.53851f);
        pathInstancePath2.cubicTo(10.3324f, 6.77171f, 9.33474f, 7.77604f, 8.11043f, 7.77604f);
        pathInstancePath2.cubicTo(6.88612f, 7.77604f, 5.88846f, 6.77171f, 5.88846f, 5.53851f);
        pathInstancePath2.lineTo(5.88846f, 4.96524f);
        pathInstancePath2.lineTo(4.55527f, 4.96524f);
        pathInstancePath2.lineTo(4.55527f, 5.53851f);
        pathInstancePath2.cubicTo(4.55527f, 7.50718f, 6.15065f, 9.10922f, 8.11043f, 9.10922f);
        pathInstancePath2.cubicTo(10.0702f, 9.10922f, 11.6656f, 7.50718f, 11.6656f, 5.53851f);
        pathInstancePath2.lineTo(11.6656f, 4.96524f);
        pathInstancePath2.lineTo(10.3324f, 4.96524f);
        pathInstancePath2.lineTo(10.3324f, 5.53851f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
