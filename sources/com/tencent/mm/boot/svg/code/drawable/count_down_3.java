package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class count_down_3 extends c {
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
            pathInstancePath.moveTo(40.008f, 13.0f);
            pathInstancePath.cubicTo(45.192f, 13.0f, 49.296f, 14.224f, 52.464f, 16.744f);
            pathInstancePath.cubicTo(55.488f, 19.264f, 57.072f, 22.72f, 57.072f, 27.112f);
            pathInstancePath.cubicTo(57.072f, 32.728f, 54.192f, 36.544f, 48.576f, 38.416f);
            pathInstancePath.cubicTo(51.6f, 39.352f, 53.904f, 40.792f, 55.488f, 42.664f);
            pathInstancePath.cubicTo(57.216f, 44.608f, 58.08f, 47.128f, 58.08f, 50.152f);
            pathInstancePath.cubicTo(58.08f, 54.904f, 56.424f, 58.792f, 53.184f, 61.816f);
            pathInstancePath.cubicTo(49.728f, 64.84f, 45.192f, 66.424f, 39.72f, 66.424f);
            pathInstancePath.cubicTo(34.464f, 66.424f, 30.216f, 65.056f, 27.048f, 62.392f);
            pathInstancePath.cubicTo(23.448f, 59.368f, 21.432f, 54.976f, 21.0f, 49.216f);
            pathInstancePath.lineTo(28.92f, 49.216f);
            pathInstancePath.cubicTo(29.064f, 52.672f, 30.144f, 55.336f, 32.304f, 57.208f);
            pathInstancePath.cubicTo(34.176f, 58.936f, 36.624f, 59.8f, 39.648f, 59.8f);
            pathInstancePath.cubicTo(42.96f, 59.8f, 45.624f, 58.792f, 47.64f, 56.92f);
            pathInstancePath.cubicTo(49.368f, 55.192f, 50.304f, 53.104f, 50.304f, 50.512f);
            pathInstancePath.cubicTo(50.304f, 47.488f, 49.368f, 45.256f, 47.496f, 43.816f);
            pathInstancePath.cubicTo(45.768f, 42.376f, 43.176f, 41.656f, 39.792f, 41.656f);
            pathInstancePath.lineTo(36.048f, 41.656f);
            pathInstancePath.lineTo(36.048f, 35.752f);
            pathInstancePath.lineTo(39.72f, 35.752f);
            pathInstancePath.cubicTo(42.888f, 35.752f, 45.264f, 35.032f, 46.848f, 33.664f);
            pathInstancePath.cubicTo(48.432f, 32.296f, 49.296f, 30.28f, 49.296f, 27.688f);
            pathInstancePath.cubicTo(49.296f, 25.096f, 48.504f, 23.152f, 47.064f, 21.784f);
            pathInstancePath.cubicTo(45.48f, 20.344f, 43.104f, 19.696f, 40.08f, 19.696f);
            pathInstancePath.cubicTo(36.984f, 19.696f, 34.536f, 20.488f, 32.808f, 22.072f);
            pathInstancePath.cubicTo(31.08f, 23.656f, 30.0f, 26.032f, 29.712f, 29.2f);
            pathInstancePath.lineTo(22.008f, 29.2f);
            pathInstancePath.cubicTo(22.44f, 24.088f, 24.312f, 20.128f, 27.696f, 17.248f);
            pathInstancePath.cubicTo(30.864f, 14.368f, 34.968f, 13.0f, 40.008f, 13.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
