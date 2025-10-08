package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_read_clean extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
                paintInstancePaint3.setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(34.2f, 15.0f);
                pathInstancePath.lineTo(37.8f, 15.0f);
                pathInstancePath.lineTo(37.8f, 59.001263f);
                pathInstancePath.lineTo(36.0f, 60.0f);
                pathInstancePath.lineTo(34.2f, 59.001263f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                paintInstancePaint5.setColor(-16777216);
                paintInstancePaint5.setStrokeWidth(3.6f);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(36.0f, 14.785034f);
                pathInstancePath2.lineTo(59.572838f, 11.394009f);
                pathInstancePath2.cubicTo(61.21281f, 11.158093f, 62.733517f, 12.296308f, 62.969433f, 13.936279f);
                pathInstancePath2.cubicTo(62.989784f, 14.077757f, 63.0f, 14.220509f, 63.0f, 14.363441f);
                pathInstancePath2.lineTo(63.0f, 50.394005f);
                pathInstancePath2.cubicTo(63.0f, 53.377686f, 60.807602f, 55.908035f, 57.854324f, 56.332874f);
                pathInstancePath2.lineTo(36.0f, 59.476685f);
                pathInstancePath2.lineTo(14.145676f, 56.332874f);
                pathInstancePath2.cubicTo(11.192398f, 55.908035f, 9.0f, 53.377686f, 9.0f, 50.394005f);
                pathInstancePath2.lineTo(9.0f, 14.363441f);
                pathInstancePath2.cubicTo(9.0f, 14.220509f, 9.010215f, 14.077757f, 9.030567f, 13.936279f);
                pathInstancePath2.cubicTo(9.266482f, 12.296308f, 10.7871895f, 11.158093f, 12.427162f, 11.394009f);
                pathInstancePath2.lineTo(36.0f, 14.785034f);
                pathInstancePath2.close();
                canvas.drawPath(pathInstancePath2, paintInstancePaint5);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
