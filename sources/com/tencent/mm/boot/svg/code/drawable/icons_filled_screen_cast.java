package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_screen_cast extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(21.0f, 3.0f);
        pathInstancePath.cubicTo(21.5523f, 3.0f, 22.0f, 3.44772f, 22.0f, 4.0f);
        pathInstancePath.lineTo(22.0f, 15.0f);
        pathInstancePath.cubicTo(22.0f, 15.5523f, 21.5523f, 16.0f, 21.0f, 16.0f);
        pathInstancePath.lineTo(16.098f, 16.0f);
        pathInstancePath.lineTo(16.964f, 17.5f);
        pathInstancePath.lineTo(17.0f, 17.5f);
        pathInstancePath.lineTo(17.0f, 17.563f);
        pathInstancePath.lineTo(19.0021f, 21.0311f);
        pathInstancePath.lineTo(17.27f, 22.0311f);
        pathInstancePath.lineTo(15.808f, 19.5f);
        pathInstancePath.lineTo(8.193f, 19.5f);
        pathInstancePath.lineTo(6.73205f, 22.0311f);
        pathInstancePath.lineTo(5.0f, 21.0311f);
        pathInstancePath.lineTo(7.0f, 17.565f);
        pathInstancePath.lineTo(7.0f, 17.5f);
        pathInstancePath.lineTo(7.037f, 17.5f);
        pathInstancePath.lineTo(7.903f, 16.0f);
        pathInstancePath.lineTo(3.0f, 16.0f);
        pathInstancePath.cubicTo(2.44772f, 16.0f, 2.0f, 15.5523f, 2.0f, 15.0f);
        pathInstancePath.lineTo(2.0f, 4.0f);
        pathInstancePath.cubicTo(2.0f, 3.44772f, 2.44772f, 3.0f, 3.0f, 3.0f);
        pathInstancePath.lineTo(21.0f, 3.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.7871f, 16.0f);
        pathInstancePath.lineTo(10.2141f, 16.0f);
        pathInstancePath.lineTo(9.34814f, 17.5f);
        pathInstancePath.lineTo(14.6531f, 17.5f);
        pathInstancePath.lineTo(13.7871f, 16.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
