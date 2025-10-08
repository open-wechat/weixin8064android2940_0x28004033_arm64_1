package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_arrow_down_circle extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(48.15f, 33.43f);
        pathInstancePath.lineTo(45.29f, 30.6f);
        pathInstancePath.lineTo(36.0f, 39.56f);
        pathInstancePath.lineTo(26.71f, 30.600002f);
        pathInstancePath.lineTo(23.849998f, 33.43f);
        pathInstancePath.lineTo(34.11f, 43.39f);
        pathInstancePath.cubicTo(35.16f, 44.39f, 36.84f, 44.39f, 37.89f, 43.39f);
        pathInstancePath.lineTo(48.15f, 33.43f);
        pathInstancePath.lineTo(48.16f, 33.43f);
        pathInstancePath.lineTo(48.15f, 33.43f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(63.0f, 36.0f);
        pathInstancePath2.cubicTo(63.0f, 50.9f, 50.9f, 63.0f, 36.0f, 63.0f);
        pathInstancePath2.cubicTo(21.1f, 63.0f, 9.0f, 50.9f, 9.0f, 36.0f);
        pathInstancePath2.cubicTo(9.0f, 21.1f, 21.1f, 9.0f, 36.0f, 9.0f);
        pathInstancePath2.cubicTo(50.9f, 9.0f, 63.0f, 21.1f, 63.0f, 36.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(59.76f, 36.0f);
        pathInstancePath2.cubicTo(59.76f, 22.880001f, 49.12f, 12.24f, 36.0f, 12.24f);
        pathInstancePath2.cubicTo(22.880001f, 12.24f, 12.24f, 22.880001f, 12.24f, 36.0f);
        pathInstancePath2.cubicTo(12.24f, 49.12f, 22.880001f, 59.760002f, 36.0f, 59.760002f);
        pathInstancePath2.cubicTo(49.12f, 59.760002f, 59.760002f, 49.120003f, 59.760002f, 36.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
