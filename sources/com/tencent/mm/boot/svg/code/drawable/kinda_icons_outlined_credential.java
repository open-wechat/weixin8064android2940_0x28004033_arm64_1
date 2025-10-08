package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_icons_outlined_credential extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(25.333334f, 2.6666667f);
                pathInstancePath.cubicTo(26.069714f, 2.6666667f, 26.666666f, 3.2636204f, 26.666666f, 4.0f);
                pathInstancePath.lineTo(26.666666f, 28.0f);
                pathInstancePath.cubicTo(26.666666f, 28.73638f, 26.069714f, 29.333334f, 25.333334f, 29.333334f);
                pathInstancePath.lineTo(6.6666665f, 29.333334f);
                pathInstancePath.cubicTo(5.930287f, 29.333334f, 5.3333335f, 28.73638f, 5.3333335f, 28.0f);
                pathInstancePath.lineTo(5.3333335f, 4.0f);
                pathInstancePath.cubicTo(5.3333335f, 3.2636204f, 5.930287f, 2.6666667f, 6.6666665f, 2.6666667f);
                pathInstancePath.lineTo(25.333334f, 2.6666667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(25.066668f, 4.266667f);
                pathInstancePath.lineTo(6.9333334f, 4.266667f);
                pathInstancePath.lineTo(6.9333334f, 27.733334f);
                pathInstancePath.lineTo(25.066668f, 27.733334f);
                pathInstancePath.lineTo(25.066668f, 4.266667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(14.666667f, 12.0f);
                pathInstancePath.lineTo(14.666667f, 13.6f);
                pathInstancePath.lineTo(9.333333f, 13.6f);
                pathInstancePath.lineTo(9.333333f, 12.0f);
                pathInstancePath.lineTo(14.666667f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.333334f, 8.0f);
                pathInstancePath.lineTo(17.333334f, 9.6f);
                pathInstancePath.lineTo(9.333333f, 9.6f);
                pathInstancePath.lineTo(9.333333f, 8.0f);
                pathInstancePath.lineTo(17.333334f, 8.0f);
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
