package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mall_pos_icon extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(35.0f, 25.999985f);
        pathInstancePath.lineTo(16.000061f, 25.999985f);
        pathInstancePath.lineTo(16.000061f, 45.0f);
        pathInstancePath.lineTo(10.0f, 45.0f);
        pathInstancePath.lineTo(10.0f, 25.0f);
        pathInstancePath.cubicTo(10.0f, 22.238577f, 12.238576f, 20.0f, 15.0f, 20.0f);
        pathInstancePath.lineTo(35.0f, 20.0f);
        pathInstancePath.lineTo(35.0f, 25.999985f);
        pathInstancePath.close();
        pathInstancePath.moveTo(35.0f, 94.000015f);
        pathInstancePath.lineTo(35.0f, 100.0f);
        pathInstancePath.lineTo(15.0f, 100.0f);
        pathInstancePath.cubicTo(12.238576f, 100.0f, 10.0f, 97.76142f, 10.0f, 95.0f);
        pathInstancePath.lineTo(10.0f, 75.0f);
        pathInstancePath.lineTo(16.000061f, 75.0f);
        pathInstancePath.lineTo(16.000061f, 94.000015f);
        pathInstancePath.lineTo(35.0f, 94.000015f);
        pathInstancePath.close();
        pathInstancePath.moveTo(85.0f, 25.999985f);
        pathInstancePath.lineTo(85.0f, 20.0f);
        pathInstancePath.lineTo(105.0f, 20.0f);
        pathInstancePath.cubicTo(107.76142f, 20.0f, 110.0f, 22.238577f, 110.0f, 25.0f);
        pathInstancePath.lineTo(110.0f, 45.0f);
        pathInstancePath.lineTo(103.99994f, 45.0f);
        pathInstancePath.lineTo(103.99994f, 25.999985f);
        pathInstancePath.lineTo(85.0f, 25.999985f);
        pathInstancePath.close();
        pathInstancePath.moveTo(85.0f, 94.000015f);
        pathInstancePath.lineTo(103.99994f, 94.000015f);
        pathInstancePath.lineTo(103.99994f, 75.0f);
        pathInstancePath.lineTo(110.0f, 75.0f);
        pathInstancePath.lineTo(110.0f, 95.0f);
        pathInstancePath.cubicTo(110.0f, 97.76142f, 107.76142f, 100.0f, 105.0f, 100.0f);
        pathInstancePath.lineTo(85.0f, 100.0f);
        pathInstancePath.lineTo(85.0f, 94.000015f);
        pathInstancePath.close();
        pathInstancePath.moveTo(54.142136f, 72.79163f);
        pathInstancePath.lineTo(83.18377f, 43.75f);
        pathInstancePath.lineTo(87.42641f, 47.99264f);
        pathInstancePath.lineTo(57.67767f, 77.74138f);
        pathInstancePath.cubicTo(55.725048f, 79.694f, 52.559223f, 79.694f, 50.6066f, 77.74138f);
        pathInstancePath.lineTo(35.0f, 62.134777f);
        pathInstancePath.lineTo(39.24264f, 57.892136f);
        pathInstancePath.lineTo(54.142136f, 72.79163f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
