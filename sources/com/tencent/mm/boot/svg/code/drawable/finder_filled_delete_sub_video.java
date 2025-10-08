package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_filled_delete_sub_video extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(14211288);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(72.0f, 0.0f);
                pathInstancePath.lineTo(72.0f, 72.0f);
                pathInstancePath.lineTo(0.0f, 72.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(63.0f, 15.0f);
                pathInstancePath2.cubicTo(64.65685f, 15.0f, 66.0f, 16.343145f, 66.0f, 18.0f);
                pathInstancePath2.lineTo(66.0f, 54.0f);
                pathInstancePath2.cubicTo(66.0f, 55.656853f, 64.65685f, 57.0f, 63.0f, 57.0f);
                pathInstancePath2.lineTo(23.57734f, 57.0f);
                pathInstancePath2.cubicTo(22.138334f, 57.0f, 20.786116f, 56.3118f, 19.939213f, 55.1484f);
                pathInstancePath2.lineTo(7.285281f, 37.765602f);
                pathInstancePath2.cubicTo(6.5191727f, 36.713192f, 6.5191727f, 35.286808f, 7.285281f, 34.234398f);
                pathInstancePath2.lineTo(19.939213f, 16.851599f);
                pathInstancePath2.cubicTo(20.786116f, 15.688203f, 22.138334f, 15.0f, 23.57734f, 15.0f);
                pathInstancePath2.lineTo(63.0f, 15.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(33.78573f, 25.477728f);
                pathInstancePath2.lineTo(30.601854f, 28.661602f);
                pathInstancePath2.lineTo(37.933975f, 35.995728f);
                pathInstancePath2.lineTo(30.6f, 43.329266f);
                pathInstancePath2.lineTo(33.787582f, 46.51685f);
                pathInstancePath2.lineTo(41.119976f, 39.18173f);
                pathInstancePath2.lineTo(48.451538f, 46.518703f);
                pathInstancePath2.lineTo(51.639122f, 43.331123f);
                pathInstancePath2.lineTo(44.305977f, 35.995728f);
                pathInstancePath2.lineTo(51.640976f, 28.663456f);
                pathInstancePath2.lineTo(48.457104f, 25.479584f);
                pathInstancePath2.lineTo(41.122974f, 32.81273f);
                pathInstancePath2.lineTo(33.78573f, 25.477728f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
