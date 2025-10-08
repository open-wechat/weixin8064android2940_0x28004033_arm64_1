package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class note_filled extends c {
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
        pathInstancePath.moveTo(18.5f, 18.9463f);
        pathInstancePath.cubicTo(18.3402f, 18.9874f, 18.1726f, 19.0093f, 18.0f, 19.0093f);
        pathInstancePath.lineTo(5.5f, 19.0093f);
        pathInstancePath.lineTo(5.5f, 20.5f);
        pathInstancePath.lineTo(18.0f, 20.5f);
        pathInstancePath.cubicTo(18.2761f, 20.5f, 18.5f, 20.2761f, 18.5f, 20.0f);
        pathInstancePath.lineTo(18.5f, 18.9463f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.0f, 2.0f);
        pathInstancePath.lineTo(18.0f, 2.0f);
        pathInstancePath.cubicTo(19.1046f, 2.0f, 20.0f, 2.89543f, 20.0f, 4.0f);
        pathInstancePath.lineTo(20.0f, 20.0f);
        pathInstancePath.cubicTo(20.0f, 21.1046f, 19.1046f, 22.0f, 18.0f, 22.0f);
        pathInstancePath.lineTo(4.0f, 22.0f);
        pathInstancePath.lineTo(4.0f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.0f, 3.5f);
        pathInstancePath.lineTo(7.0f, 17.5f);
        pathInstancePath.lineTo(8.5f, 17.5f);
        pathInstancePath.lineTo(8.5f, 3.5f);
        pathInstancePath.lineTo(7.0f, 3.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
