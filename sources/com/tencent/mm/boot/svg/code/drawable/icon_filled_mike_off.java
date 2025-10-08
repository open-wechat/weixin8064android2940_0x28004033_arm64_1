package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_mike_off extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.803045f, 14.681725f);
        pathInstancePath.cubicTo(17.246958f, 13.888364f, 17.5f, 12.973733f, 17.5f, 12.0f);
        pathInstancePath.lineTo(17.5f, 10.0f);
        pathInstancePath.lineTo(19.0f, 10.0f);
        pathInstancePath.lineTo(19.0f, 12.0f);
        pathInstancePath.cubicTo(19.0f, 13.390109f, 18.594795f, 14.685577f, 17.896053f, 15.774734f);
        pathInstancePath.lineTo(22.091883f, 19.970562f);
        pathInstancePath.lineTo(21.031223f, 21.031223f);
        pathInstancePath.lineTo(4.0606604f, 4.0606604f);
        pathInstancePath.lineTo(5.1213202f, 3.0f);
        pathInstancePath.lineTo(8.001753f, 5.8804326f);
        pathInstancePath.cubicTo(8.064982f, 3.7266023f, 9.830856f, 2.0f, 12.0f, 2.0f);
        pathInstancePath.cubicTo(14.209139f, 2.0f, 16.0f, 3.790861f, 16.0f, 6.0f);
        pathInstancePath.lineTo(16.0f, 12.0f);
        pathInstancePath.cubicTo(16.0f, 12.554274f, 15.887263f, 13.082216f, 15.68347f, 13.562149f);
        pathInstancePath.lineTo(16.803045f, 14.681725f);
        pathInstancePath.lineTo(16.803045f, 14.681725f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.681725f, 16.803045f);
        pathInstancePath.lineTo(15.774734f, 17.896053f);
        pathInstancePath.cubicTo(14.884093f, 18.467438f, 13.8554945f, 18.842539f, 12.75f, 18.960293f);
        pathInstancePath.lineTo(12.75f, 22.0f);
        pathInstancePath.lineTo(11.25f, 22.0f);
        pathInstancePath.lineTo(11.25f, 18.960293f);
        pathInstancePath.cubicTo(7.736675f, 18.586063f, 5.0f, 15.612624f, 5.0f, 12.0f);
        pathInstancePath.lineTo(5.0f, 10.0f);
        pathInstancePath.lineTo(6.5f, 10.0f);
        pathInstancePath.lineTo(6.5f, 12.0f);
        pathInstancePath.cubicTo(6.5f, 15.037566f, 8.962434f, 17.5f, 12.0f, 17.5f);
        pathInstancePath.cubicTo(12.973733f, 17.5f, 13.888364f, 17.246958f, 14.681725f, 16.803045f);
        pathInstancePath.lineTo(14.681725f, 16.803045f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.562149f, 15.68347f);
        pathInstancePath.cubicTo(13.082216f, 15.887263f, 12.554274f, 16.0f, 12.0f, 16.0f);
        pathInstancePath.cubicTo(9.790861f, 16.0f, 8.0f, 14.209139f, 8.0f, 12.0f);
        pathInstancePath.lineTo(8.0f, 10.121321f);
        pathInstancePath.lineTo(13.562149f, 15.68347f);
        pathInstancePath.lineTo(13.562149f, 15.68347f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
