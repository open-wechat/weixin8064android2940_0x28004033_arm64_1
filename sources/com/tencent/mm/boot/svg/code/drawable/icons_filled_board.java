package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_board extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(21.0f, 3.0f);
        pathInstancePath2.cubicTo(21.552284f, 3.0f, 22.0f, 3.4477153f, 22.0f, 4.0f);
        pathInstancePath2.lineTo(22.0f, 15.0f);
        pathInstancePath2.cubicTo(22.0f, 15.552284f, 21.552284f, 16.0f, 21.0f, 16.0f);
        pathInstancePath2.lineTo(16.098f, 16.0f);
        pathInstancePath2.lineTo(16.964f, 17.5f);
        pathInstancePath2.lineTo(17.0f, 17.5f);
        pathInstancePath2.lineTo(17.0f, 17.563f);
        pathInstancePath2.lineTo(19.00205f, 21.03109f);
        pathInstancePath2.lineTo(17.27f, 22.03109f);
        pathInstancePath2.lineTo(15.808f, 19.5f);
        pathInstancePath2.lineTo(8.193f, 19.5f);
        pathInstancePath2.lineTo(6.732051f, 22.03109f);
        pathInstancePath2.lineTo(5.0f, 21.03109f);
        pathInstancePath2.lineTo(7.0f, 17.565f);
        pathInstancePath2.lineTo(7.0f, 17.5f);
        pathInstancePath2.lineTo(7.037f, 17.5f);
        pathInstancePath2.lineTo(7.903f, 16.0f);
        pathInstancePath2.lineTo(3.0f, 16.0f);
        pathInstancePath2.cubicTo(2.4477153f, 16.0f, 2.0f, 15.552284f, 2.0f, 15.0f);
        pathInstancePath2.lineTo(2.0f, 4.0f);
        pathInstancePath2.cubicTo(2.0f, 3.4477153f, 2.4477153f, 3.0f, 3.0f, 3.0f);
        pathInstancePath2.lineTo(21.0f, 3.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(13.787f, 16.0f);
        pathInstancePath2.lineTo(10.214f, 16.0f);
        pathInstancePath2.lineTo(9.348f, 17.5f);
        pathInstancePath2.lineTo(14.653f, 17.5f);
        pathInstancePath2.lineTo(13.787f, 16.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(20.0f, 5.0f);
        pathInstancePath2.lineTo(4.0f, 5.0f);
        pathInstancePath2.lineTo(4.0f, 14.0f);
        pathInstancePath2.lineTo(20.0f, 14.0f);
        pathInstancePath2.lineTo(20.0f, 5.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
