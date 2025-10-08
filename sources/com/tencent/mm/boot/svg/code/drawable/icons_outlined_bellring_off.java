package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_bellring_off extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(39.0f, 60.00001f);
        pathInstancePath.lineTo(39.0f, 60.6f);
        pathInstancePath.cubicTo(39.0f, 62.256855f, 37.656853f, 63.6f, 36.0f, 63.6f);
        pathInstancePath.cubicTo(34.343147f, 63.6f, 33.0f, 62.256855f, 33.0f, 60.6f);
        pathInstancePath.lineTo(33.0f, 60.0f);
        pathInstancePath.lineTo(15.560121f, 60.0f);
        pathInstancePath.cubicTo(14.921177f, 60.0f, 14.2989235f, 59.795994f, 13.784002f, 59.4177f);
        pathInstancePath.cubicTo(12.448801f, 58.43678f, 12.161601f, 56.55919f, 13.142524f, 55.223988f);
        pathInstancePath.cubicTo(16.380814f, 50.815952f, 18.0f, 46.407974f, 18.0f, 42.0f);
        pathInstancePath.lineTo(18.0f, 30.0f);
        pathInstancePath.cubicTo(18.0f, 27.92808f, 18.350065f, 25.937923f, 18.994276f, 24.085447f);
        pathInstancePath.lineTo(21.91342f, 27.004591f);
        pathInstancePath.cubicTo(21.707672f, 27.974428f, 21.6f, 28.976965f, 21.6f, 30.0f);
        pathInstancePath.lineTo(21.6f, 42.0f);
        pathInstancePath.cubicTo(21.6f, 46.890984f, 19.945477f, 51.706535f, 16.722664f, 56.40008f);
        pathInstancePath.lineTo(36.000015f, 56.4f);
        pathInstancePath.lineTo(51.30889f, 56.400063f);
        pathInstancePath.lineTo(54.90891f, 60.00008f);
        pathInstancePath.lineTo(39.0f, 60.00001f);
        pathInstancePath.close();
        pathInstancePath.moveTo(56.414642f, 51.32347f);
        pathInstancePath.lineTo(67.27494f, 62.183765f);
        pathInstancePath.lineTo(64.729355f, 64.72935f);
        pathInstancePath.lineTo(14.545586f, 14.545585f);
        pathInstancePath.lineTo(17.091171f, 12.0f);
        pathInstancePath.lineTo(22.825727f, 17.734556f);
        pathInstancePath.cubicTo(24.80219f, 15.612583f, 27.285189f, 13.968691f, 30.08219f, 12.995409f);
        pathInstancePath.cubicTo(30.028131f, 12.671648f, 30.0f, 12.339109f, 30.0f, 12.0f);
        pathInstancePath.cubicTo(30.0f, 8.686292f, 32.68629f, 6.0f, 36.0f, 6.0f);
        pathInstancePath.cubicTo(39.31371f, 6.0f, 42.0f, 8.686292f, 42.0f, 12.0f);
        pathInstancePath.cubicTo(42.0f, 12.339109f, 41.971867f, 12.671648f, 41.91781f, 12.995409f);
        pathInstancePath.cubicTo(48.951862f, 15.443072f, 54.0f, 22.132008f, 54.0f, 30.0f);
        pathInstancePath.lineTo(54.0f, 42.0f);
        pathInstancePath.cubicTo(54.0f, 45.107822f, 54.804882f, 48.21565f, 56.414642f, 51.32347f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.371933f, 20.280764f);
        pathInstancePath.lineTo(50.701653f, 45.61048f);
        pathInstancePath.cubicTo(50.500984f, 44.412064f, 50.4f, 43.208336f, 50.4f, 42.0f);
        pathInstancePath.lineTo(50.4f, 30.0f);
        pathInstancePath.cubicTo(50.4f, 23.822582f, 46.474163f, 18.392626f, 40.734688f, 16.395443f);
        pathInstancePath.lineTo(37.866898f, 15.397528f);
        pathInstancePath.lineTo(38.366966f, 12.402531f);
        pathInstancePath.cubicTo(38.388844f, 12.27149f, 38.4f, 12.137221f, 38.4f, 12.0f);
        pathInstancePath.cubicTo(38.4f, 10.674517f, 37.325485f, 9.6f, 36.0f, 9.6f);
        pathInstancePath.cubicTo(34.674515f, 9.6f, 33.6f, 10.674517f, 33.6f, 12.0f);
        pathInstancePath.cubicTo(33.6f, 12.137221f, 33.611156f, 12.27149f, 33.633034f, 12.402531f);
        pathInstancePath.lineTo(34.133102f, 15.397528f);
        pathInstancePath.lineTo(31.26531f, 16.395443f);
        pathInstancePath.cubicTo(28.963835f, 17.196295f, 26.95398f, 18.549114f, 25.371933f, 20.280764f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
