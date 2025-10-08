package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_finder_post_lucky_money extends c {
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
            pathInstancePath.moveTo(36.0f, 36.1875f);
            pathInstancePath.cubicTo(33.410156f, 36.1875f, 31.3125f, 34.089844f, 31.3125f, 31.5f);
            pathInstancePath.cubicTo(31.3125f, 28.910156f, 33.410156f, 26.8125f, 36.0f, 26.8125f);
            pathInstancePath.cubicTo(38.589844f, 26.8125f, 40.6875f, 28.910156f, 40.6875f, 31.5f);
            pathInstancePath.cubicTo(40.6875f, 34.089844f, 38.589844f, 36.1875f, 36.0f, 36.1875f);
            pathInstancePath.moveTo(58.5f, 11.28125f);
            pathInstancePath.cubicTo(58.5f, 10.019531f, 57.476562f, 9.0f, 56.26953f, 9.0f);
            pathInstancePath.lineTo(15.730469f, 9.0f);
            pathInstancePath.cubicTo(14.5f, 9.0f, 13.5f, 10.011719f, 13.5f, 11.28125f);
            pathInstancePath.lineTo(13.5f, 13.355469f);
            pathInstancePath.cubicTo(13.5f, 21.285156f, 20.375f, 27.972656f, 29.769531f, 30.0625f);
            pathInstancePath.cubicTo(29.644531f, 30.5625f, 29.570312f, 31.085938f, 29.570312f, 31.628906f);
            pathInstancePath.cubicTo(29.570312f, 31.84375f, 29.582031f, 32.054688f, 29.605469f, 32.265625f);
            pathInstancePath.cubicTo(23.402344f, 31.296875f, 17.847656f, 28.9375f, 13.5f, 25.632812f);
            pathInstancePath.lineTo(13.5f, 63.007812f);
            pathInstancePath.cubicTo(13.5f, 64.24609f, 14.523438f, 65.25f, 15.730469f, 65.25f);
            pathInstancePath.lineTo(56.26953f, 65.25f);
            pathInstancePath.cubicTo(57.5f, 65.25f, 58.5f, 64.26953f, 58.5f, 63.007812f);
            pathInstancePath.lineTo(58.5f, 25.632812f);
            pathInstancePath.cubicTo(54.152344f, 28.9375f, 48.597656f, 31.296875f, 42.39453f, 32.265625f);
            pathInstancePath.cubicTo(42.41797f, 32.054688f, 42.429688f, 31.84375f, 42.429688f, 31.628906f);
            pathInstancePath.cubicTo(42.429688f, 31.085938f, 42.35547f, 30.5625f, 42.23047f, 30.0625f);
            pathInstancePath.cubicTo(51.625f, 27.972656f, 58.5f, 21.285156f, 58.5f, 13.355469f);
            pathInstancePath.close();
            pathInstancePath.moveTo(58.5f, 11.28125f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
