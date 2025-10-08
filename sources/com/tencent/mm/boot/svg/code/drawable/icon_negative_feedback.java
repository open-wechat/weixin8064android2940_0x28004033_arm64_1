package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_negative_feedback extends c {
    private final int width = 21;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 21;
        }
        if (i16 == 1) {
            return 14;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setColor(637534208);
            paintInstancePaint3.setStrokeWidth(0.583333f);
            paintInstancePaint3.setColor(637534208);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.291667f, 6.999997f);
            pathInstancePath.cubicTo(0.291667f, 3.2950885f, 3.2950885f, 0.291667f, 6.999997f, 0.291667f);
            pathInstancePath.lineTo(14.000038f, 0.291667f);
            pathInstancePath.cubicTo(17.704947f, 0.291667f, 20.708368f, 3.2950885f, 20.708368f, 6.999997f);
            pathInstancePath.lineTo(20.708368f, 7.000037f);
            pathInstancePath.cubicTo(20.708368f, 10.704946f, 17.704947f, 13.708367f, 14.000038f, 13.708367f);
            pathInstancePath.lineTo(6.999997f, 13.708367f);
            pathInstancePath.cubicTo(3.2950885f, 13.708367f, 0.291667f, 10.704946f, 0.291667f, 7.000037f);
            pathInstancePath.lineTo(0.291667f, 6.999997f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-3618616);
            paintInstancePaint4.setColor(-3618616);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(14.7576f, 6.0f);
            pathInstancePath2.cubicTo(14.2053f, 6.0f, 13.7576f, 6.44772f, 13.7576f, 7.0f);
            pathInstancePath2.cubicTo(13.7576f, 7.55228f, 14.2053f, 8.0f, 14.7576f, 8.0f);
            pathInstancePath2.cubicTo(15.3099f, 8.0f, 15.7576f, 7.55228f, 15.7576f, 7.0f);
            pathInstancePath2.cubicTo(15.7576f, 6.44772f, 15.3099f, 6.0f, 14.7576f, 6.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(6.0f, 7.00002f);
            pathInstancePath2.cubicTo(6.0f, 6.44773f, 6.44772f, 6.00002f, 7.0f, 6.00002f);
            pathInstancePath2.cubicTo(7.55228f, 6.00002f, 8.0f, 6.44773f, 8.0f, 7.00002f);
            pathInstancePath2.cubicTo(8.0f, 7.5523f, 7.55228f, 8.00002f, 7.0f, 8.00002f);
            pathInstancePath2.cubicTo(6.44772f, 8.00002f, 6.0f, 7.5523f, 6.0f, 7.00002f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(9.75745f, 7.00002f);
            pathInstancePath2.cubicTo(9.75745f, 6.44773f, 10.2052f, 6.00002f, 10.7574f, 6.00002f);
            pathInstancePath2.cubicTo(11.3097f, 6.00002f, 11.7574f, 6.44773f, 11.7574f, 7.00002f);
            pathInstancePath2.cubicTo(11.7574f, 7.5523f, 11.3097f, 8.00002f, 10.7574f, 8.00002f);
            pathInstancePath2.cubicTo(10.2052f, 8.00002f, 9.75745f, 7.5523f, 9.75745f, 7.00002f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
