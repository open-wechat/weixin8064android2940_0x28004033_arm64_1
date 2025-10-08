package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_fans_msg_state_sending extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 60;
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
                paintInstancePaint3.setColor(-5592406);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(28.0f, 24.0f);
                pathInstancePath.lineTo(34.0f, 24.0f);
                pathInstancePath.lineTo(34.0f, 36.0f);
                pathInstancePath.lineTo(28.0f, 36.0f);
                pathInstancePath.lineTo(28.0f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(38.0f, 24.0f);
                pathInstancePath.lineTo(43.0f, 24.0f);
                pathInstancePath.lineTo(43.0f, 36.0f);
                pathInstancePath.lineTo(38.0f, 36.0f);
                pathInstancePath.lineTo(38.0f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(47.0f, 24.0f);
                pathInstancePath.lineTo(51.0f, 24.0f);
                pathInstancePath.lineTo(51.0f, 36.0f);
                pathInstancePath.lineTo(47.0f, 36.0f);
                pathInstancePath.lineTo(47.0f, 24.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(25.763962f, 14.012434f);
                pathInstancePath.cubicTo(26.998892f, 12.900997f, 28.0f, 13.345539f, 28.0f, 15.00742f);
                pathInstancePath.lineTo(28.0f, 44.99258f);
                pathInstancePath.cubicTo(28.0f, 46.653534f, 27.008198f, 47.107376f, 25.763962f, 45.987564f);
                pathInstancePath.lineTo(10.236038f, 32.012436f);
                pathInstancePath.cubicTo(9.001108f, 30.900997f, 8.991803f, 29.107378f, 10.236038f, 27.987566f);
                pathInstancePath.lineTo(25.763962f, 14.012434f);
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
