package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_speed_guide extends c {
    private final int width = 91;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 91;
        }
        if (i16 == 1) {
            return 96;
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
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(32.3575f, 58.2393f);
            pathInstancePath.lineTo(20.2149f, 22.4082f);
            pathInstancePath.cubicTo(18.9422f, 18.6526f, 20.8247f, 14.5569f, 24.5037f, 13.0774f);
            pathInstancePath.cubicTo(28.2111f, 11.5864f, 32.4353f, 13.2761f, 34.0917f, 16.9125f);
            pathInstancePath.lineTo(42.3406f, 35.0218f);
            pathInstancePath.lineTo(60.1161f, 33.2356f);
            pathInstancePath.cubicTo(70.1537f, 32.2269f, 79.0603f, 39.6633f, 79.8593f, 49.7197f);
            pathInstancePath.lineTo(81.7014f, 72.905f);
            pathInstancePath.cubicTo(82.007f, 76.7511f, 79.5239f, 80.2674f, 75.7971f, 81.266f);
            pathInstancePath.lineTo(47.3008f, 88.9016f);
            pathInstancePath.cubicTo(46.0981f, 89.2238f, 44.8139f, 88.9608f, 43.8347f, 88.1917f);
            pathInstancePath.lineTo(17.0914f, 67.1848f);
            pathInstancePath.cubicTo(14.4019f, 65.0722f, 13.5497f, 61.37f, 15.045f, 58.2942f);
            pathInstancePath.cubicTo(16.7478f, 54.7914f, 20.9097f, 53.2542f, 24.4806f, 54.8092f);
            pathInstancePath.lineTo(32.3575f, 58.2393f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
