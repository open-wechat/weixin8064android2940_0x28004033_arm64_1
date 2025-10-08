package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_crop extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(18.0f, 60.0f);
                pathInstancePath.lineTo(8.997152f, 60.0f);
                pathInstancePath.cubicTo(7.341871f, 60.0f, 6.0f, 58.666107f, 6.0f, 56.997383f);
                pathInstancePath.lineTo(6.0f, 15.002615f);
                pathInstancePath.cubicTo(6.0f, 13.3443165f, 7.341623f, 12.0f, 8.997152f, 12.0f);
                pathInstancePath.lineTo(12.0f, 12.0f);
                pathInstancePath.lineTo(60.0f, 12.0f);
                pathInstancePath.lineTo(63.00285f, 12.0f);
                pathInstancePath.cubicTo(64.65813f, 12.0f, 66.0f, 13.333893f, 66.0f, 15.002615f);
                pathInstancePath.lineTo(66.0f, 56.997383f);
                pathInstancePath.cubicTo(66.0f, 58.65568f, 64.65838f, 60.0f, 63.00285f, 60.0f);
                pathInstancePath.lineTo(54.0f, 60.0f);
                pathInstancePath.lineTo(18.0f, 60.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.0f, 57.0f);
                pathInstancePath.lineTo(54.0f, 57.0f);
                pathInstancePath.lineTo(54.0f, 15.0f);
                pathInstancePath.lineTo(18.0f, 15.0f);
                pathInstancePath.lineTo(18.0f, 57.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0f, 33.333332f);
                pathInstancePath.lineTo(10.0f, 40.444443f);
                pathInstancePath.lineTo(14.0f, 40.444443f);
                pathInstancePath.lineTo(14.0f, 33.333332f);
                pathInstancePath.lineTo(10.0f, 33.333332f);
                pathInstancePath.close();
                pathInstancePath.moveTo(58.0f, 33.333332f);
                pathInstancePath.lineTo(58.0f, 40.444443f);
                pathInstancePath.lineTo(62.0f, 40.444443f);
                pathInstancePath.lineTo(62.0f, 33.333332f);
                pathInstancePath.lineTo(58.0f, 33.333332f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
