package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_stickers extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        pathInstancePath.moveTo(4.0f, 7.2f);
        pathInstancePath.cubicTo(4.0f, 5.43269f, 5.43269f, 4.0f, 7.2f, 4.0f);
        pathInstancePath.lineTo(24.8f, 4.0f);
        pathInstancePath.cubicTo(26.5673f, 4.0f, 28.0f, 5.43269f, 28.0f, 7.2f);
        pathInstancePath.lineTo(28.0f, 16.0f);
        pathInstancePath.lineTo(19.0f, 16.0f);
        pathInstancePath.cubicTo(17.3431f, 16.0f, 16.0f, 17.3431f, 16.0f, 19.0f);
        pathInstancePath.lineTo(16.0f, 28.0f);
        pathInstancePath.lineTo(7.2f, 28.0f);
        pathInstancePath.cubicTo(5.43269f, 28.0f, 4.0f, 26.5673f, 4.0f, 24.8f);
        pathInstancePath.lineTo(4.0f, 7.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.0f, 18.0f);
        pathInstancePath.cubicTo(18.8954f, 18.0f, 18.0f, 18.8954f, 18.0f, 20.0f);
        pathInstancePath.lineTo(18.0f, 28.0f);
        pathInstancePath.lineTo(28.0f, 18.0f);
        pathInstancePath.lineTo(20.0f, 18.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
