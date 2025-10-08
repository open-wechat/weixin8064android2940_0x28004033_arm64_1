package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mall_wallet_icon extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
        }
        if (i16 == 2) {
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
            pathInstancePath.moveTo(110.0f, 70.0f);
            pathInstancePath.lineTo(110.0f, 71.0f);
            pathInstancePath.cubicTo(110.0f, 71.34247f, 109.96557f, 71.67689f, 109.89998f, 72.0f);
            pathInstancePath.lineTo(110.0f, 72.0f);
            pathInstancePath.lineTo(110.0f, 95.0f);
            pathInstancePath.cubicTo(110.0f, 97.76142f, 107.76142f, 100.0f, 105.0f, 100.0f);
            pathInstancePath.lineTo(15.0f, 100.0f);
            pathInstancePath.cubicTo(12.238576f, 100.0f, 10.0f, 97.76142f, 10.0f, 95.0f);
            pathInstancePath.lineTo(10.0f, 25.0f);
            pathInstancePath.cubicTo(10.0f, 22.238577f, 12.238576f, 20.0f, 15.0f, 20.0f);
            pathInstancePath.lineTo(105.0f, 20.0f);
            pathInstancePath.cubicTo(107.76142f, 20.0f, 110.0f, 22.238577f, 110.0f, 25.0f);
            pathInstancePath.lineTo(110.0f, 48.0f);
            pathInstancePath.lineTo(109.89998f, 48.0f);
            pathInstancePath.cubicTo(109.96557f, 48.32311f, 110.0f, 48.657536f, 110.0f, 49.0f);
            pathInstancePath.lineTo(110.0f, 50.0f);
            pathInstancePath.lineTo(110.0f, 70.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(104.0f, 70.0f);
            pathInstancePath.lineTo(104.0f, 50.0f);
            pathInstancePath.lineTo(75.0f, 50.0f);
            pathInstancePath.cubicTo(69.47715f, 50.0f, 65.0f, 54.477154f, 65.0f, 60.0f);
            pathInstancePath.cubicTo(65.0f, 65.52285f, 69.47715f, 70.0f, 75.0f, 70.0f);
            pathInstancePath.lineTo(104.0f, 70.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(104.0f, 44.0f);
            pathInstancePath.lineTo(104.0f, 26.0f);
            pathInstancePath.lineTo(16.0f, 26.0f);
            pathInstancePath.lineTo(16.0f, 94.0f);
            pathInstancePath.lineTo(104.0f, 94.0f);
            pathInstancePath.lineTo(104.0f, 76.0f);
            pathInstancePath.lineTo(75.0f, 76.0f);
            pathInstancePath.cubicTo(66.163445f, 76.0f, 59.0f, 68.836555f, 59.0f, 60.0f);
            pathInstancePath.cubicTo(59.0f, 51.163445f, 66.163445f, 44.0f, 75.0f, 44.0f);
            pathInstancePath.lineTo(104.0f, 44.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(75.0f, 65.0f);
            pathInstancePath.cubicTo(72.23858f, 65.0f, 70.0f, 62.761425f, 70.0f, 60.0f);
            pathInstancePath.cubicTo(70.0f, 57.238575f, 72.23858f, 55.0f, 75.0f, 55.0f);
            pathInstancePath.cubicTo(77.76142f, 55.0f, 80.0f, 57.238575f, 80.0f, 60.0f);
            pathInstancePath.cubicTo(80.0f, 62.761425f, 77.76142f, 65.0f, 75.0f, 65.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
