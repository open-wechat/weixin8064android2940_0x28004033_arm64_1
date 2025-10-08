package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_share_1_5pt extends c {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setColor(-16777216);
            paintInstancePaint3.setStrokeWidth(1.5f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(12.7537f, 14.9216f);
            pathInstancePath.lineTo(12.7537f, 14.1089f);
            pathInstancePath.lineTo(11.9436f, 14.174f);
            pathInstancePath.cubicTo(9.46173f, 14.3735f, 5.92828f, 15.7999f, 3.97771f, 20.0844f);
            pathInstancePath.cubicTo(3.49887f, 16.7414f, 4.21122f, 13.987f, 5.64017f, 11.9601f);
            pathInstancePath.cubicTo(7.12717f, 9.85081f, 9.42886f, 8.47338f, 12.1204f, 8.04924f);
            pathInstancePath.lineTo(12.7537f, 7.94945f);
            pathInstancePath.lineTo(12.7537f, 7.30838f);
            pathInstancePath.lineTo(12.7537f, 3.99803f);
            pathInstancePath.cubicTo(12.7537f, 3.85996f, 12.8656f, 3.74803f, 13.0037f, 3.74803f);
            pathInstancePath.cubicTo(13.0696f, 3.74803f, 13.1328f, 3.77404f, 13.1796f, 3.82041f);
            pathInstancePath.lineTo(20.3509f, 10.9237f);
            pathInstancePath.cubicTo(20.437f, 11.0089f, 20.4483f, 11.1422f, 20.3837f, 11.2393f);
            pathInstancePath.lineTo(20.3331f, 11.2965f);
            pathInstancePath.lineTo(13.1796f, 18.3821f);
            pathInstancePath.cubicTo(13.0815f, 18.4793f, 12.9232f, 18.4785f, 12.8261f, 18.3804f);
            pathInstancePath.cubicTo(12.7797f, 18.3336f, 12.7537f, 18.2704f, 12.7537f, 18.2045f);
            pathInstancePath.lineTo(12.7537f, 14.9216f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
