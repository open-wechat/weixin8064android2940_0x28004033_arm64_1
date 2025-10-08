package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lqt_detail_play_icon extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
            paintInstancePaint3.setColor(637534208);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(20.0f, 0.0f);
            pathInstancePath.cubicTo(31.045696f, 0.0f, 40.0f, 8.954305f, 40.0f, 20.0f);
            pathInstancePath.cubicTo(40.0f, 31.045696f, 31.045696f, 40.0f, 20.0f, 40.0f);
            pathInstancePath.cubicTo(8.954305f, 40.0f, 0.0f, 31.045696f, 0.0f, 20.0f);
            pathInstancePath.cubicTo(0.0f, 8.954305f, 8.954305f, 0.0f, 20.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(20.0f, 0.0f);
            pathInstancePath2.cubicTo(31.045694f, 0.0f, 40.0f, 8.954305f, 40.0f, 20.0f);
            pathInstancePath2.cubicTo(40.0f, 31.045694f, 31.045694f, 40.0f, 20.0f, 40.0f);
            pathInstancePath2.cubicTo(8.954305f, 40.0f, 0.0f, 31.045694f, 0.0f, 20.0f);
            pathInstancePath2.cubicTo(0.0f, 8.954305f, 8.954305f, 0.0f, 20.0f, 0.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(20.0f, 1.2f);
            pathInstancePath2.cubicTo(9.617046f, 1.2f, 1.2f, 9.617046f, 1.2f, 20.0f);
            pathInstancePath2.cubicTo(1.2f, 30.382954f, 9.617046f, 38.8f, 20.0f, 38.8f);
            pathInstancePath2.cubicTo(30.382954f, 38.8f, 38.8f, 30.382954f, 38.8f, 20.0f);
            pathInstancePath2.cubicTo(38.8f, 9.617046f, 30.382954f, 1.2f, 20.0f, 1.2f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(16.0f, 12.72318f);
            pathInstancePath2.cubicTo(16.174026f, 12.72318f, 16.345041f, 12.768595f, 16.49614f, 12.854937f);
            pathInstancePath2.lineTo(27.480574f, 19.131758f);
            pathInstancePath2.cubicTo(27.960093f, 19.405767f, 28.126688f, 20.01662f, 27.852678f, 20.49614f);
            pathInstancePath2.cubicTo(27.76409f, 20.65117f, 27.635605f, 20.779654f, 27.480574f, 20.868242f);
            pathInstancePath2.lineTo(16.49614f, 27.145063f);
            pathInstancePath2.cubicTo(16.01662f, 27.419073f, 15.4057665f, 27.252478f, 15.131757f, 26.772959f);
            pathInstancePath2.cubicTo(15.045415f, 26.621862f, 15.0f, 26.450848f, 15.0f, 26.276821f);
            pathInstancePath2.lineTo(15.0f, 13.72318f);
            pathInstancePath2.cubicTo(15.0f, 13.170895f, 15.447716f, 12.72318f, 16.0f, 12.72318f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
