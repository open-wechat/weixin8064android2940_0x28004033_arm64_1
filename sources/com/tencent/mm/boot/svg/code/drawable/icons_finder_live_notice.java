package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_finder_live_notice extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
        if (i16 != 2) {
            return 0;
        }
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(2.0f, 4.84992f);
        pathInstancePath.cubicTo(2.0f, 4.29763f, 2.44772f, 3.84991f, 3.0f, 3.84991f);
        pathInstancePath.lineTo(21.0f, 3.84991f);
        pathInstancePath.cubicTo(21.5523f, 3.84991f, 22.0f, 4.29763f, 22.0f, 4.84991f);
        pathInstancePath.lineTo(22.0f, 19.8499f);
        pathInstancePath.cubicTo(22.0f, 20.4022f, 21.5523f, 20.8499f, 21.0f, 20.8499f);
        pathInstancePath.lineTo(3.0f, 20.8499f);
        pathInstancePath.cubicTo(2.44772f, 20.8499f, 2.0f, 20.4022f, 2.0f, 19.8499f);
        pathInstancePath.lineTo(2.0f, 4.84992f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.2f, 19.6499f);
        pathInstancePath.lineTo(3.2f, 5.04991f);
        pathInstancePath.lineTo(20.8f, 5.04991f);
        pathInstancePath.lineTo(20.8f, 19.6499f);
        pathInstancePath.lineTo(3.2f, 19.6499f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.5f, 2.20001f);
        pathInstancePath2.lineTo(7.7f, 2.20001f);
        pathInstancePath2.lineTo(7.7f, 4.2000103f);
        pathInstancePath2.lineTo(6.5f, 4.2000103f);
        pathInstancePath2.lineTo(6.5f, 2.20001f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(16.3f, 2.20001f);
        pathInstancePath3.lineTo(17.5f, 2.20001f);
        pathInstancePath3.lineTo(17.5f, 4.2000103f);
        pathInstancePath3.lineTo(16.3f, 4.2000103f);
        pathInstancePath3.lineTo(16.3f, 2.20001f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(2.0f, 7.59991f);
        pathInstancePath4.lineTo(22.0f, 7.59991f);
        pathInstancePath4.lineTo(22.0f, 8.69991f);
        pathInstancePath4.lineTo(2.0f, 8.69991f);
        pathInstancePath4.lineTo(2.0f, 7.59991f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint8.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(0.6f);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(10.9169f, 15.9301f);
        pathInstancePath5.lineTo(8.65278f, 13.666f);
        pathInstancePath5.lineTo(8.19995f, 14.1188f);
        pathInstancePath5.lineTo(10.615f, 16.5339f);
        pathInstancePath5.cubicTo(10.7818f, 16.7006f, 11.0521f, 16.7006f, 11.2188f, 16.5339f);
        pathInstancePath5.lineTo(16.2f, 11.5527f);
        pathInstancePath5.lineTo(15.7471f, 11.0999f);
        pathInstancePath5.lineTo(10.9169f, 15.9301f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.drawPath(pathInstancePath5, paintInstancePaint8);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
