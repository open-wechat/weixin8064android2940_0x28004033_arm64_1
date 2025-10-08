package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_lock_on extends c {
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
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(54.75f, 6.0f);
                pathInstancePath.cubicTo(61.37742f, 6.0f, 66.75f, 11.372583f, 66.75f, 18.0f);
                pathInstancePath.lineTo(66.75f, 27.0f);
                pathInstancePath.lineTo(63.149998f, 27.0f);
                pathInstancePath.lineTo(63.149998f, 18.0f);
                pathInstancePath.cubicTo(63.14999f, 13.360799f, 59.389183f, 9.599991f, 54.75f, 9.599991f);
                pathInstancePath.cubicTo(50.110798f, 9.599991f, 46.34999f, 13.360799f, 46.34999f, 18.0f);
                pathInstancePath.lineTo(46.35f, 26.997f);
                pathInstancePath.lineTo(56.997383f, 27.0f);
                pathInstancePath.cubicTo(58.65568f, 27.0f, 60.0f, 28.342468f, 60.0f, 29.995506f);
                pathInstancePath.lineTo(60.0f, 63.004494f);
                pathInstancePath.cubicTo(60.0f, 64.65887f, 58.666107f, 66.0f, 56.997383f, 66.0f);
                pathInstancePath.lineTo(15.002615f, 66.0f);
                pathInstancePath.cubicTo(13.3443165f, 66.0f, 12.0f, 64.65753f, 12.0f, 63.004494f);
                pathInstancePath.lineTo(12.0f, 29.995506f);
                pathInstancePath.cubicTo(12.0f, 28.341135f, 13.333893f, 27.0f, 15.002615f, 27.0f);
                pathInstancePath.lineTo(42.75f, 26.997f);
                pathInstancePath.lineTo(42.75f, 18.0f);
                pathInstancePath.cubicTo(42.75f, 11.372583f, 48.12258f, 6.0f, 54.75f, 6.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(56.4f, 30.6f);
                pathInstancePath.lineTo(15.6f, 30.6f);
                pathInstancePath.lineTo(15.6f, 62.4f);
                pathInstancePath.lineTo(56.4f, 62.4f);
                pathInstancePath.lineTo(56.4f, 30.6f);
                pathInstancePath.close();
                pathInstancePath.moveTo(36.0f, 39.0f);
                pathInstancePath.cubicTo(38.485283f, 39.0f, 40.5f, 41.014717f, 40.5f, 43.5f);
                pathInstancePath.cubicTo(40.5f, 45.345287f, 39.389313f, 46.93116f, 37.8f, 47.62556f);
                pathInstancePath.lineTo(37.8f, 54.0f);
                pathInstancePath.lineTo(34.2f, 54.0f);
                pathInstancePath.lineTo(34.2f, 47.62556f);
                pathInstancePath.cubicTo(32.610683f, 46.93116f, 31.5f, 45.345287f, 31.5f, 43.5f);
                pathInstancePath.cubicTo(31.5f, 41.014717f, 33.514717f, 39.0f, 36.0f, 39.0f);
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
