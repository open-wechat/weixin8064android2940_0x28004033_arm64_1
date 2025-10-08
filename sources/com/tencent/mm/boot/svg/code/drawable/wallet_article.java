package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wallet_article extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(1275068416);
            paintInstancePaint3.setColor(1275068416);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(5.33301f, 4.00008f);
            pathInstancePath.cubicTo(5.33301f, 3.2637f, 5.92996f, 2.66675f, 6.66634f, 2.66675f);
            pathInstancePath.lineTo(25.333f, 2.66675f);
            pathInstancePath.cubicTo(26.0694f, 2.66675f, 26.6663f, 3.2637f, 26.6663f, 4.00008f);
            pathInstancePath.lineTo(26.6663f, 28.0001f);
            pathInstancePath.cubicTo(26.6663f, 28.7365f, 26.0694f, 29.3334f, 25.333f, 29.3334f);
            pathInstancePath.lineTo(6.66634f, 29.3334f);
            pathInstancePath.cubicTo(5.92996f, 29.3334f, 5.33301f, 28.7365f, 5.33301f, 28.0001f);
            pathInstancePath.lineTo(5.33301f, 4.00008f);
            pathInstancePath.close();
            pathInstancePath.moveTo(6.93301f, 4.26675f);
            pathInstancePath.lineTo(6.93301f, 27.7334f);
            pathInstancePath.lineTo(25.0663f, 27.7334f);
            pathInstancePath.lineTo(25.0663f, 4.26675f);
            pathInstancePath.lineTo(6.93301f, 4.26675f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.333f, 10.6667f);
            pathInstancePath.cubicTo(10.2284f, 10.6667f, 9.33301f, 9.77132f, 9.33301f, 8.66675f);
            pathInstancePath.cubicTo(9.33301f, 7.56218f, 10.2284f, 6.66675f, 11.333f, 6.66675f);
            pathInstancePath.cubicTo(12.4376f, 6.66675f, 13.333f, 7.56218f, 13.333f, 8.66675f);
            pathInstancePath.cubicTo(13.333f, 9.77132f, 12.4376f, 10.6667f, 11.333f, 10.6667f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.33301f, 13.3334f);
            pathInstancePath.lineTo(19.333f, 13.3334f);
            pathInstancePath.lineTo(19.333f, 14.9334f);
            pathInstancePath.lineTo(9.33301f, 14.9334f);
            pathInstancePath.lineTo(9.33301f, 13.3334f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.33301f, 17.3334f);
            pathInstancePath.lineTo(14.6663f, 17.3334f);
            pathInstancePath.lineTo(14.6663f, 18.9334f);
            pathInstancePath.lineTo(9.33301f, 18.9334f);
            pathInstancePath.lineTo(9.33301f, 17.3334f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.33301f, 21.3334f);
            pathInstancePath.lineTo(14.6663f, 21.3334f);
            pathInstancePath.lineTo(14.6663f, 22.9334f);
            pathInstancePath.lineTo(9.33301f, 22.9334f);
            pathInstancePath.lineTo(9.33301f, 21.3334f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
