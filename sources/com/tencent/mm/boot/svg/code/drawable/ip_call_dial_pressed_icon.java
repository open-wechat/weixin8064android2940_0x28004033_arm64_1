package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ip_call_dial_pressed_icon extends c {
    private final int width = 156;
    private final int height = 156;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 156;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setColor(-16139513);
                paintInstancePaint4.setStrokeWidth(1.0f);
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
                paintInstancePaint5.setColor(-16139513);
                paintInstancePaint5.setStrokeWidth(3.0f);
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(108.804146f, 97.68627f);
                pathInstancePath.cubicTo(107.96773f, 97.08867f, 99.06952f, 91.14659f, 97.824875f, 91.09063f);
                pathInstancePath.cubicTo(94.858475f, 91.06664f, 88.83385f, 95.10098f, 86.8456f, 95.487724f);
                pathInstancePath.cubicTo(83.99598f, 95.469734f, 77.45433f, 92.31682f, 70.376686f, 85.59425f);
                pathInstancePath.cubicTo(63.662365f, 78.50793f, 60.51331f, 71.95825f, 60.495342f, 69.10513f);
                pathInstancePath.cubicTo(60.881615f, 67.11444f, 64.911f, 61.083424f, 64.887054f, 58.112385f);
                pathInstancePath.cubicTo(64.831154f, 56.867207f, 58.957245f, 47.924107f, 58.299488f, 47.119637f);
                pathInstancePath.cubicTo(57.319336f, 45.788513f, 56.33819f, 44.814156f, 55.664463f, 45.030014f);
                pathInstancePath.cubicTo(54.35793f, 45.241875f, 43.738976f, 49.063354f, 45.12436f, 59.21166f);
                pathInstancePath.cubicTo(46.801193f, 69.13111f, 57.308357f, 83.11889f, 64.887054f, 91.09063f);
                pathInstancePath.cubicTo(72.84902f, 98.67962f, 86.82065f, 109.19868f, 96.726944f, 110.87757f);
                pathInstancePath.cubicTo(106.86381f, 112.264656f, 110.7894f, 101.4348f, 111.0f, 100.12666f);
                pathInstancePath.cubicTo(111.001f, 99.37716f, 109.640564f, 98.28388f, 108.804146f, 97.68627f);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint6);
                canvas.drawPath(pathInstancePath, paintInstancePaint7);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
