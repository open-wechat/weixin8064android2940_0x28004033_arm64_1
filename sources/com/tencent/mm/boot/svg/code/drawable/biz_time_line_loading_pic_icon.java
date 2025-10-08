package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_time_line_loading_pic_icon extends c {
    private final int width = 17;
    private final int height = 13;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 17;
        }
        if (i16 == 1) {
            return 13;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-5066062);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(15.8f, 8.795279f);
            pathInstancePath.lineTo(15.8f, 1.2f);
            pathInstancePath.lineTo(1.2f, 1.2f);
            pathInstancePath.lineTo(1.2f, 8.248441f);
            pathInstancePath.lineTo(5.166038f, 5.041049f);
            pathInstancePath.cubicTo(5.5514994f, 4.729321f, 6.1705213f, 4.744439f, 6.5420794f, 5.0709033f);
            pathInstancePath.lineTo(10.272436f, 8.348522f);
            pathInstancePath.lineTo(12.1742525f, 6.731248f);
            pathInstancePath.cubicTo(12.559431f, 6.403698f, 13.172269f, 6.410352f, 13.546193f, 6.745903f);
            pathInstancePath.lineTo(15.8f, 8.795279f);
            pathInstancePath.close();
            pathInstancePath.moveTo(15.8f, 10.108209f);
            pathInstancePath.lineTo(12.855153f, 7.4979076f);
            pathInstancePath.lineTo(11.1226425f, 9.095543f);
            pathInstancePath.lineTo(12.152032f, 10.0f);
            pathInstancePath.lineTo(10.595221f, 10.0f);
            pathInstancePath.lineTo(5.8383803f, 5.9897f);
            pathInstancePath.lineTo(1.2f, 9.74638f);
            pathInstancePath.lineTo(1.2f, 11.8f);
            pathInstancePath.lineTo(15.8f, 11.8f);
            pathInstancePath.lineTo(15.8f, 10.108209f);
            pathInstancePath.close();
            pathInstancePath.moveTo(0.84303266f, -1.5010215E-13f);
            pathInstancePath.lineTo(16.156967f, -1.5010215E-13f);
            pathInstancePath.cubicTo(16.61299f, -1.5010215E-13f, 17.0f, 0.39092383f, 17.0f, 0.8731528f);
            pathInstancePath.lineTo(17.0f, 12.126847f);
            pathInstancePath.cubicTo(17.0f, 12.610936f, 16.62256f, 13.0f, 16.156967f, 13.0f);
            pathInstancePath.lineTo(0.84303266f, 13.0f);
            pathInstancePath.cubicTo(0.38700974f, 13.0f, 1.5454305E-13f, 12.6090765f, 1.5454305E-13f, 12.126847f);
            pathInstancePath.lineTo(1.5454305E-13f, 0.8731528f);
            pathInstancePath.cubicTo(1.5454305E-13f, 0.3890642f, 0.37743858f, -1.5010215E-13f, 0.84303266f, -1.5010215E-13f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
