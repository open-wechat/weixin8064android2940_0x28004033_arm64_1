package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_icons_outlined_time extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
        }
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
            paintInstancePaint3.setColor(-16777216);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.599999f, 11.502944f);
            pathInstancePath.lineTo(16.491169f, 15.394113f);
            pathInstancePath.lineTo(15.64264f, 16.242641f);
            pathInstancePath.lineTo(11.4f, 12.0f);
            pathInstancePath.lineTo(11.4f, 6.0f);
            pathInstancePath.lineTo(12.599999f, 6.0f);
            pathInstancePath.lineTo(12.599999f, 11.502944f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 22.0f);
            pathInstancePath.cubicTo(6.4771523f, 22.0f, 2.0f, 17.522848f, 2.0f, 12.0f);
            pathInstancePath.cubicTo(2.0f, 6.4771523f, 6.4771523f, 2.0f, 12.0f, 2.0f);
            pathInstancePath.cubicTo(17.522848f, 2.0f, 22.0f, 6.4771523f, 22.0f, 12.0f);
            pathInstancePath.cubicTo(22.0f, 17.522848f, 17.522848f, 22.0f, 12.0f, 22.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.0f, 20.8f);
            pathInstancePath.cubicTo(16.860106f, 20.8f, 20.8f, 16.860106f, 20.8f, 12.0f);
            pathInstancePath.cubicTo(20.8f, 7.139894f, 16.860106f, 3.2f, 12.0f, 3.2f);
            pathInstancePath.cubicTo(7.139894f, 3.2f, 3.2f, 7.139894f, 3.2f, 12.0f);
            pathInstancePath.cubicTo(3.2f, 16.860106f, 7.139894f, 20.8f, 12.0f, 20.8f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
