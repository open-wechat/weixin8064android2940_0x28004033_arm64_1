package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_followed extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(50.10547f, 57.617188f);
        pathInstancePath.lineTo(65.19531f, 42.523438f);
        pathInstancePath.lineTo(68.32422f, 45.652344f);
        pathInstancePath.lineTo(51.414062f, 62.558594f);
        pathInstancePath.cubicTo(50.710938f, 63.26172f, 49.570312f, 63.26172f, 48.871094f, 62.558594f);
        pathInstancePath.cubicTo(48.867188f, 62.558594f, 48.867188f, 62.558594f, 48.871094f, 62.558594f);
        pathInstancePath.lineTo(40.421875f, 54.10547f);
        pathInstancePath.lineTo(43.503906f, 51.01953f);
        pathInstancePath.close();
        pathInstancePath.moveTo(35.69922f, 9.0f);
        pathInstancePath.cubicTo(42.328125f, 9.0f, 47.69922f, 14.378906f, 47.69922f, 21.0f);
        pathInstancePath.lineTo(47.69922f, 26.128906f);
        pathInstancePath.cubicTo(47.69922f, 29.546875f, 45.902344f, 34.44922f, 43.703125f, 37.054688f);
        pathInstancePath.lineTo(42.621094f, 38.339844f);
        pathInstancePath.cubicTo(41.851562f, 39.25f, 41.51953f, 40.26953f, 41.597656f, 41.226562f);
        pathInstancePath.lineTo(36.910156f, 41.226562f);
        pathInstancePath.cubicTo(36.847656f, 39.382812f, 37.414062f, 37.484375f, 38.660156f, 35.804688f);
        pathInstancePath.lineTo(39.04297f, 35.32422f);
        pathInstancePath.lineTo(40.128906f, 34.035156f);
        pathInstancePath.cubicTo(41.492188f, 32.41797f, 42.785156f, 29.0625f, 42.992188f, 26.738281f);
        pathInstancePath.lineTo(43.01953f, 26.128906f);
        pathInstancePath.lineTo(43.01953f, 21.0f);
        pathInstancePath.cubicTo(43.01953f, 16.960938f, 39.73828f, 13.679688f, 35.69922f, 13.679688f);
        pathInstancePath.cubicTo(31.847656f, 13.679688f, 28.679688f, 16.671875f, 28.398438f, 20.453125f);
        pathInstancePath.lineTo(28.378906f, 21.0f);
        pathInstancePath.lineTo(28.378906f, 26.128906f);
        pathInstancePath.cubicTo(28.378906f, 28.25f, 29.554688f, 31.632812f, 30.902344f, 33.546875f);
        pathInstancePath.lineTo(31.273438f, 34.03125f);
        pathInstancePath.lineTo(32.35547f, 35.316406f);
        pathInstancePath.cubicTo(35.964844f, 39.59375f, 34.867188f, 45.53125f, 30.117188f, 48.226562f);
        pathInstancePath.lineTo(29.574219f, 48.51172f);
        pathInstancePath.lineTo(12.59375f, 56.80078f);
        pathInstancePath.cubicTo(12.394531f, 56.898438f, 12.03125f, 57.441406f, 11.917969f, 57.777344f);
        pathInstancePath.lineTo(11.878906f, 57.945312f);
        pathInstancePath.lineTo(11.878906f, 58.320312f);
        pathInstancePath.lineTo(35.695312f, 58.316406f);
        pathInstancePath.lineTo(35.695312f, 63.0f);
        pathInstancePath.lineTo(10.203125f, 63.0f);
        pathInstancePath.cubicTo(8.546875f, 63.0f, 7.199219f, 61.66797f, 7.199219f, 60.003906f);
        pathInstancePath.lineTo(7.199219f, 57.945312f);
        pathInstancePath.cubicTo(7.199219f, 55.890625f, 8.695312f, 53.496094f, 10.542969f, 52.59375f);
        pathInstancePath.lineTo(27.523438f, 44.308594f);
        pathInstancePath.cubicTo(29.984375f, 43.10547f, 30.558594f, 40.445312f, 28.78125f, 38.335938f);
        pathInstancePath.lineTo(27.695312f, 37.05078f);
        pathInstancePath.cubicTo(25.488281f, 34.433594f, 23.699219f, 29.546875f, 23.699219f, 26.128906f);
        pathInstancePath.lineTo(23.699219f, 21.0f);
        pathInstancePath.cubicTo(23.699219f, 14.371094f, 29.085938f, 9.0f, 35.69922f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(35.69922f, 9.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
