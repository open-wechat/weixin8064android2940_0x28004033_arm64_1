package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_previous_medium extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            paintInstancePaint3.setColor(-436207616);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(11.9754f, 4.77375f);
            pathInstancePath.lineTo(10.7035f, 3.5f);
            pathInstancePath.lineTo(6.70364f, 7.49387f);
            pathInstancePath.cubicTo(6.50805f, 7.68917f, 6.50802f, 8.0061f, 6.70356f, 8.20143f);
            pathInstancePath.lineTo(10.7073f, 12.2009f);
            pathInstancePath.lineTo(11.9794f, 10.9275f);
            pathInstancePath.lineTo(9.8497f, 8.8f);
            pathInstancePath.lineTo(14.0f, 8.8f);
            pathInstancePath.cubicTo(16.3196f, 8.8f, 18.2f, 10.6804f, 18.2f, 13.0f);
            pathInstancePath.cubicTo(18.2f, 15.3196f, 16.3196f, 17.2f, 14.0f, 17.2f);
            pathInstancePath.lineTo(4.8f, 17.2f);
            pathInstancePath.lineTo(4.8f, 17.1953f);
            pathInstancePath.lineTo(3.0f, 17.1953f);
            pathInstancePath.lineTo(3.0f, 19.0f);
            pathInstancePath.lineTo(14.0f, 19.0f);
            pathInstancePath.cubicTo(17.3137f, 19.0f, 20.0f, 16.3137f, 20.0f, 13.0f);
            pathInstancePath.cubicTo(20.0f, 9.68629f, 17.3137f, 7.0f, 14.0f, 7.0f);
            pathInstancePath.lineTo(9.74576f, 7.0f);
            pathInstancePath.lineTo(11.9754f, 4.77375f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
