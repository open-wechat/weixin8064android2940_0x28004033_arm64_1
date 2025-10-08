package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_otherapp extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(59.15417f, 39.0f);
        pathInstancePath.cubicTo(60.49145f, 39.0f, 60.97638f, 39.13924f, 61.465267f, 39.4007f);
        pathInstancePath.cubicTo(61.95416f, 39.66216f, 62.33784f, 40.04584f, 62.5993f, 40.534733f);
        pathInstancePath.cubicTo(62.86076f, 41.02362f, 63.0f, 41.50855f, 63.0f, 42.84583f);
        pathInstancePath.lineTo(63.0f, 59.15417f);
        pathInstancePath.cubicTo(63.0f, 60.49145f, 62.86076f, 60.97638f, 62.5993f, 61.465267f);
        pathInstancePath.cubicTo(62.33784f, 61.95416f, 61.95416f, 62.33784f, 61.465267f, 62.5993f);
        pathInstancePath.cubicTo(60.97638f, 62.86076f, 60.49145f, 63.0f, 59.15417f, 63.0f);
        pathInstancePath.lineTo(42.84583f, 63.0f);
        pathInstancePath.cubicTo(41.50855f, 63.0f, 41.02362f, 62.86076f, 40.534733f, 62.5993f);
        pathInstancePath.cubicTo(40.04584f, 62.33784f, 39.66216f, 61.95416f, 39.4007f, 61.465267f);
        pathInstancePath.cubicTo(39.13924f, 60.97638f, 39.0f, 60.49145f, 39.0f, 59.15417f);
        pathInstancePath.lineTo(39.0f, 42.84583f);
        pathInstancePath.cubicTo(39.0f, 41.50855f, 39.13924f, 41.02362f, 39.4007f, 40.534733f);
        pathInstancePath.cubicTo(39.66216f, 40.04584f, 40.04584f, 39.66216f, 40.534733f, 39.4007f);
        pathInstancePath.cubicTo(41.02362f, 39.13924f, 41.50855f, 39.0f, 42.84583f, 39.0f);
        pathInstancePath.lineTo(59.15417f, 39.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.154173f, 39.0f);
        pathInstancePath.cubicTo(30.49145f, 39.0f, 30.97638f, 39.13924f, 31.46527f, 39.4007f);
        pathInstancePath.cubicTo(31.954157f, 39.66216f, 32.33784f, 40.04584f, 32.5993f, 40.534733f);
        pathInstancePath.cubicTo(32.86076f, 41.02362f, 33.0f, 41.50855f, 33.0f, 42.84583f);
        pathInstancePath.lineTo(33.0f, 59.15417f);
        pathInstancePath.cubicTo(33.0f, 60.49145f, 32.86076f, 60.97638f, 32.5993f, 61.465267f);
        pathInstancePath.cubicTo(32.33784f, 61.95416f, 31.954157f, 62.33784f, 31.46527f, 62.5993f);
        pathInstancePath.cubicTo(30.97638f, 62.86076f, 30.49145f, 63.0f, 29.154173f, 63.0f);
        pathInstancePath.lineTo(12.845828f, 63.0f);
        pathInstancePath.cubicTo(11.50855f, 63.0f, 11.023621f, 62.86076f, 10.534732f, 62.5993f);
        pathInstancePath.cubicTo(10.045842f, 62.33784f, 9.66216f, 61.95416f, 9.400699f, 61.465267f);
        pathInstancePath.cubicTo(9.139238f, 60.97638f, 9.0f, 60.49145f, 9.0f, 59.15417f);
        pathInstancePath.lineTo(9.0f, 42.84583f);
        pathInstancePath.cubicTo(9.0f, 41.50855f, 9.139238f, 41.02362f, 9.400699f, 40.534733f);
        pathInstancePath.cubicTo(9.66216f, 40.04584f, 10.045842f, 39.66216f, 10.534732f, 39.4007f);
        pathInstancePath.cubicTo(11.023621f, 39.13924f, 11.50855f, 39.0f, 12.845828f, 39.0f);
        pathInstancePath.lineTo(29.154173f, 39.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(59.15417f, 9.0f);
        pathInstancePath.cubicTo(60.49145f, 9.0f, 60.97638f, 9.139238f, 61.465267f, 9.400699f);
        pathInstancePath.cubicTo(61.95416f, 9.66216f, 62.33784f, 10.045842f, 62.5993f, 10.534732f);
        pathInstancePath.cubicTo(62.86076f, 11.023621f, 63.0f, 11.50855f, 63.0f, 12.845828f);
        pathInstancePath.lineTo(63.0f, 29.154173f);
        pathInstancePath.cubicTo(63.0f, 30.49145f, 62.86076f, 30.97638f, 62.5993f, 31.46527f);
        pathInstancePath.cubicTo(62.33784f, 31.954157f, 61.95416f, 32.33784f, 61.465267f, 32.5993f);
        pathInstancePath.cubicTo(60.97638f, 32.86076f, 60.49145f, 33.0f, 59.15417f, 33.0f);
        pathInstancePath.lineTo(42.84583f, 33.0f);
        pathInstancePath.cubicTo(41.50855f, 33.0f, 41.02362f, 32.86076f, 40.534733f, 32.5993f);
        pathInstancePath.cubicTo(40.04584f, 32.33784f, 39.66216f, 31.954157f, 39.4007f, 31.46527f);
        pathInstancePath.cubicTo(39.13924f, 30.97638f, 39.0f, 30.49145f, 39.0f, 29.154173f);
        pathInstancePath.lineTo(39.0f, 12.845828f);
        pathInstancePath.cubicTo(39.0f, 11.50855f, 39.13924f, 11.023621f, 39.4007f, 10.534732f);
        pathInstancePath.cubicTo(39.66216f, 10.045842f, 40.04584f, 9.66216f, 40.534733f, 9.400699f);
        pathInstancePath.cubicTo(41.02362f, 9.139238f, 41.50855f, 9.0f, 42.84583f, 9.0f);
        pathInstancePath.lineTo(59.15417f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.0f, 9.0f);
        pathInstancePath.cubicTo(27.627417f, 9.0f, 33.0f, 14.372583f, 33.0f, 21.0f);
        pathInstancePath.cubicTo(33.0f, 27.627417f, 27.627417f, 33.0f, 21.0f, 33.0f);
        pathInstancePath.cubicTo(14.372583f, 33.0f, 9.0f, 27.627417f, 9.0f, 21.0f);
        pathInstancePath.cubicTo(9.0f, 14.372583f, 14.372583f, 9.0f, 21.0f, 9.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
