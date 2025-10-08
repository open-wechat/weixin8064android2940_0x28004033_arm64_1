package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_ipad extends c {
    private final int width = 104;
    private final int height = 104;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 104;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(0.8f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(19.409714f, 0.4f);
        pathInstancePath.lineTo(84.59029f, 0.4f);
        pathInstancePath.cubicTo(86.7058f, 0.4f, 87.47856f, 0.6061306f, 88.25347f, 1.020557f);
        pathInstancePath.cubicTo(88.99755f, 1.4184934f, 89.581505f, 2.002449f, 89.97945f, 2.7465253f);
        pathInstancePath.cubicTo(90.39387f, 3.5214353f, 90.6f, 4.294195f, 90.6f, 6.409713f);
        pathInstancePath.lineTo(90.6f, 6.409713f);
        pathInstancePath.lineTo(90.6f, 97.59029f);
        pathInstancePath.cubicTo(90.6f, 99.7058f, 90.39387f, 100.47856f, 89.97945f, 101.25347f);
        pathInstancePath.cubicTo(89.581505f, 101.99755f, 88.99755f, 102.581505f, 88.25347f, 102.97945f);
        pathInstancePath.cubicTo(87.47856f, 103.39387f, 86.7058f, 103.6f, 84.59029f, 103.6f);
        pathInstancePath.lineTo(84.59029f, 103.6f);
        pathInstancePath.lineTo(19.409714f, 103.6f);
        pathInstancePath.cubicTo(17.294195f, 103.6f, 16.521435f, 103.39387f, 15.746526f, 102.97945f);
        pathInstancePath.cubicTo(15.002449f, 102.581505f, 14.418493f, 101.99755f, 14.020557f, 101.25347f);
        pathInstancePath.cubicTo(13.606131f, 100.47856f, 13.4f, 99.7058f, 13.4f, 97.59029f);
        pathInstancePath.lineTo(13.4f, 97.59029f);
        pathInstancePath.lineTo(13.4f, 6.409713f);
        pathInstancePath.cubicTo(13.4f, 4.294195f, 13.606131f, 3.5214353f, 14.020557f, 2.7465253f);
        pathInstancePath.cubicTo(14.418493f, 2.002449f, 15.002449f, 1.4184934f, 15.746526f, 1.020557f);
        pathInstancePath.cubicTo(16.521435f, 0.6061306f, 17.294195f, 0.4f, 19.409714f, 0.4f);
        pathInstancePath.lineTo(19.409714f, 0.4f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(0.8f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(18.4f, 10.4f);
        pathInstancePath2.lineTo(85.6f, 10.4f);
        pathInstancePath2.lineTo(85.6f, 91.6f);
        pathInstancePath2.lineTo(18.4f, 91.6f);
        pathInstancePath2.lineTo(18.4f, 10.4f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(52.0f, 4.25f);
        pathInstancePath3.cubicTo(52.552284f, 4.25f, 53.0f, 4.6977153f, 53.0f, 5.25f);
        pathInstancePath3.cubicTo(53.0f, 5.8022847f, 52.552284f, 6.25f, 52.0f, 6.25f);
        pathInstancePath3.cubicTo(51.447716f, 6.25f, 51.0f, 5.8022847f, 51.0f, 5.25f);
        pathInstancePath3.cubicTo(51.0f, 4.6977153f, 51.447716f, 4.25f, 52.0f, 4.25f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(0.8f);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(52.0f, 95.0f);
        pathInstancePath4.cubicTo(53.38071f, 95.0f, 54.5f, 96.119286f, 54.5f, 97.5f);
        pathInstancePath4.cubicTo(54.5f, 98.880714f, 53.38071f, 100.0f, 52.0f, 100.0f);
        pathInstancePath4.cubicTo(50.61929f, 100.0f, 49.5f, 98.880714f, 49.5f, 97.5f);
        pathInstancePath4.cubicTo(49.5f, 96.119286f, 50.61929f, 95.0f, 52.0f, 95.0f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
