package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class count_down_6 extends c {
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
            pathInstancePath.moveTo(40.224f, 13.0f);
            pathInstancePath.cubicTo(50.16f, 13.0f, 55.848f, 17.608f, 57.144f, 26.968f);
            pathInstancePath.lineTo(49.512f, 26.968f);
            pathInstancePath.cubicTo(48.432f, 21.928f, 45.336f, 19.48f, 40.152f, 19.48f);
            pathInstancePath.cubicTo(36.552f, 19.48f, 33.744f, 21.208f, 31.656f, 24.736f);
            pathInstancePath.cubicTo(29.568f, 28.048f, 28.56f, 32.152f, 28.56f, 37.192f);
            pathInstancePath.cubicTo(28.56f, 37.408f, 28.56f, 37.696f, 28.632f, 38.128f);
            pathInstancePath.lineTo(28.92f, 38.128f);
            pathInstancePath.cubicTo(30.36f, 35.824f, 32.16f, 34.168f, 34.392f, 33.088f);
            pathInstancePath.cubicTo(36.408f, 32.008f, 38.784f, 31.504f, 41.52f, 31.504f);
            pathInstancePath.cubicTo(46.56f, 31.504f, 50.592f, 33.088f, 53.616f, 36.256f);
            pathInstancePath.cubicTo(56.568f, 39.496f, 58.08f, 43.672f, 58.08f, 48.712f);
            pathInstancePath.cubicTo(58.08f, 53.824f, 56.352f, 58.072f, 52.968f, 61.384f);
            pathInstancePath.cubicTo(49.512f, 64.696f, 45.192f, 66.424f, 40.152f, 66.424f);
            pathInstancePath.cubicTo(33.816f, 66.424f, 29.064f, 64.12f, 25.752f, 59.512f);
            pathInstancePath.cubicTo(22.584f, 55.12f, 21.0f, 49.0f, 21.0f, 41.152f);
            pathInstancePath.cubicTo(21.0f, 32.8f, 22.656f, 26.032f, 26.112f, 20.848f);
            pathInstancePath.cubicTo(29.568f, 15.592f, 34.32f, 13.0f, 40.224f, 13.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(39.936f, 37.84f);
            pathInstancePath.cubicTo(36.696f, 37.84f, 34.176f, 38.848f, 32.304f, 40.864f);
            pathInstancePath.cubicTo(30.432f, 42.88f, 29.496f, 45.544f, 29.496f, 48.928f);
            pathInstancePath.cubicTo(29.496f, 52.24f, 30.432f, 54.904f, 32.376f, 56.92f);
            pathInstancePath.cubicTo(34.248f, 58.936f, 36.768f, 59.944f, 39.864f, 59.944f);
            pathInstancePath.cubicTo(43.032f, 59.944f, 45.552f, 58.864f, 47.424f, 56.776f);
            pathInstancePath.cubicTo(49.368f, 54.616f, 50.376f, 51.952f, 50.376f, 48.712f);
            pathInstancePath.cubicTo(50.376f, 45.4f, 49.44f, 42.736f, 47.568f, 40.864f);
            pathInstancePath.cubicTo(45.696f, 38.848f, 43.104f, 37.84f, 39.936f, 37.84f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
