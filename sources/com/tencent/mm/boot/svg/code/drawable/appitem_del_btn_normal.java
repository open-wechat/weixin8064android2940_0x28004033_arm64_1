package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appitem_del_btn_normal extends c {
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
            paintInstancePaint3.setColor(-1158579);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(28.12f, 0.0f);
            pathInstancePath.lineTo(31.27f, 0.0f);
            pathInstancePath.cubicTo(46.17f, 0.38f, 59.22f, 13.21f, 60.0f, 28.08f);
            pathInstancePath.lineTo(60.0f, 31.41f);
            pathInstancePath.cubicTo(59.54f, 46.48f, 46.34f, 59.63f, 31.27f, 60.0f);
            pathInstancePath.lineTo(28.62f, 60.0f);
            pathInstancePath.cubicTo(13.75f, 59.56f, 0.77f, 46.74f, 0.0f, 31.91f);
            pathInstancePath.lineTo(0.0f, 28.41f);
            pathInstancePath.cubicTo(0.57f, 13.61f, 13.35f, 0.76f, 28.12f, 0.0f);
            pathInstancePath.moveTo(13.33f, 25.52f);
            pathInstancePath.cubicTo(11.45f, 26.76f, 12.08f, 29.29f, 11.98f, 31.17f);
            pathInstancePath.cubicTo(11.71f, 32.93f, 12.93f, 35.04f, 14.88f, 34.94f);
            pathInstancePath.cubicTo(24.96f, 35.04f, 35.06f, 35.05f, 45.14f, 34.93f);
            pathInstancePath.cubicTo(47.09f, 35.04f, 48.25f, 32.9f, 48.02f, 31.17f);
            pathInstancePath.cubicTo(48.05f, 29.08f, 48.46f, 26.07f, 46.0f, 25.17f);
            pathInstancePath.cubicTo(36.68f, 24.75f, 27.32f, 25.15f, 17.99f, 24.97f);
            pathInstancePath.cubicTo(16.46f, 25.14f, 14.7f, 24.67f, 13.33f, 25.52f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(13.33f, 25.52f);
            pathInstancePath2.cubicTo(14.7f, 24.67f, 16.46f, 25.14f, 17.99f, 24.97f);
            pathInstancePath2.cubicTo(27.32f, 25.15f, 36.68f, 24.75f, 46.0f, 25.17f);
            pathInstancePath2.cubicTo(48.46f, 26.07f, 48.05f, 29.08f, 48.02f, 31.17f);
            pathInstancePath2.cubicTo(48.25f, 32.9f, 47.09f, 35.04f, 45.14f, 34.93f);
            pathInstancePath2.cubicTo(35.06f, 35.05f, 24.96f, 35.04f, 14.88f, 34.94f);
            pathInstancePath2.cubicTo(12.93f, 35.04f, 11.71f, 32.93f, 11.98f, 31.17f);
            pathInstancePath2.cubicTo(12.08f, 29.29f, 11.45f, 26.76f, 13.33f, 25.52f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
