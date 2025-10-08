package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_shopping_order extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 != 2) {
            return 0;
        }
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
        pathInstancePath.moveTo(46.19922f, 4.800781f);
        pathInstancePath.cubicTo(47.195312f, 4.800781f, 48.0f, 5.605469f, 48.0f, 6.601562f);
        pathInstancePath.lineTo(47.996094f, 9.296875f);
        pathInstancePath.lineTo(55.5f, 9.300781f);
        pathInstancePath.cubicTo(57.984375f, 9.300781f, 60.0f, 11.316406f, 60.0f, 13.800781f);
        pathInstancePath.lineTo(60.0f, 60.30078f);
        pathInstancePath.cubicTo(60.0f, 62.785156f, 57.984375f, 64.80078f, 55.5f, 64.80078f);
        pathInstancePath.lineTo(16.5f, 64.80078f);
        pathInstancePath.cubicTo(14.015625f, 64.80078f, 12.0f, 62.785156f, 12.0f, 60.30078f);
        pathInstancePath.lineTo(12.0f, 13.800781f);
        pathInstancePath.cubicTo(12.0f, 11.316406f, 14.015625f, 9.300781f, 16.5f, 9.300781f);
        pathInstancePath.lineTo(23.996094f, 9.296875f);
        pathInstancePath.lineTo(24.0f, 6.601562f);
        pathInstancePath.cubicTo(24.0f, 5.605469f, 24.804688f, 4.800781f, 25.800781f, 4.800781f);
        pathInstancePath.cubicTo(26.792969f, 4.800781f, 27.601562f, 5.605469f, 27.601562f, 6.601562f);
        pathInstancePath.lineTo(27.597656f, 9.296875f);
        pathInstancePath.lineTo(44.398438f, 9.296875f);
        pathInstancePath.lineTo(44.398438f, 6.601562f);
        pathInstancePath.cubicTo(44.398438f, 5.605469f, 45.20703f, 4.800781f, 46.19922f, 4.800781f);
        pathInstancePath.close();
        pathInstancePath.moveTo(44.398438f, 12.898438f);
        pathInstancePath.lineTo(27.597656f, 12.898438f);
        pathInstancePath.lineTo(27.601562f, 16.5f);
        pathInstancePath.cubicTo(27.601562f, 17.492188f, 26.792969f, 18.300781f, 25.800781f, 18.300781f);
        pathInstancePath.cubicTo(24.804688f, 18.300781f, 24.0f, 17.492188f, 24.0f, 16.5f);
        pathInstancePath.lineTo(23.996094f, 12.898438f);
        pathInstancePath.lineTo(16.5f, 12.898438f);
        pathInstancePath.cubicTo(16.003906f, 12.898438f, 15.601562f, 13.304688f, 15.601562f, 13.800781f);
        pathInstancePath.lineTo(15.601562f, 60.30078f);
        pathInstancePath.cubicTo(15.601562f, 60.796875f, 16.003906f, 61.19922f, 16.5f, 61.19922f);
        pathInstancePath.lineTo(55.5f, 61.19922f);
        pathInstancePath.cubicTo(55.996094f, 61.19922f, 56.398438f, 60.796875f, 56.398438f, 60.30078f);
        pathInstancePath.lineTo(56.398438f, 13.800781f);
        pathInstancePath.cubicTo(56.398438f, 13.304688f, 55.996094f, 12.898438f, 55.5f, 12.898438f);
        pathInstancePath.lineTo(47.996094f, 12.898438f);
        pathInstancePath.lineTo(48.0f, 16.5f);
        pathInstancePath.cubicTo(48.0f, 17.492188f, 47.195312f, 18.300781f, 46.19922f, 18.300781f);
        pathInstancePath.cubicTo(45.20703f, 18.300781f, 44.398438f, 17.492188f, 44.398438f, 16.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(49.19922f, 40.80078f);
        pathInstancePath.cubicTo(50.195312f, 40.80078f, 51.0f, 41.60547f, 51.0f, 42.601562f);
        pathInstancePath.cubicTo(51.0f, 43.59375f, 50.195312f, 44.398438f, 49.19922f, 44.398438f);
        pathInstancePath.lineTo(22.800781f, 44.398438f);
        pathInstancePath.cubicTo(21.804688f, 44.398438f, 21.0f, 43.59375f, 21.0f, 42.601562f);
        pathInstancePath.cubicTo(21.0f, 41.60547f, 21.804688f, 40.80078f, 22.800781f, 40.80078f);
        pathInstancePath.close();
        pathInstancePath.moveTo(49.19922f, 30.300781f);
        pathInstancePath.cubicTo(50.195312f, 30.300781f, 51.0f, 31.105469f, 51.0f, 32.101562f);
        pathInstancePath.cubicTo(51.0f, 33.09375f, 50.195312f, 33.898438f, 49.19922f, 33.898438f);
        pathInstancePath.lineTo(22.800781f, 33.898438f);
        pathInstancePath.cubicTo(21.804688f, 33.898438f, 21.0f, 33.09375f, 21.0f, 32.101562f);
        pathInstancePath.cubicTo(21.0f, 31.105469f, 21.804688f, 30.300781f, 22.800781f, 30.300781f);
        pathInstancePath.close();
        pathInstancePath.moveTo(49.19922f, 30.300781f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
