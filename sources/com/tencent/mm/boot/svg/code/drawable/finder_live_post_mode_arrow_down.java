package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_post_mode_arrow_down extends c {
    private final int width = 16;
    private final int height = 8;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 8;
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
            paintInstancePaint3.setColor(-419430401);
            paintInstancePaint3.setColor(-419430401);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(7.52567f, 6.41629f);
            pathInstancePath.lineTo(3.75443f, 2.64505f);
            pathInstancePath.lineTo(4.69724f, 1.70225f);
            pathInstancePath.lineTo(7.99707f, 5.00208f);
            pathInstancePath.lineTo(11.2969f, 1.70225f);
            pathInstancePath.lineTo(12.2397f, 2.64506f);
            pathInstancePath.lineTo(8.46847f, 6.41629f);
            pathInstancePath.cubicTo(8.20813f, 6.67664f, 7.78602f, 6.67664f, 7.52567f, 6.41629f);
            pathInstancePath.lineTo(7.52567f, 6.41629f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
