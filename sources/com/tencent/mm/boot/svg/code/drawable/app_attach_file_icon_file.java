package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_file extends c {
    private final int width = 180;
    private final int height = 180;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 180;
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
                paintInstancePaint3.setColor(-13917627);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(180.0f, 0.0f);
                pathInstancePath.lineTo(180.0f, 180.0f);
                pathInstancePath.lineTo(0.0f, 180.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(49.799175f, 34.8f);
                pathInstancePath2.cubicTo(48.142776f, 34.8f, 46.8f, 36.136326f, 46.8f, 37.79583f);
                pathInstancePath2.lineTo(46.8f, 142.20418f);
                pathInstancePath2.cubicTo(46.8f, 143.85872f, 48.139797f, 145.2f, 49.799175f, 145.2f);
                pathInstancePath2.lineTo(130.20082f, 145.2f);
                pathInstancePath2.cubicTo(131.85722f, 145.2f, 133.2f, 143.86368f, 133.2f, 142.20418f);
                pathInstancePath2.lineTo(133.2f, 37.79583f);
                pathInstancePath2.cubicTo(133.2f, 36.141277f, 131.8602f, 34.8f, 130.20082f, 34.8f);
                pathInstancePath2.lineTo(49.799175f, 34.8f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(88.8f, 84.0f);
                pathInstancePath2.lineTo(88.8f, 90.0f);
                pathInstancePath2.lineTo(57.6f, 90.0f);
                pathInstancePath2.lineTo(57.6f, 84.0f);
                pathInstancePath2.lineTo(88.8f, 84.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(108.0f, 67.2f);
                pathInstancePath2.lineTo(108.0f, 73.2f);
                pathInstancePath2.lineTo(57.6f, 73.2f);
                pathInstancePath2.lineTo(57.6f, 67.2f);
                pathInstancePath2.lineTo(108.0f, 67.2f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(122.4f, 51.6f);
                pathInstancePath2.lineTo(122.4f, 57.6f);
                pathInstancePath2.lineTo(57.6f, 57.6f);
                pathInstancePath2.lineTo(57.6f, 51.6f);
                pathInstancePath2.lineTo(122.4f, 51.6f);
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
