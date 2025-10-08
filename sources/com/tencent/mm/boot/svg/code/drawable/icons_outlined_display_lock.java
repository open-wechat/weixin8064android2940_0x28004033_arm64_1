package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_display_lock extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(9.0f, 12.0f);
        pathInstancePath.cubicTo(7.34315f, 12.0f, 6.0f, 13.3431f, 6.0f, 15.0f);
        pathInstancePath.lineTo(6.0f, 54.0f);
        pathInstancePath.cubicTo(6.0f, 55.6569f, 7.34315f, 57.0f, 9.0f, 57.0f);
        pathInstancePath.lineTo(42.0f, 57.0f);
        pathInstancePath.lineTo(42.0f, 60.9001f);
        pathInstancePath.lineTo(27.0f, 60.9001f);
        pathInstancePath.cubicTo(25.3431f, 60.9001f, 24.0f, 62.2433f, 24.0f, 63.9001f);
        pathInstancePath.lineTo(24.0f, 64.5001f);
        pathInstancePath.lineTo(42.0f, 64.5001f);
        pathInstancePath.cubicTo(42.0001f, 66.1569f, 43.3432f, 67.5f, 45.0f, 67.5f);
        pathInstancePath.lineTo(69.0f, 67.5f);
        pathInstancePath.cubicTo(70.6569f, 67.5f, 72.0f, 66.1569f, 72.0f, 64.5f);
        pathInstancePath.lineTo(72.0f, 48.0f);
        pathInstancePath.cubicTo(72.0f, 46.3431f, 70.6569f, 45.0f, 69.0f, 45.0f);
        pathInstancePath.lineTo(66.0f, 45.0f);
        pathInstancePath.lineTo(66.0f, 44.1f);
        pathInstancePath.lineTo(66.0f, 15.0f);
        pathInstancePath.cubicTo(66.0f, 13.3431f, 64.6569f, 12.0f, 63.0f, 12.0f);
        pathInstancePath.lineTo(9.0f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(62.3999f, 45.0f);
        pathInstancePath.lineTo(62.3999f, 44.0546f);
        pathInstancePath.cubicTo(62.3774f, 40.5428f, 59.7551f, 38.1f, 57.0f, 38.1f);
        pathInstancePath.cubicTo(54.233f, 38.1f, 51.6f, 40.5639f, 51.6f, 44.1f);
        pathInstancePath.lineTo(51.6f, 45.0f);
        pathInstancePath.lineTo(62.3999f, 45.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.0f, 45.0f);
        pathInstancePath.lineTo(48.0f, 44.1f);
        pathInstancePath.cubicTo(48.0f, 38.7981f, 52.0294f, 34.5f, 57.0f, 34.5f);
        pathInstancePath.cubicTo(59.026f, 34.5f, 60.8957f, 35.2141f, 62.3999f, 36.4192f);
        pathInstancePath.lineTo(62.3999f, 15.5999f);
        pathInstancePath.lineTo(9.59985f, 15.5999f);
        pathInstancePath.lineTo(9.59985f, 53.3999f);
        pathInstancePath.lineTo(42.0f, 53.3999f);
        pathInstancePath.lineTo(42.0f, 48.0f);
        pathInstancePath.cubicTo(42.0f, 46.3431f, 43.3431f, 45.0f, 45.0f, 45.0f);
        pathInstancePath.lineTo(48.0f, 45.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.6f, 63.9f);
        pathInstancePath.lineTo(45.6f, 48.6f);
        pathInstancePath.lineTo(68.4f, 48.6f);
        pathInstancePath.lineTo(68.4f, 63.9f);
        pathInstancePath.lineTo(45.6f, 63.9f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
