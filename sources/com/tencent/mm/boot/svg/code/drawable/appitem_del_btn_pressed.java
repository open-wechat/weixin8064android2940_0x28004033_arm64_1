package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appitem_del_btn_pressed extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-3194563);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(28.0f, 0.0f);
            pathInstancePath.lineTo(31.91f, 0.0f);
            pathInstancePath.cubicTo(46.53f, 0.77f, 59.15f, 13.36f, 60.0f, 27.97f);
            pathInstancePath.lineTo(60.0f, 31.8f);
            pathInstancePath.cubicTo(59.3f, 46.69f, 46.27f, 59.57f, 31.35f, 60.0f);
            pathInstancePath.lineTo(28.48f, 60.0f);
            pathInstancePath.cubicTo(13.76f, 59.47f, 0.96f, 46.87f, 0.0f, 32.2f);
            pathInstancePath.lineTo(0.0f, 28.26f);
            pathInstancePath.cubicTo(0.67f, 13.56f, 13.33f, 0.84f, 28.0f, 0.0f);
            pathInstancePath.moveTo(13.35f, 25.51f);
            pathInstancePath.cubicTo(11.47f, 26.71f, 12.06f, 29.22f, 11.97f, 31.09f);
            pathInstancePath.cubicTo(11.7f, 32.88f, 12.89f, 35.05f, 14.89f, 34.94f);
            pathInstancePath.cubicTo(24.63f, 35.08f, 34.38f, 34.97f, 44.13f, 34.99f);
            pathInstancePath.cubicTo(45.92f, 35.31f, 47.97f, 34.09f, 47.96f, 32.14f);
            pathInstancePath.cubicTo(47.98f, 29.78f, 48.76f, 26.29f, 45.99f, 25.15f);
            pathInstancePath.cubicTo(36.69f, 24.77f, 27.35f, 25.14f, 18.04f, 24.98f);
            pathInstancePath.cubicTo(16.5f, 25.15f, 14.73f, 24.65f, 13.35f, 25.51f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-665128);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(13.35f, 25.51f);
            pathInstancePath2.cubicTo(14.73f, 24.65f, 16.5f, 25.15f, 18.04f, 24.98f);
            pathInstancePath2.cubicTo(27.35f, 25.14f, 36.69f, 24.77f, 45.99f, 25.15f);
            pathInstancePath2.cubicTo(48.76f, 26.29f, 47.98f, 29.78f, 47.96f, 32.14f);
            pathInstancePath2.cubicTo(47.97f, 34.09f, 45.92f, 35.31f, 44.13f, 34.99f);
            pathInstancePath2.cubicTo(34.38f, 34.97f, 24.63f, 35.08f, 14.89f, 34.94f);
            pathInstancePath2.cubicTo(12.89f, 35.05f, 11.7f, 32.88f, 11.97f, 31.09f);
            pathInstancePath2.cubicTo(12.06f, 29.22f, 11.47f, 26.71f, 13.35f, 25.51f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
