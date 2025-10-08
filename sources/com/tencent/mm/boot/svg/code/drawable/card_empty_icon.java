package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class card_empty_icon extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 64;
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
        canvas.saveLayerAlpha(null, 12, 31);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(64.0f, 38.090908f);
        pathInstancePath.lineTo(64.0f, 52.545456f);
        pathInstancePath.cubicTo(64.0f, 54.20231f, 62.656853f, 55.545456f, 61.0f, 55.545456f);
        pathInstancePath.lineTo(3.0f, 55.545456f);
        pathInstancePath.cubicTo(1.3431457f, 55.545456f, 2.0290612E-16f, 54.20231f, 0.0f, 52.545456f);
        pathInstancePath.lineTo(0.0f, 38.090908f);
        pathInstancePath.cubicTo(3.213293f, 38.090908f, 5.818182f, 35.48602f, 5.818182f, 32.272728f);
        pathInstancePath.cubicTo(5.818182f, 29.059435f, 3.213293f, 26.454546f, 4.9790656E-16f, 26.454546f);
        pathInstancePath.lineTo(0.0f, 12.0f);
        pathInstancePath.cubicTo(-2.0290612E-16f, 10.343145f, 1.3431457f, 9.0f, 3.0f, 9.0f);
        pathInstancePath.lineTo(61.0f, 9.0f);
        pathInstancePath.cubicTo(62.656853f, 9.0f, 64.0f, 10.343145f, 64.0f, 12.0f);
        pathInstancePath.lineTo(64.0f, 26.454546f);
        pathInstancePath.cubicTo(60.786705f, 26.454546f, 58.18182f, 29.059435f, 58.18182f, 32.272728f);
        pathInstancePath.cubicTo(58.18182f, 35.48602f, 60.786705f, 38.090908f, 64.0f, 38.090908f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.045454f, 20.636364f);
        pathInstancePath.cubicTo(14.769312f, 20.636364f, 14.545454f, 20.860222f, 14.545454f, 21.136364f);
        pathInstancePath.lineTo(14.545454f, 25.954546f);
        pathInstancePath.cubicTo(14.545454f, 26.230688f, 14.769312f, 26.454546f, 15.045454f, 26.454546f);
        pathInstancePath.lineTo(40.227272f, 26.454546f);
        pathInstancePath.cubicTo(40.503414f, 26.454546f, 40.727272f, 26.230688f, 40.727272f, 25.954546f);
        pathInstancePath.lineTo(40.727272f, 21.136364f);
        pathInstancePath.cubicTo(40.727272f, 20.860222f, 40.503414f, 20.636364f, 40.227272f, 20.636364f);
        pathInstancePath.lineTo(15.045454f, 20.636364f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.045454f, 32.272728f);
        pathInstancePath.cubicTo(14.769312f, 32.272728f, 14.545454f, 32.496586f, 14.545454f, 32.772728f);
        pathInstancePath.lineTo(14.545454f, 37.590908f);
        pathInstancePath.cubicTo(14.545454f, 37.86705f, 14.769312f, 38.090908f, 15.045454f, 38.090908f);
        pathInstancePath.lineTo(31.5f, 38.090908f);
        pathInstancePath.cubicTo(31.776142f, 38.090908f, 32.0f, 37.86705f, 32.0f, 37.590908f);
        pathInstancePath.lineTo(32.0f, 32.772728f);
        pathInstancePath.cubicTo(32.0f, 32.496586f, 31.776142f, 32.272728f, 31.5f, 32.272728f);
        pathInstancePath.lineTo(15.045454f, 32.272728f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
