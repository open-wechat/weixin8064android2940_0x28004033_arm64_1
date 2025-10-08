package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class arrow_double_regular extends c {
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
        pathInstancePath.moveTo(5.51953f, 11.4851f);
        pathInstancePath.lineTo(6.58019f, 12.5458f);
        pathInstancePath.lineTo(12.0048f, 7.12119f);
        pathInstancePath.lineTo(17.4294f, 12.5458f);
        pathInstancePath.lineTo(18.4901f, 11.4851f);
        pathInstancePath.lineTo(12.7112f, 5.70625f);
        pathInstancePath.cubicTo(12.3176f, 5.31266f, 11.6886f, 5.31612f, 11.2984f, 5.70625f);
        pathInstancePath.lineTo(5.51953f, 11.4851f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.51953f, 17.4851f);
        pathInstancePath.lineTo(6.58019f, 18.5458f);
        pathInstancePath.lineTo(12.0048f, 13.1212f);
        pathInstancePath.lineTo(17.4294f, 18.5458f);
        pathInstancePath.lineTo(18.4901f, 17.4851f);
        pathInstancePath.lineTo(12.7112f, 11.7062f);
        pathInstancePath.cubicTo(12.3176f, 11.3127f, 11.6886f, 11.3161f, 11.2984f, 11.7062f);
        pathInstancePath.lineTo(5.51953f, 17.4851f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
