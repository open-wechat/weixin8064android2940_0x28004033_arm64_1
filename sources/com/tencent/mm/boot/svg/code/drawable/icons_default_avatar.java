package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_default_avatar extends c {
    private final int width = 112;
    private final int height = 112;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 112;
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
                paintInstancePaint3.setColor(-1184275);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(56.0f, 0.0f);
                pathInstancePath.cubicTo(86.92795f, 0.0f, 112.0f, 25.072052f, 112.0f, 56.0f);
                pathInstancePath.cubicTo(112.0f, 86.92795f, 86.92795f, 112.0f, 56.0f, 112.0f);
                pathInstancePath.cubicTo(25.072052f, 112.0f, 0.0f, 86.92795f, 0.0f, 56.0f);
                pathInstancePath.cubicTo(0.0f, 25.072052f, 25.072052f, 0.0f, 56.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(419430400);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(15.4f, 112.2f);
                pathInstancePath2.cubicTo(13.4118f, 112.2f, 11.8f, 110.588f, 11.8f, 108.6f);
                pathInstancePath2.lineTo(11.8f, 104.339f);
                pathInstancePath2.cubicTo(11.8f, 101.142f, 14.1072f, 97.4155f, 16.96f, 96.0128f);
                pathInstancePath2.lineTo(43.1764f, 83.1226f);
                pathInstancePath2.cubicTo(46.9786f, 81.2531f, 47.8627f, 77.1125f, 45.117f, 73.8336f);
                pathInstancePath2.lineTo(43.4425f, 71.8339f);
                pathInstancePath2.cubicTo(40.0356f, 67.7653f, 37.2737f, 60.1643f, 37.2737f, 54.8433f);
                pathInstancePath2.lineTo(37.2737f, 46.8647f);
                pathInstancePath2.cubicTo(37.2737f, 36.5564f, 45.589f, 28.2f, 55.8f, 28.2f);
                pathInstancePath2.cubicTo(66.0318f, 28.2f, 74.3263f, 36.5672f, 74.3263f, 46.8676f);
                pathInstancePath2.lineTo(74.3263f, 54.8475f);
                pathInstancePath2.cubicTo(74.3263f, 60.1633f, 71.5517f, 67.7866f, 68.1574f, 71.8406f);
                pathInstancePath2.lineTo(66.483f, 73.8406f);
                pathInstancePath2.cubicTo(63.7526f, 77.1017f, 64.6055f, 81.2525f, 68.4236f, 83.129f);
                pathInstancePath2.lineTo(94.64f, 96.0139f);
                pathInstancePath2.cubicTo(97.4898f, 97.4145f, 99.8f, 101.117f, 99.8f, 104.339f);
                pathInstancePath2.lineTo(99.8f, 108.6f);
                pathInstancePath2.cubicTo(99.8f, 110.588f, 98.1882f, 112.2f, 96.2f, 112.2f);
                pathInstancePath2.lineTo(15.4f, 112.2f);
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
