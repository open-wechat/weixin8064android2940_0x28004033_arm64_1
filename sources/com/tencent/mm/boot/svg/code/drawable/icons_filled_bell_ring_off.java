package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_bell_ring_off extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(55.3593f, 48.99534f);
            pathInstancePath.lineTo(66.27565f, 59.91169f);
            pathInstancePath.lineTo(63.09367f, 63.09367f);
            pathInstancePath.lineTo(12.18198f, 12.18198f);
            pathInstancePath.lineTo(15.363961f, 9.0f);
            pathInstancePath.lineTo(23.45535f, 17.09139f);
            pathInstancePath.cubicTo(25.319427f, 15.279549f, 27.57462f, 13.867977f, 30.08219f, 12.995409f);
            pathInstancePath.cubicTo(30.028131f, 12.671648f, 30.0f, 12.339109f, 30.0f, 12.0f);
            pathInstancePath.cubicTo(30.0f, 8.686292f, 32.68629f, 6.0f, 36.0f, 6.0f);
            pathInstancePath.cubicTo(39.31371f, 6.0f, 42.0f, 8.686292f, 42.0f, 12.0f);
            pathInstancePath.cubicTo(42.0f, 12.339109f, 41.971867f, 12.671648f, 41.91781f, 12.995409f);
            pathInstancePath.cubicTo(48.951862f, 15.443072f, 54.0f, 22.132008f, 54.0f, 30.0f);
            pathInstancePath.lineTo(54.0f, 42.0f);
            pathInstancePath.cubicTo(54.0f, 44.33178f, 54.4531f, 46.66356f, 55.3593f, 48.99534f);
            pathInstancePath.close();
            pathInstancePath.moveTo(53.636112f, 60.000072f);
            pathInstancePath.lineTo(39.0f, 60.00001f);
            pathInstancePath.lineTo(39.0f, 60.6f);
            pathInstancePath.cubicTo(39.0f, 62.256855f, 37.656853f, 63.6f, 36.0f, 63.6f);
            pathInstancePath.cubicTo(34.343147f, 63.6f, 33.0f, 62.256855f, 33.0f, 60.6f);
            pathInstancePath.lineTo(33.0f, 60.0f);
            pathInstancePath.lineTo(15.560121f, 60.0f);
            pathInstancePath.cubicTo(14.921177f, 60.0f, 14.2989235f, 59.795994f, 13.784002f, 59.4177f);
            pathInstancePath.cubicTo(12.448801f, 58.43678f, 12.161601f, 56.55919f, 13.142524f, 55.223988f);
            pathInstancePath.cubicTo(16.380814f, 50.815952f, 18.0f, 46.407974f, 18.0f, 42.0f);
            pathInstancePath.lineTo(18.0f, 30.0f);
            pathInstancePath.cubicTo(18.0f, 28.284155f, 18.240082f, 26.624384f, 18.688486f, 25.052446f);
            pathInstancePath.lineTo(53.636112f, 60.000072f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
