package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wu extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            canvas.saveLayerAlpha(null, 204, 31);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(36.0f, 16.0f);
            pathInstancePath.cubicTo(47.045696f, 16.0f, 56.0f, 24.954306f, 56.0f, 36.0f);
            pathInstancePath.cubicTo(56.0f, 47.045696f, 47.045696f, 56.0f, 36.0f, 56.0f);
            pathInstancePath.cubicTo(24.954306f, 56.0f, 16.0f, 47.045696f, 16.0f, 36.0f);
            pathInstancePath.cubicTo(16.0f, 24.954306f, 24.954306f, 16.0f, 36.0f, 16.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(23.48019f, 26.306059f);
            pathInstancePath.cubicTo(21.4031f, 28.98474f, 20.166666f, 32.347977f, 20.166666f, 36.0f);
            pathInstancePath.cubicTo(20.166666f, 44.744507f, 27.255491f, 51.833332f, 36.0f, 51.833332f);
            pathInstancePath.cubicTo(39.652023f, 51.833332f, 43.01526f, 50.5969f, 45.693943f, 48.51981f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 20.166666f);
            pathInstancePath.cubicTo(32.347977f, 20.166666f, 28.98474f, 21.4031f, 26.306059f, 23.48019f);
            pathInstancePath.lineTo(48.51981f, 45.693943f);
            pathInstancePath.cubicTo(50.5969f, 43.01526f, 51.833332f, 39.652023f, 51.833332f, 36.0f);
            pathInstancePath.cubicTo(51.833332f, 27.255491f, 44.744507f, 20.166666f, 36.0f, 20.166666f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
