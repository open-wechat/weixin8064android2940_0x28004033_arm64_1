package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_mini_select_overlay_regular extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 12;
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
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(6.0f, 12.0f);
                pathInstancePath.cubicTo(9.31371f, 12.0f, 12.0f, 9.31371f, 12.0f, 6.0f);
                pathInstancePath.cubicTo(12.0f, 2.68629f, 9.31371f, 0.0f, 6.0f, 0.0f);
                pathInstancePath.cubicTo(2.68629f, 0.0f, 0.0f, 2.68629f, 0.0f, 6.0f);
                pathInstancePath.cubicTo(0.0f, 9.31371f, 2.68629f, 12.0f, 6.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(2.84996f, 6.27236f);
                pathInstancePath.lineTo(4.82986f, 8.25226f);
                pathInstancePath.cubicTo(4.96654f, 8.38894f, 5.18815f, 8.38894f, 5.32483f, 8.25226f);
                pathInstancePath.lineTo(9.53212f, 4.04497f);
                pathInstancePath.lineTo(9.03714f, 3.55f);
                pathInstancePath.lineTo(5.07734f, 7.5098f);
                pathInstancePath.lineTo(3.34493f, 5.77739f);
                pathInstancePath.lineTo(2.84996f, 6.27236f);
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
