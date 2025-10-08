package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class safe extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(160.0f, 72.39648f);
                pathInstancePath.cubicTo(137.05844f, 81.9421f, 91.2134f, 101.044426f, 91.2134f, 101.044426f);
                pathInstancePath.cubicTo(90.400215f, 101.32394f, 89.52366f, 101.48253f, 88.60908f, 101.48253f);
                pathInstancePath.cubicTo(87.07141f, 101.48253f, 85.63724f, 101.05037f, 84.44385f, 100.3169f);
                pathInstancePath.lineTo(68.06384f, 89.37237f);
                pathInstancePath.cubicTo(67.637184f, 89.07502f, 67.11547f, 88.89859f, 66.54096f, 88.89859f);
                pathInstancePath.cubicTo(65.138466f, 88.89859f, 64.0f, 89.96509f, 64.0f, 91.28137f);
                pathInstancePath.cubicTo(64.0f, 91.62431f, 64.09293f, 91.97717f, 64.242905f, 92.2884f);
                pathInstancePath.lineTo(78.1263f, 120.87781f);
                pathInstancePath.lineTo(78.45792f, 121.55973f);
                pathInstancePath.cubicTo(79.32813f, 123.01477f, 80.9862f, 124.0f, 82.8935f, 124.0f);
                pathInstancePath.cubicTo(83.71514f, 124.0f, 84.49032f, 123.80969f, 85.17889f, 123.48657f);
                pathInstancePath.lineTo(85.7365f, 123.18327f);
                pathInstancePath.lineTo(160.0f, 82.98299f);
                pathInstancePath.lineTo(160.0f, 90.03031f);
                pathInstancePath.cubicTo(160.0f, 128.80115f, 133.61324f, 162.5967f, 96.0f, 172.0f);
                pathInstancePath.cubicTo(58.38676f, 162.5967f, 32.0f, 128.80115f, 32.0f, 90.03031f);
                pathInstancePath.lineTo(32.0f, 44.0f);
                pathInstancePath.lineTo(96.0f, 20.0f);
                pathInstancePath.lineTo(160.0f, 44.0f);
                pathInstancePath.lineTo(160.0f, 72.39648f);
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
