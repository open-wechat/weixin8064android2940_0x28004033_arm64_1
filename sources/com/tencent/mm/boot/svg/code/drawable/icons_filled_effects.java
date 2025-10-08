package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_effects extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(6.261719f, 39.98828f);
            pathInstancePath.cubicTo(8.164062f, 41.523438f, 10.117188f, 42.546875f, 12.289062f, 43.07422f);
            pathInstancePath.lineTo(13.113281f, 43.25f);
            pathInstancePath.lineTo(13.316406f, 43.85547f);
            pathInstancePath.cubicTo(16.570312f, 53.253906f, 25.496094f, 60.0f, 36.0f, 60.0f);
            pathInstancePath.cubicTo(46.73047f, 60.0f, 55.816406f, 52.960938f, 58.88672f, 43.246094f);
            pathInstancePath.cubicTo(61.39453f, 42.796875f, 63.59375f, 41.71875f, 65.734375f, 39.996094f);
            pathInstancePath.cubicTo(63.785156f, 54.671875f, 51.214844f, 66.0f, 36.0f, 66.0f);
            pathInstancePath.cubicTo(20.785156f, 66.0f, 8.214844f, 54.671875f, 6.261719f, 39.98828f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 39.597656f);
            pathInstancePath.cubicTo(39.984375f, 39.597656f, 43.76172f, 39.910156f, 47.335938f, 40.54297f);
            pathInstancePath.cubicTo(47.335938f, 46.648438f, 42.26172f, 51.601562f, 36.0f, 51.601562f);
            pathInstancePath.cubicTo(29.738281f, 51.601562f, 24.664062f, 46.648438f, 24.664062f, 40.54297f);
            pathInstancePath.cubicTo(28.238281f, 39.910156f, 32.015625f, 39.597656f, 36.0f, 39.597656f);
            pathInstancePath.close();
            pathInstancePath.moveTo(64.89453f, 18.898438f);
            pathInstancePath.lineTo(66.21484f, 19.191406f);
            pathInstancePath.cubicTo(68.05078f, 19.675781f, 69.19141f, 21.46875f, 68.90234f, 23.304688f);
            pathInstancePath.lineTo(68.82422f, 23.671875f);
            pathInstancePath.lineTo(68.5625f, 24.648438f);
            pathInstancePath.cubicTo(66.90234f, 30.710938f, 65.20703f, 34.496094f, 63.48047f, 36.01172f);
            pathInstancePath.cubicTo(60.17578f, 38.910156f, 56.902344f, 39.964844f, 49.683594f, 37.98828f);
            pathInstancePath.cubicTo(45.121094f, 36.73828f, 41.84375f, 33.871094f, 39.85547f, 29.378906f);
            pathInstancePath.lineTo(39.535156f, 28.613281f);
            pathInstancePath.lineTo(32.464844f, 28.613281f);
            pathInstancePath.cubicTo(30.515625f, 33.546875f, 27.132812f, 36.671875f, 22.316406f, 37.98828f);
            pathInstancePath.cubicTo(15.097656f, 39.964844f, 11.824219f, 38.910156f, 8.519531f, 36.01172f);
            pathInstancePath.cubicTo(6.792969f, 34.496094f, 5.097656f, 30.710938f, 3.4375f, 24.648438f);
            pathInstancePath.lineTo(3.175781f, 23.671875f);
            pathInstancePath.cubicTo(2.691406f, 21.835938f, 3.6875f, 19.957031f, 5.429688f, 19.304688f);
            pathInstancePath.lineTo(5.875f, 19.171875f);
            pathInstancePath.cubicTo(13.625f, 17.320312f, 22.492188f, 17.664062f, 32.464844f, 20.199219f);
            pathInstancePath.lineTo(33.078125f, 20.269531f);
            pathInstancePath.cubicTo(33.195312f, 20.28125f, 33.320312f, 20.289062f, 33.453125f, 20.300781f);
            pathInstancePath.lineTo(34.335938f, 20.34375f);
            pathInstancePath.lineTo(35.402344f, 20.371094f);
            pathInstancePath.lineTo(36.0f, 20.375f);
            pathInstancePath.lineTo(37.152344f, 20.359375f);
            pathInstancePath.lineTo(38.128906f, 20.324219f);
            pathInstancePath.cubicTo(38.273438f, 20.316406f, 38.414062f, 20.308594f, 38.546875f, 20.300781f);
            pathInstancePath.lineTo(39.25f, 20.238281f);
            pathInstancePath.cubicTo(39.351562f, 20.226562f, 39.445312f, 20.210938f, 39.535156f, 20.199219f);
            pathInstancePath.cubicTo(48.984375f, 17.796875f, 57.4375f, 17.363281f, 64.89453f, 18.898438f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 6.0f);
            pathInstancePath.cubicTo(43.609375f, 6.0f, 50.558594f, 8.832031f, 55.847656f, 13.503906f);
            pathInstancePath.cubicTo(52.734375f, 13.492188f, 49.507812f, 13.746094f, 46.16797f, 14.253906f);
            pathInstancePath.cubicTo(43.08203f, 12.808594f, 39.63672f, 12.0f, 36.0f, 12.0f);
            pathInstancePath.cubicTo(32.367188f, 12.0f, 28.921875f, 12.808594f, 25.835938f, 14.253906f);
            pathInstancePath.cubicTo(22.488281f, 13.746094f, 19.261719f, 13.492188f, 16.148438f, 13.5f);
            pathInstancePath.cubicTo(21.4375f, 8.835938f, 28.390625f, 6.0f, 36.0f, 6.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 6.0f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
