package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_qqfriend extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 192;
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
                paintInstancePaint3.setColor(-15158035);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(192.0f, 0.0f);
                pathInstancePath.lineTo(192.0f, 192.0f);
                pathInstancePath.lineTo(0.0f, 192.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(142.54546f, 100.831314f);
                pathInstancePath2.cubicTo(139.21634f, 92.18106f, 135.36592f, 85.41221f, 136.1254f, 75.06431f);
                pathInstancePath2.cubicTo(134.93721f, 54.305878f, 117.50597f, 36.5975f, 97.60502f, 36.41379f);
                pathInstancePath2.cubicTo(74.49456f, 36.5975f, 57.06332f, 54.305878f, 55.874607f, 75.06431f);
                pathInstancePath2.cubicTo(56.631752f, 85.41221f, 52.78132f, 92.18106f, 49.454544f, 100.831314f);
                pathInstancePath2.cubicTo(40.531776f, 114.37079f, 42.792137f, 131.66068f, 46.244514f, 133.04007f);
                pathInstancePath2.cubicTo(48.937344f, 131.66068f, 53.50395f, 128.93271f, 59.08464f, 123.37745f);
                pathInstancePath2.cubicTo(59.046963f, 129.886f, 62.21491f, 134.8965f, 65.5047f, 139.48183f);
                pathInstancePath2.cubicTo(60.41336f, 140.68864f, 56.32277f, 143.90248f, 55.874607f, 145.92358f);
                pathInstancePath2.cubicTo(56.75219f, 152.38712f, 65.80511f, 156.04285f, 75.134796f, 155.58621f);
                pathInstancePath2.cubicTo(85.191315f, 155.14914f, 92.27135f, 152.36159f, 94.39498f, 149.14445f);
                pathInstancePath2.cubicTo(95.27298f, 148.79735f, 95.62354f, 148.81863f, 97.60502f, 149.14445f);
                pathInstancePath2.cubicTo(96.38775f, 148.81863f, 96.74691f, 148.79735f, 97.60502f, 149.14445f);
                pathInstancePath2.cubicTo(99.75284f, 152.36159f, 106.82212f, 155.14914f, 116.865204f, 155.58621f);
                pathInstancePath2.cubicTo(126.196144f, 156.04285f, 135.2462f, 152.38712f, 136.1254f, 145.92358f);
                pathInstancePath2.cubicTo(135.67705f, 143.90106f, 131.58717f, 140.68864f, 126.4953f, 139.48183f);
                pathInstancePath2.cubicTo(129.78922f, 134.8965f, 132.94926f, 129.89098f, 132.91536f, 123.37745f);
                pathInstancePath2.cubicTo(138.50232f, 128.93483f, 143.06104f, 131.66068f, 145.7555f, 133.04007f);
                pathInstancePath2.cubicTo(149.20982f, 131.66068f, 151.46875f, 114.37079f, 142.54546f, 100.831314f);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-15158035);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(176.66667f, 125.333336f);
                pathInstancePath3.cubicTo(176.66667f, 141.90233f, 163.23567f, 155.33333f, 146.66667f, 155.33333f);
                pathInstancePath3.cubicTo(130.09767f, 155.33333f, 116.666664f, 141.90233f, 116.666664f, 125.333336f);
                pathInstancePath3.cubicTo(116.666664f, 108.764336f, 130.09767f, 95.333336f, 146.66667f, 95.333336f);
                pathInstancePath3.cubicTo(163.23567f, 95.333336f, 176.66667f, 108.764336f, 176.66667f, 125.333336f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint6.setColor(-1);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(144.0f, 128.0f);
                pathInstancePath4.lineTo(133.33333f, 128.0f);
                pathInstancePath4.lineTo(133.33333f, 122.666664f);
                pathInstancePath4.lineTo(144.0f, 122.666664f);
                pathInstancePath4.lineTo(144.0f, 112.0f);
                pathInstancePath4.lineTo(149.33333f, 112.0f);
                pathInstancePath4.lineTo(149.33333f, 122.666664f);
                pathInstancePath4.lineTo(160.0f, 122.666664f);
                pathInstancePath4.lineTo(160.0f, 128.0f);
                pathInstancePath4.lineTo(149.33333f, 128.0f);
                pathInstancePath4.lineTo(149.33333f, 138.66667f);
                pathInstancePath4.lineTo(144.0f, 138.66667f);
                pathInstancePath4.lineTo(144.0f, 128.0f);
                pathInstancePath4.close();
                pathInstancePath4.moveTo(122.666664f, 125.33551f);
                pathInstancePath4.cubicTo(122.666664f, 126.548035f, 122.7566f, 127.739555f, 122.93015f, 128.90376f);
                pathInstancePath4.cubicTo(124.65374f, 140.46556f, 134.62491f, 149.33333f, 146.66667f, 149.33333f);
                pathInstancePath4.cubicTo(159.92313f, 149.33333f, 170.66667f, 138.5898f, 170.66667f, 125.33551f);
                pathInstancePath4.cubicTo(170.66667f, 112.07905f, 159.92313f, 101.333336f, 146.66667f, 101.333336f);
                pathInstancePath4.cubicTo(133.41238f, 101.333336f, 122.666664f, 112.07905f, 122.666664f, 125.33551f);
                pathInstancePath4.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
                canvas.drawPath(pathInstancePath4, paintInstancePaint6);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
