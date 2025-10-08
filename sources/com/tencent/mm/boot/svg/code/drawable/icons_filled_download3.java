package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_download3 extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.0f, 1.0f);
        pathInstancePath.lineTo(11.0f, 1.0f);
        pathInstancePath.lineTo(11.0f, 4.40039f);
        pathInstancePath.lineTo(4.5f, 4.40039f);
        pathInstancePath.cubicTo(3.94772f, 4.40039f, 3.5f, 4.84811f, 3.5f, 5.40039f);
        pathInstancePath.lineTo(3.5f, 20.4004f);
        pathInstancePath.cubicTo(3.5f, 20.9527f, 3.94772f, 21.4004f, 4.5f, 21.4004f);
        pathInstancePath.lineTo(19.5f, 21.4004f);
        pathInstancePath.cubicTo(20.0523f, 21.4004f, 20.5f, 20.9527f, 20.5f, 20.4004f);
        pathInstancePath.lineTo(20.5f, 5.40039f);
        pathInstancePath.cubicTo(20.5f, 4.84811f, 20.0523f, 4.40039f, 19.5f, 4.40039f);
        pathInstancePath.lineTo(13.0f, 4.40039f);
        pathInstancePath.lineTo(13.0f, 1.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.0f, 5.0f);
        pathInstancePath.lineTo(11.0f, 13.0862f);
        pathInstancePath.lineTo(8.20711f, 10.2933f);
        pathInstancePath.lineTo(6.79289f, 11.7075f);
        pathInstancePath.lineTo(11.2929f, 16.2075f);
        pathInstancePath.lineTo(12.0f, 16.9146f);
        pathInstancePath.lineTo(12.7071f, 16.2075f);
        pathInstancePath.lineTo(17.2071f, 11.7075f);
        pathInstancePath.lineTo(15.7929f, 10.2933f);
        pathInstancePath.lineTo(13.0f, 13.0862f);
        pathInstancePath.lineTo(13.0f, 5.0f);
        pathInstancePath.lineTo(11.0f, 5.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
