package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mall_index_coinpurse extends c {
    private final int width = 90;
    private final int height = 70;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 90;
        }
        if (i16 == 1) {
            return 70;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(69.0f, 50.0f);
        pathInstancePath.lineTo(21.0f, 50.0f);
        pathInstancePath.lineTo(21.0f, 52.008118f);
        pathInstancePath.cubicTo(21.0f, 53.108204f, 20.113445f, 54.0f, 18.994081f, 54.0f);
        pathInstancePath.lineTo(16.005919f, 54.0f);
        pathInstancePath.cubicTo(14.898081f, 54.0f, 14.0f, 53.1066f, 14.0f, 52.008118f);
        pathInstancePath.lineTo(14.0f, 50.0f);
        pathInstancePath.lineTo(0.0f, 50.0f);
        pathInstancePath.lineTo(0.0f, 43.0f);
        pathInstancePath.lineTo(14.0f, 43.0f);
        pathInstancePath.lineTo(14.0f, 43.0f);
        pathInstancePath.lineTo(14.0f, 40.991882f);
        pathInstancePath.cubicTo(14.0f, 39.891796f, 14.886555f, 39.0f, 16.005919f, 39.0f);
        pathInstancePath.lineTo(18.994081f, 39.0f);
        pathInstancePath.cubicTo(20.10192f, 39.0f, 21.0f, 39.8934f, 21.0f, 40.991882f);
        pathInstancePath.lineTo(21.0f, 43.0f);
        pathInstancePath.lineTo(69.0f, 43.0f);
        pathInstancePath.lineTo(69.0f, 40.991882f);
        pathInstancePath.cubicTo(69.0f, 39.891796f, 69.88656f, 39.0f, 71.00592f, 39.0f);
        pathInstancePath.lineTo(73.99408f, 39.0f);
        pathInstancePath.cubicTo(75.10192f, 39.0f, 76.0f, 39.8934f, 76.0f, 40.991882f);
        pathInstancePath.lineTo(76.0f, 43.0f);
        pathInstancePath.lineTo(90.0f, 43.0f);
        pathInstancePath.lineTo(90.0f, 50.0f);
        pathInstancePath.lineTo(76.0f, 50.0f);
        pathInstancePath.lineTo(76.0f, 52.008118f);
        pathInstancePath.cubicTo(76.0f, 53.108204f, 75.11344f, 54.0f, 73.99408f, 54.0f);
        pathInstancePath.lineTo(71.00592f, 54.0f);
        pathInstancePath.cubicTo(69.89808f, 54.0f, 69.0f, 53.1066f, 69.0f, 52.008118f);
        pathInstancePath.lineTo(69.0f, 50.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(0.0f, 3.99323f);
        pathInstancePath.cubicTo(0.0f, 2.8923995f, 0.8907616f, 2.0f, 2.0059645f, 2.0f);
        pathInstancePath.lineTo(87.99403f, 2.0f);
        pathInstancePath.cubicTo(89.1019f, 2.0f, 90.0f, 2.8954434f, 90.0f, 3.99323f);
        pathInstancePath.lineTo(90.0f, 66.00677f);
        pathInstancePath.cubicTo(90.0f, 67.1076f, 89.10924f, 68.0f, 87.99403f, 68.0f);
        pathInstancePath.lineTo(2.0059645f, 68.0f);
        pathInstancePath.cubicTo(0.898101f, 68.0f, 0.0f, 67.10455f, 0.0f, 66.00677f);
        pathInstancePath.lineTo(0.0f, 3.99323f);
        pathInstancePath.close();
        canvas.saveLayerAlpha(null, 128, 31);
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
