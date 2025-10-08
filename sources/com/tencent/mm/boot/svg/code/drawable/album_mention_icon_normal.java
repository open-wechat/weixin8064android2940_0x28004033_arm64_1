package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_mention_icon_normal extends c {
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
            pathInstancePath.moveTo(33.808594f, 24.5625f);
            pathInstancePath.cubicTo(28.710938f, 24.5625f, 25.40625f, 28.886719f, 25.40625f, 35.53125f);
            pathInstancePath.cubicTo(25.40625f, 42.140625f, 28.675781f, 46.429688f, 33.773438f, 46.429688f);
            pathInstancePath.cubicTo(38.976562f, 46.429688f, 42.316406f, 42.070312f, 42.316406f, 35.35547f);
            pathInstancePath.cubicTo(42.316406f, 28.746094f, 39.046875f, 24.5625f, 33.808594f, 24.5625f);
            pathInstancePath.close();
            pathInstancePath.moveTo(34.933594f, 6.0f);
            pathInstancePath.cubicTo(50.339844f, 6.0f, 63.058594f, 16.582031f, 63.058594f, 32.15625f);
            pathInstancePath.cubicTo(63.058594f, 43.335938f, 58.41797f, 50.507812f, 50.683594f, 50.507812f);
            pathInstancePath.cubicTo(46.5f, 50.507812f, 43.195312f, 47.976562f, 42.66797f, 44.039062f);
            pathInstancePath.lineTo(42.421875f, 44.039062f);
            pathInstancePath.cubicTo(40.839844f, 48.046875f, 37.570312f, 50.26172f, 33.210938f, 50.26172f);
            pathInstancePath.cubicTo(25.96875f, 50.26172f, 21.046875f, 44.285156f, 21.046875f, 35.42578f);
            pathInstancePath.cubicTo(21.046875f, 26.777344f, 26.039062f, 20.800781f, 33.210938f, 20.800781f);
            pathInstancePath.cubicTo(37.289062f, 20.800781f, 40.839844f, 23.015625f, 42.140625f, 26.460938f);
            pathInstancePath.lineTo(42.38672f, 26.460938f);
            pathInstancePath.lineTo(42.38672f, 21.503906f);
            pathInstancePath.lineTo(46.464844f, 21.503906f);
            pathInstancePath.lineTo(46.464844f, 41.61328f);
            pathInstancePath.cubicTo(46.464844f, 44.8125f, 48.152344f, 46.921875f, 51.351562f, 46.921875f);
            pathInstancePath.cubicTo(56.027344f, 46.921875f, 59.226562f, 41.54297f, 59.226562f, 32.085938f);
            pathInstancePath.cubicTo(59.226562f, 18.65625f, 48.714844f, 9.527344f, 34.933594f, 9.527344f);
            pathInstancePath.cubicTo(21.152344f, 9.527344f, 9.867188f, 19.578125f, 9.867188f, 35.320312f);
            pathInstancePath.cubicTo(9.867188f, 49.945312f, 21.910156f, 61.089844f, 35.320312f, 61.089844f);
            pathInstancePath.cubicTo(40.066406f, 61.089844f, 44.601562f, 60.492188f, 46.992188f, 59.54297f);
            pathInstancePath.lineTo(46.992188f, 63.023438f);
            pathInstancePath.cubicTo(44.14453f, 64.00781f, 39.996094f, 64.57031f, 35.285156f, 64.57031f);
            pathInstancePath.cubicTo(18.59375f, 64.57031f, 6.0f, 51.976562f, 6.0f, 35.179688f);
            pathInstancePath.cubicTo(6.0f, 18.382812f, 19.527344f, 6.0f, 34.933594f, 6.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(34.933594f, 6.0f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
