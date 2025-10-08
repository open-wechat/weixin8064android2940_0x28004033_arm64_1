package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_cart_edu_finger extends c {
    private final int width = 30;
    private final int height = 36;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 30;
        }
        if (i16 == 1) {
            return 36;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-1);
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(8.30133f, 20.4974f);
            pathInstancePath.lineTo(7.20042f, 3.56837f);
            pathInstancePath.cubicTo(7.08503f, 1.79399f, 8.37577f, 0.238496f, 10.141f, 0.0246285f);
            pathInstancePath.cubicTo(11.9198f, -0.190886f, 13.5534f, 1.03123f, 13.8488f, 2.79853f);
            pathInstancePath.lineTo(15.3199f, 11.5996f);
            pathInstancePath.lineTo(23.2265f, 12.889f);
            pathInstancePath.cubicTo(27.6911f, 13.617f, 30.6859f, 17.8717f, 29.8648f, 22.3202f);
            pathInstancePath.lineTo(27.9718f, 32.5764f);
            pathInstancePath.cubicTo(27.6578f, 34.2777f, 26.1742f, 35.5126f, 24.4441f, 35.5126f);
            pathInstancePath.lineTo(11.2152f, 35.5126f);
            pathInstancePath.cubicTo(10.6569f, 35.5126f, 10.1311f, 35.2496f, 9.79629f, 34.8028f);
            pathInstancePath.lineTo(0.650823f, 22.6002f);
            pathInstancePath.cubicTo(-0.26891f, 21.373f, -0.208332f, 19.6706f, 0.796295f, 18.5119f);
            pathInstancePath.cubicTo(1.94038f, 17.1923f, 3.92142f, 17.0095f, 5.28762f, 18.0975f);
            pathInstancePath.lineTo(8.30133f, 20.4974f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
