package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_info_circle extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 64;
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
                paintInstancePaint3.setColor(419430400);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(32.0f, 58.6667f);
                pathInstancePath.cubicTo(17.2724f, 58.6667f, 5.33331f, 46.7276f, 5.33331f, 32.0f);
                pathInstancePath.cubicTo(5.33331f, 17.2724f, 17.2724f, 5.33334f, 32.0f, 5.33334f);
                pathInstancePath.cubicTo(46.7276f, 5.33334f, 58.6666f, 17.2724f, 58.6666f, 32.0f);
                pathInstancePath.cubicTo(58.6666f, 46.7276f, 46.7276f, 58.6667f, 32.0f, 58.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(34.0f, 26.6667f);
                pathInstancePath.lineTo(34.0f, 45.3333f);
                pathInstancePath.lineTo(30.0f, 45.3333f);
                pathInstancePath.lineTo(30.0f, 26.6667f);
                pathInstancePath.lineTo(34.0f, 26.6667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(32.0f, 24.0f);
                pathInstancePath.cubicTo(33.4727f, 24.0f, 34.6666f, 22.8061f, 34.6666f, 21.3333f);
                pathInstancePath.cubicTo(34.6666f, 19.8606f, 33.4727f, 18.6667f, 32.0f, 18.6667f);
                pathInstancePath.cubicTo(30.5272f, 18.6667f, 29.3333f, 19.8606f, 29.3333f, 21.3333f);
                pathInstancePath.cubicTo(29.3333f, 22.8061f, 30.5272f, 24.0f, 32.0f, 24.0f);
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
