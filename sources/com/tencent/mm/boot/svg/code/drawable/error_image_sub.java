package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class error_image_sub extends c {
    private final int width = 27;
    private final int height = 27;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 27;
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
                paintInstancePaint3.setColor(-772816);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(27.0f, 13.666667f);
                pathInstancePath.cubicTo(27.0f, 6.044f, 20.956f, 0.0f, 13.333333f, 0.0f);
                pathInstancePath.cubicTo(6.044f, 0.0f, 0.0f, 6.044f, 0.0f, 13.666667f);
                pathInstancePath.cubicTo(0.0f, 20.956f, 6.044f, 27.0f, 13.333333f, 27.0f);
                pathInstancePath.cubicTo(20.956f, 27.0f, 27.0f, 20.956f, 27.0f, 13.666667f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(13.5f, 6.0f);
                pathInstancePath2.cubicTo(14.334203f, 6.0f, 14.962531f, 6.674437f, 14.916311f, 7.5063977f);
                pathInstancePath2.lineTo(14.5f, 15.0f);
                pathInstancePath2.lineTo(12.5f, 15.0f);
                pathInstancePath2.lineTo(12.083689f, 7.5063977f);
                pathInstancePath2.cubicTo(12.037581f, 6.6764627f, 12.671573f, 6.0f, 13.5f, 6.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(13.5f, 20.0f);
                pathInstancePath2.cubicTo(12.671573f, 20.0f, 12.0f, 19.328426f, 12.0f, 18.5f);
                pathInstancePath2.cubicTo(12.0f, 17.671574f, 12.671573f, 17.0f, 13.5f, 17.0f);
                pathInstancePath2.cubicTo(14.328427f, 17.0f, 15.0f, 17.671574f, 15.0f, 18.5f);
                pathInstancePath2.cubicTo(15.0f, 19.328426f, 14.328427f, 20.0f, 13.5f, 20.0f);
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
