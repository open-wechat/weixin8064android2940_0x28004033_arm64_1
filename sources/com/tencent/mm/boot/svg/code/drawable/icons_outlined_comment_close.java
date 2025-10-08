package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_comment_close extends c {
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
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(61.6066f, 40.3934f);
        pathInstancePath.cubicTo(67.46447f, 46.251263f, 67.46447f, 55.748737f, 61.6066f, 61.6066f);
        pathInstancePath.cubicTo(55.748737f, 67.46447f, 46.251263f, 67.46447f, 40.3934f, 61.6066f);
        pathInstancePath.cubicTo(34.535534f, 55.748737f, 34.535534f, 46.251263f, 40.3934f, 40.3934f);
        pathInstancePath.cubicTo(46.251263f, 34.535534f, 55.748737f, 34.535534f, 61.6066f, 40.3934f);
        pathInstancePath.close();
        pathInstancePath.moveTo(41.765602f, 44.31238f);
        pathInstancePath.cubicTo(38.52918f, 48.769787f, 38.920303f, 55.04234f, 42.938984f, 59.061016f);
        pathInstancePath.cubicTo(46.95766f, 63.079697f, 53.230213f, 63.47082f, 57.68762f, 60.234398f);
        pathInstancePath.lineTo(41.765602f, 44.31238f);
        pathInstancePath.close();
        pathInstancePath.moveTo(57.0f, 13.5f);
        pathInstancePath.cubicTo(61.142136f, 13.5f, 64.5f, 16.857864f, 64.5f, 21.0f);
        pathInstancePath.lineTo(64.502914f, 38.20809f);
        pathInstancePath.cubicTo(63.433605f, 37.079727f, 62.22437f, 36.085297f, 60.902996f, 35.252583f);
        pathInstancePath.lineTo(60.9f, 21.0f);
        pathInstancePath.cubicTo(60.9f, 18.98071f, 59.365353f, 17.319855f, 57.398754f, 17.120134f);
        pathInstancePath.lineTo(57.0f, 17.1f);
        pathInstancePath.lineTo(15.0f, 17.1f);
        pathInstancePath.cubicTo(12.980709f, 17.1f, 11.319854f, 18.63465f, 11.120135f, 20.601248f);
        pathInstancePath.lineTo(11.1f, 21.0f);
        pathInstancePath.lineTo(11.1f, 46.5f);
        pathInstancePath.cubicTo(11.1f, 48.51929f, 12.634649f, 50.180145f, 14.601248f, 50.379864f);
        pathInstancePath.lineTo(15.0f, 50.4f);
        pathInstancePath.lineTo(26.1f, 50.4f);
        pathInstancePath.lineTo(26.097f, 57.3f);
        pathInstancePath.lineTo(32.4f, 51.009f);
        pathInstancePath.lineTo(32.412266f, 51.68188f);
        pathInstancePath.cubicTo(32.46008f, 53.008648f, 32.646854f, 54.299988f, 32.958477f, 55.541782f);
        pathInstancePath.lineTo(27.62132f, 60.87f);
        pathInstancePath.cubicTo(26.449747f, 62.041573f, 24.550253f, 62.041573f, 23.37868f, 60.87f);
        pathInstancePath.cubicTo(22.81607f, 60.307392f, 22.5f, 59.56565f, 22.5f, 58.77f);
        pathInstancePath.lineTo(22.5f, 54.0f);
        pathInstancePath.lineTo(15.0f, 54.0f);
        pathInstancePath.cubicTo(10.857864f, 54.0f, 7.5f, 50.642136f, 7.5f, 46.5f);
        pathInstancePath.lineTo(7.5f, 21.0f);
        pathInstancePath.cubicTo(7.5f, 16.857864f, 10.857864f, 13.5f, 15.0f, 13.5f);
        pathInstancePath.lineTo(57.0f, 13.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(44.31238f, 41.765602f);
        pathInstancePath.lineTo(60.234398f, 57.68762f);
        pathInstancePath.cubicTo(63.47082f, 53.230213f, 63.079697f, 46.95766f, 59.061016f, 42.938984f);
        pathInstancePath.cubicTo(55.04234f, 38.920303f, 48.769787f, 38.52918f, 44.31238f, 41.765602f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
