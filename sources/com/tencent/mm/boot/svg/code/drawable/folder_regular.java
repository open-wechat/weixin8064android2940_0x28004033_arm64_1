package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class folder_regular extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.75f, 4.0f);
        pathInstancePath.lineTo(10.625f, 5.5f);
        pathInstancePath.lineTo(21.0f, 5.5f);
        pathInstancePath.cubicTo(21.5523f, 5.5f, 22.0f, 5.94772f, 22.0f, 6.5f);
        pathInstancePath.lineTo(22.0f, 9.0f);
        pathInstancePath.lineTo(22.0f, 10.2f);
        pathInstancePath.lineTo(22.0f, 19.0f);
        pathInstancePath.cubicTo(22.0f, 19.5523f, 21.5523f, 20.0f, 21.0f, 20.0f);
        pathInstancePath.lineTo(3.0f, 20.0f);
        pathInstancePath.cubicTo(2.44772f, 20.0f, 2.0f, 19.5523f, 2.0f, 19.0f);
        pathInstancePath.lineTo(2.0f, 10.2f);
        pathInstancePath.lineTo(2.0f, 9.0f);
        pathInstancePath.lineTo(2.0f, 5.0f);
        pathInstancePath.cubicTo(2.0f, 4.44772f, 2.44772f, 4.0f, 3.0f, 4.0f);
        pathInstancePath.lineTo(8.75f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.2f, 10.2f);
        pathInstancePath.lineTo(3.2f, 18.8f);
        pathInstancePath.lineTo(20.8f, 18.8f);
        pathInstancePath.lineTo(20.8f, 10.2f);
        pathInstancePath.lineTo(3.2f, 10.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.8f, 9.0f);
        pathInstancePath.lineTo(3.2f, 9.0f);
        pathInstancePath.lineTo(3.2f, 5.2f);
        pathInstancePath.lineTo(8.32906f, 5.2f);
        pathInstancePath.lineTo(10.2041f, 6.7f);
        pathInstancePath.lineTo(20.8f, 6.7f);
        pathInstancePath.lineTo(20.8f, 9.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
