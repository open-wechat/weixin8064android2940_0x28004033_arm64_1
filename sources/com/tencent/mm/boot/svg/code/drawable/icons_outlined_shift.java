package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_shift extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(18.0f, 6.0f);
                pathInstancePath.lineTo(18.0f, 7.2003f);
                pathInstancePath.lineTo(8.192f, 7.2f);
                pathInstancePath.lineTo(17.924242f, 16.93516f);
                pathInstancePath.lineTo(17.075714f, 17.7839f);
                pathInstancePath.lineTo(7.198f, 7.903f);
                pathInstancePath.lineTo(7.2f, 18.0f);
                pathInstancePath.lineTo(6.0f, 18.0f);
                pathInstancePath.lineTo(6.0f, 6.595082f);
                pathInstancePath.lineTo(6.003f, 6.563f);
                pathInstancePath.lineTo(6.007971f, 6.5028024f);
                pathInstancePath.lineTo(6.031519f, 6.40699f);
                pathInstancePath.cubicTo(6.041712f, 6.3774304f, 6.054218f, 6.3489013f, 6.0688024f, 6.3216076f);
                pathInstancePath.lineTo(6.093588f, 6.2795477f);
                pathInstancePath.cubicTo(6.200504f, 6.111543f, 6.3876815f, 6.0f, 6.595082f, 6.0f);
                pathInstancePath.lineTo(18.0f, 6.0f);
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
