package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class arrow_line_right_regular extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(20.6309f, 11.2236f);
            pathInstancePath.cubicTo(20.8645f, 11.4135f, 21.0f, 11.6989f, 21.0f, 12.0f);
            pathInstancePath.cubicTo(21.0f, 12.3011f, 20.8645f, 12.5865f, 20.6309f, 12.7764f);
            pathInstancePath.lineTo(12.6309f, 19.2764f);
            pathInstancePath.lineTo(11.3691f, 17.7236f);
            pathInstancePath.lineTo(17.1826f, 13.0f);
            pathInstancePath.lineTo(3.0f, 13.0f);
            pathInstancePath.lineTo(3.0f, 11.0f);
            pathInstancePath.lineTo(17.1826f, 11.0f);
            pathInstancePath.lineTo(11.3691f, 6.27637f);
            pathInstancePath.lineTo(12.6309f, 4.72363f);
            pathInstancePath.lineTo(20.6309f, 11.2236f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
