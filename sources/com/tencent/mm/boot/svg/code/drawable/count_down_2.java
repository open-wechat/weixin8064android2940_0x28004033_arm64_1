package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class count_down_2 extends c {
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
            pathInstancePath.moveTo(40.504f, 14.0f);
            pathInstancePath.cubicTo(45.4f, 14.0f, 49.504f, 15.368f, 52.672f, 18.248f);
            pathInstancePath.cubicTo(55.768f, 21.128f, 57.352f, 24.8f, 57.352f, 29.336f);
            pathInstancePath.cubicTo(57.352f, 33.8f, 55.624f, 37.832f, 52.312f, 41.504f);
            pathInstancePath.cubicTo(50.296f, 43.592f, 46.768f, 46.328f, 41.656f, 49.784f);
            pathInstancePath.cubicTo(36.112f, 53.456f, 32.8f, 56.696f, 31.72f, 59.504f);
            pathInstancePath.lineTo(57.424f, 59.504f);
            pathInstancePath.lineTo(57.424f, 66.416f);
            pathInstancePath.lineTo(22.0f, 66.416f);
            pathInstancePath.cubicTo(22.0f, 61.304f, 23.656f, 56.84f, 27.112f, 52.952f);
            pathInstancePath.cubicTo(28.984f, 50.72f, 32.872f, 47.624f, 38.704f, 43.592f);
            pathInstancePath.cubicTo(42.16f, 41.144f, 44.608f, 39.2f, 46.048f, 37.688f);
            pathInstancePath.cubicTo(48.352f, 35.096f, 49.576f, 32.288f, 49.576f, 29.264f);
            pathInstancePath.cubicTo(49.576f, 26.384f, 48.784f, 24.224f, 47.2f, 22.784f);
            pathInstancePath.cubicTo(45.616f, 21.344f, 43.24f, 20.624f, 40.216f, 20.624f);
            pathInstancePath.cubicTo(36.976f, 20.624f, 34.528f, 21.704f, 32.872f, 23.936f);
            pathInstancePath.cubicTo(31.144f, 26.096f, 30.28f, 29.192f, 30.136f, 33.368f);
            pathInstancePath.lineTo(22.288f, 33.368f);
            pathInstancePath.cubicTo(22.36f, 27.608f, 24.016f, 23.0f, 27.256f, 19.544f);
            pathInstancePath.cubicTo(30.568f, 15.8f, 35.032f, 14.0f, 40.504f, 14.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
