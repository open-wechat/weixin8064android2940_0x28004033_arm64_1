package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class volume_adjust_regular extends c {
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
        pathInstancePath.moveTo(12.0928f, 4.695f);
        pathInstancePath.cubicTo(12.7228f, 4.0642f, 13.7998f, 4.5117f, 13.7998f, 5.40399f);
        pathInstancePath.lineTo(13.7998f, 18.5965f);
        pathInstancePath.cubicTo(13.7998f, 19.4889f, 12.7227f, 19.9355f, 12.0928f, 19.3046f);
        pathInstancePath.lineTo(8.2998f, 15.5057f);
        pathInstancePath.lineTo(3.7998f, 15.5057f);
        pathInstancePath.cubicTo(3.24763f, 15.5056f, 2.7998f, 15.0568f, 2.7998f, 14.5037f);
        pathInstancePath.lineTo(2.7998f, 9.49584f);
        pathInstancePath.cubicTo(2.79994f, 8.94286f, 3.24771f, 8.49499f, 3.7998f, 8.49485f);
        pathInstancePath.lineTo(8.2998f, 8.49485f);
        pathInstancePath.lineTo(12.0928f, 4.695f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.79688f, 9.69604f);
        pathInstancePath.lineTo(4.0f, 9.69604f);
        pathInstancePath.lineTo(4.0f, 14.3035f);
        pathInstancePath.lineTo(8.79688f, 14.3035f);
        pathInstancePath.lineTo(12.5996f, 18.1131f);
        pathInstancePath.lineTo(12.5996f, 5.8874f);
        pathInstancePath.lineTo(8.79688f, 9.69604f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.2002f, 17.2f);
        pathInstancePath.lineTo(16.0f, 17.2f);
        pathInstancePath.lineTo(16.0f, 15.9998f);
        pathInstancePath.lineTo(21.2002f, 15.9998f);
        pathInstancePath.lineTo(21.2002f, 17.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.2002f, 7.19991f);
        pathInstancePath.lineTo(21.2002f, 7.19991f);
        pathInstancePath.lineTo(21.2002f, 8.40013f);
        pathInstancePath.lineTo(19.2002f, 8.40013f);
        pathInstancePath.lineTo(19.2002f, 10.4002f);
        pathInstancePath.lineTo(18.001f, 10.4002f);
        pathInstancePath.lineTo(18.001f, 8.40013f);
        pathInstancePath.lineTo(16.0f, 8.40013f);
        pathInstancePath.lineTo(16.0f, 7.19991f);
        pathInstancePath.lineTo(18.001f, 7.19991f);
        pathInstancePath.lineTo(18.001f, 5.19989f);
        pathInstancePath.lineTo(19.2002f, 5.19989f);
        pathInstancePath.lineTo(19.2002f, 7.19991f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
