package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_keyboard_night extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(36.0f, 66.0f);
                pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
                pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
                pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
                pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.5f, 24.0f);
                pathInstancePath.lineTo(19.5f, 30.0f);
                pathInstancePath.lineTo(25.5f, 30.0f);
                pathInstancePath.lineTo(25.5f, 24.0f);
                pathInstancePath.lineTo(19.5f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(28.5f, 24.0f);
                pathInstancePath.lineTo(28.5f, 30.0f);
                pathInstancePath.lineTo(34.5f, 30.0f);
                pathInstancePath.lineTo(34.5f, 24.0f);
                pathInstancePath.lineTo(28.5f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(37.5f, 24.0f);
                pathInstancePath.lineTo(37.5f, 30.0f);
                pathInstancePath.lineTo(43.5f, 30.0f);
                pathInstancePath.lineTo(43.5f, 24.0f);
                pathInstancePath.lineTo(37.5f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(46.5f, 24.0f);
                pathInstancePath.lineTo(46.5f, 30.0f);
                pathInstancePath.lineTo(52.5f, 30.0f);
                pathInstancePath.lineTo(52.5f, 24.0f);
                pathInstancePath.lineTo(46.5f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(19.5f, 33.0f);
                pathInstancePath.lineTo(19.5f, 39.0f);
                pathInstancePath.lineTo(25.5f, 39.0f);
                pathInstancePath.lineTo(25.5f, 33.0f);
                pathInstancePath.lineTo(19.5f, 33.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(28.5f, 33.0f);
                pathInstancePath.lineTo(28.5f, 39.0f);
                pathInstancePath.lineTo(34.5f, 39.0f);
                pathInstancePath.lineTo(34.5f, 33.0f);
                pathInstancePath.lineTo(28.5f, 33.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(27.0f, 45.0f);
                pathInstancePath.lineTo(27.0f, 51.0f);
                pathInstancePath.lineTo(45.0f, 51.0f);
                pathInstancePath.lineTo(45.0f, 45.0f);
                pathInstancePath.lineTo(27.0f, 45.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(37.5f, 33.0f);
                pathInstancePath.lineTo(37.5f, 39.0f);
                pathInstancePath.lineTo(43.5f, 39.0f);
                pathInstancePath.lineTo(43.5f, 33.0f);
                pathInstancePath.lineTo(37.5f, 33.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(46.5f, 33.0f);
                pathInstancePath.lineTo(46.5f, 39.0f);
                pathInstancePath.lineTo(52.5f, 39.0f);
                pathInstancePath.lineTo(52.5f, 33.0f);
                pathInstancePath.lineTo(46.5f, 33.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
