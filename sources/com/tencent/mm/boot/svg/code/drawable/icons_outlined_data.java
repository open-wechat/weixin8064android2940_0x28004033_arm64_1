package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_data extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(31.4f, 33.0f);
                pathInstancePath.lineTo(31.398f, 59.3982f);
                pathInstancePath.lineTo(40.599f, 59.3982f);
                pathInstancePath.lineTo(40.6f, 40.5f);
                pathInstancePath.lineTo(44.2f, 40.5f);
                pathInstancePath.lineTo(44.199f, 59.3982f);
                pathInstancePath.lineTo(53.397f, 59.3982f);
                pathInstancePath.lineTo(53.4f, 36.0f);
                pathInstancePath.lineTo(57.0f, 36.0f);
                pathInstancePath.lineTo(56.997f, 59.3982f);
                pathInstancePath.lineTo(63.0f, 59.4f);
                pathInstancePath.lineTo(63.0f, 63.0f);
                pathInstancePath.lineTo(9.0f, 63.0f);
                pathInstancePath.lineTo(9.0f, 59.4f);
                pathInstancePath.lineTo(15.0f, 59.3982f);
                pathInstancePath.lineTo(15.0f, 42.0f);
                pathInstancePath.lineTo(18.6f, 42.0f);
                pathInstancePath.lineTo(18.6f, 59.3982f);
                pathInstancePath.lineTo(27.798f, 59.3982f);
                pathInstancePath.lineTo(27.8f, 33.0f);
                pathInstancePath.lineTo(31.4f, 33.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(30.0206f, 11.5283f);
                pathInstancePath.lineTo(46.9911f, 28.4989f);
                pathInstancePath.lineTo(58.983f, 16.5023f);
                pathInstancePath.lineTo(54.3826f, 16.5011f);
                pathInstancePath.lineTo(54.3826f, 12.9011f);
                pathInstancePath.lineTo(65.1826f, 12.9011f);
                pathInstancePath.lineTo(65.1826f, 23.7011f);
                pathInstancePath.lineTo(61.5826f, 23.7011f);
                pathInstancePath.lineTo(61.578f, 18.9983f);
                pathInstancePath.lineTo(46.9911f, 33.59f);
                pathInstancePath.lineTo(30.0206f, 16.6195f);
                pathInstancePath.lineTo(14.3228f, 32.3173f);
                pathInstancePath.lineTo(11.7772f, 29.7717f);
                pathInstancePath.lineTo(30.0206f, 11.5283f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
