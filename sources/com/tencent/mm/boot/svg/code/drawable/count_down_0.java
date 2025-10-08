package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class count_down_0 extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 80;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(39.576f, 13.0f);
            pathInstancePath.cubicTo(45.624f, 13.0f, 50.304f, 15.52f, 53.616f, 20.632f);
            pathInstancePath.cubicTo(56.64f, 25.384f, 58.152f, 31.72f, 58.152f, 39.712f);
            pathInstancePath.cubicTo(58.152f, 47.632f, 56.64f, 54.04f, 53.616f, 58.792f);
            pathInstancePath.cubicTo(50.304f, 63.832f, 45.624f, 66.424f, 39.576f, 66.424f);
            pathInstancePath.cubicTo(33.528f, 66.424f, 28.848f, 63.832f, 25.536f, 58.792f);
            pathInstancePath.cubicTo(22.512f, 54.04f, 21.0f, 47.704f, 21.0f, 39.712f);
            pathInstancePath.cubicTo(21.0f, 31.648f, 22.512f, 25.312f, 25.536f, 20.632f);
            pathInstancePath.cubicTo(28.848f, 15.52f, 33.528f, 13.0f, 39.576f, 13.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(39.576f, 19.624f);
            pathInstancePath.cubicTo(35.328f, 19.624f, 32.376f, 21.928f, 30.648f, 26.608f);
            pathInstancePath.cubicTo(29.352f, 29.776f, 28.776f, 34.168f, 28.776f, 39.712f);
            pathInstancePath.cubicTo(28.776f, 45.184f, 29.352f, 49.576f, 30.648f, 52.816f);
            pathInstancePath.cubicTo(32.376f, 57.424f, 35.328f, 59.8f, 39.576f, 59.8f);
            pathInstancePath.cubicTo(43.752f, 59.8f, 46.776f, 57.424f, 48.504f, 52.816f);
            pathInstancePath.cubicTo(49.728f, 49.576f, 50.376f, 45.184f, 50.376f, 39.712f);
            pathInstancePath.cubicTo(50.376f, 34.168f, 49.728f, 29.776f, 48.504f, 26.608f);
            pathInstancePath.cubicTo(46.776f, 21.928f, 43.752f, 19.624f, 39.576f, 19.624f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
