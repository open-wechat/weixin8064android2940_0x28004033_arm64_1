package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_icon_max_window_regular extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(26.3958f, 6.72745f);
        pathInstancePath.lineTo(19.0998f, 14.0234f);
        pathInstancePath.lineTo(17.9685f, 12.892f);
        pathInstancePath.lineTo(25.2644f, 5.59609f);
        pathInstancePath.lineTo(21.3291f, 5.59609f);
        pathInstancePath.lineTo(21.3291f, 3.99609f);
        pathInstancePath.lineTo(26.6624f, 3.99609f);
        pathInstancePath.cubicTo(27.3988f, 3.99609f, 27.9958f, 4.59305f, 27.9958f, 5.32943f);
        pathInstancePath.lineTo(27.9958f, 10.6628f);
        pathInstancePath.lineTo(26.3958f, 10.6628f);
        pathInstancePath.lineTo(26.3958f, 6.72745f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.9001f, 17.9765f);
        pathInstancePath2.lineTo(5.60415f, 25.2724f);
        pathInstancePath2.lineTo(5.60415f, 21.3371f);
        pathInstancePath2.lineTo(4.00415f, 21.3371f);
        pathInstancePath2.lineTo(4.00415f, 26.6705f);
        pathInstancePath2.cubicTo(4.00415f, 27.4069f, 4.6011f, 28.0038f, 5.33748f, 28.0038f);
        pathInstancePath2.lineTo(10.6708f, 28.0038f);
        pathInstancePath2.lineTo(10.6708f, 26.4038f);
        pathInstancePath2.lineTo(6.73553f, 26.4038f);
        pathInstancePath2.lineTo(14.0314f, 19.1079f);
        pathInstancePath2.lineTo(12.9001f, 17.9765f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
