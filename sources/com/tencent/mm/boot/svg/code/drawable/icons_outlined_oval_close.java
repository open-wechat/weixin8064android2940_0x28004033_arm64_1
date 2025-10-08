package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_oval_close extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 20;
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
                paintInstancePaint3.setColor(-1);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.0f, 20.0f);
                pathInstancePath.cubicTo(4.47715f, 20.0f, 0.0f, 15.5228f, 0.0f, 10.0f);
                pathInstancePath.cubicTo(0.0f, 4.47715f, 4.47715f, 0.0f, 10.0f, 0.0f);
                pathInstancePath.cubicTo(15.5228f, 0.0f, 20.0f, 4.47715f, 20.0f, 10.0f);
                pathInstancePath.cubicTo(20.0f, 15.5228f, 15.5228f, 20.0f, 10.0f, 20.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0f, 18.8f);
                pathInstancePath.cubicTo(14.8601f, 18.8f, 18.8f, 14.8601f, 18.8f, 10.0f);
                pathInstancePath.cubicTo(18.8f, 5.13989f, 14.8601f, 1.2f, 10.0f, 1.2f);
                pathInstancePath.cubicTo(5.13989f, 1.2f, 1.2f, 5.13989f, 1.2f, 10.0f);
                pathInstancePath.cubicTo(1.2f, 14.8601f, 5.13989f, 18.8f, 10.0f, 18.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.1113f, 6.0402f);
                pathInstancePath.lineTo(13.9598f, 6.88873f);
                pathInstancePath.lineTo(10.8485f, 10.0f);
                pathInstancePath.lineTo(13.9598f, 13.1113f);
                pathInstancePath.lineTo(13.1113f, 13.9598f);
                pathInstancePath.lineTo(10.0f, 10.8485f);
                pathInstancePath.lineTo(6.88873f, 13.9598f);
                pathInstancePath.lineTo(6.0402f, 13.1113f);
                pathInstancePath.lineTo(9.15147f, 10.0f);
                pathInstancePath.lineTo(6.0402f, 6.88873f);
                pathInstancePath.lineTo(6.88873f, 6.0402f);
                pathInstancePath.lineTo(10.0f, 9.15147f);
                pathInstancePath.lineTo(13.1113f, 6.0402f);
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
