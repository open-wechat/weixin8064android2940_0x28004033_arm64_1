package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class search_in_page extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setStrokeWidth(1.6f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.80005f, 8.79999f);
        pathInstancePath.lineTo(20.8f, 8.79999f);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.6f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.80005f, 12.8f);
        pathInstancePath2.lineTo(14.8f, 12.8f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.6f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(24.8f, 25.8f);
        pathInstancePath3.lineTo(28.3f, 29.8f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(1.6f);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(20.3f, 14.599999f);
        pathInstancePath4.cubicTo(24.000307f, 14.599999f, 27.0f, 17.599691f, 27.0f, 21.3f);
        pathInstancePath4.cubicTo(27.0f, 25.000307f, 24.000307f, 28.0f, 20.3f, 28.0f);
        pathInstancePath4.cubicTo(16.599691f, 28.0f, 13.599999f, 25.000307f, 13.599999f, 21.3f);
        pathInstancePath4.cubicTo(13.599999f, 17.599691f, 16.599691f, 14.599999f, 20.3f, 14.599999f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(6.8f, 3.0f);
        pathInstancePath5.cubicTo(5.80589f, 3.0f, 5.0f, 3.80589f, 5.0f, 4.8f);
        pathInstancePath5.lineTo(5.0f, 26.8f);
        pathInstancePath5.cubicTo(5.0f, 27.7941f, 5.80589f, 28.6f, 6.8f, 28.6f);
        pathInstancePath5.lineTo(15.0348f, 28.6f);
        pathInstancePath5.cubicTo(14.4011f, 28.1422f, 13.8295f, 27.6038f, 13.3347f, 27.0f);
        pathInstancePath5.lineTo(6.8f, 27.0f);
        pathInstancePath5.cubicTo(6.68954f, 27.0f, 6.6f, 26.9105f, 6.6f, 26.8f);
        pathInstancePath5.lineTo(6.6f, 4.8f);
        pathInstancePath5.cubicTo(6.6f, 4.68954f, 6.68954f, 4.6f, 6.8f, 4.6f);
        pathInstancePath5.lineTo(23.3f, 4.6f);
        pathInstancePath5.cubicTo(23.4105f, 4.6f, 23.5f, 4.68954f, 23.5f, 4.8f);
        pathInstancePath5.lineTo(23.5f, 12.8855f);
        pathInstancePath5.cubicTo(24.0625f, 13.0996f, 24.598f, 13.3684f, 25.1f, 13.6855f);
        pathInstancePath5.lineTo(25.1f, 4.8f);
        pathInstancePath5.cubicTo(25.1f, 3.80589f, 24.2941f, 3.0f, 23.3f, 3.0f);
        pathInstancePath5.lineTo(6.8f, 3.0f);
        pathInstancePath5.close();
        pathInstancePath5.moveTo(25.1f, 15.6678f);
        pathInstancePath5.cubicTo(24.6164f, 15.2553f, 24.0791f, 14.904f, 23.5f, 14.6258f);
        pathInstancePath5.lineTo(23.5f, 15.8f);
        pathInstancePath5.lineTo(25.1f, 15.8f);
        pathInstancePath5.lineTo(25.1f, 15.6678f);
        pathInstancePath5.close();
        pathInstancePath5.moveTo(15.5806f, 27.0f);
        pathInstancePath5.cubicTo(15.8092f, 27.1895f, 16.0494f, 27.3655f, 16.3f, 27.5268f);
        pathInstancePath5.lineTo(16.3f, 27.0f);
        pathInstancePath5.lineTo(15.5806f, 27.0f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
