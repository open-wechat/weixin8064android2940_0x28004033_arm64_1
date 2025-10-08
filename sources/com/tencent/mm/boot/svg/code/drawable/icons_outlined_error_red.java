package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_error_red extends c {
    private final int width = 18;
    private final int height = 18;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 18;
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
                paintInstancePaint3.setColor(-372399);
                paintInstancePaint3.setColor(-372399);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(9.00033f, 17.3327f);
                pathInstancePath.cubicTo(4.39795f, 17.3327f, 0.666992f, 13.6017f, 0.666992f, 8.99935f);
                pathInstancePath.cubicTo(0.666992f, 4.39698f, 4.39795f, 0.666016f, 9.00033f, 0.666016f);
                pathInstancePath.cubicTo(13.6027f, 0.666016f, 17.3337f, 4.39698f, 17.3337f, 8.99935f);
                pathInstancePath.cubicTo(17.3337f, 13.6017f, 13.6027f, 17.3327f, 9.00033f, 17.3327f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.15285f, 3.99935f);
                pathInstancePath.lineTo(9.84591f, 3.99935f);
                pathInstancePath.lineTo(9.74876f, 10.7466f);
                pathInstancePath.lineTo(8.25f, 10.7466f);
                pathInstancePath.lineTo(8.15285f, 3.99935f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.04197f, 13.0675f);
                pathInstancePath.cubicTo(8.04197f, 13.6026f, 8.46987f, 14.0107f, 8.99656f, 14.0107f);
                pathInstancePath.cubicTo(9.53464f, 14.0107f, 9.95685f, 13.6026f, 9.95685f, 13.0675f);
                pathInstancePath.cubicTo(9.95685f, 12.5325f, 9.53464f, 12.1243f, 8.99656f, 12.1243f);
                pathInstancePath.cubicTo(8.46987f, 12.1243f, 8.04197f, 12.5325f, 8.04197f, 13.0675f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
