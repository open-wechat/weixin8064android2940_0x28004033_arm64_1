package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class trash_off_regular extends c {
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
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(6.77359f, 6.39999f);
            pathInstancePath.lineTo(7.58594f, 20.0475f);
            pathInstancePath.cubicTo(7.61109f, 20.4701f, 7.96116f, 20.8f, 8.38452f, 20.8f);
            pathInstancePath.lineTo(15.6155f, 20.8f);
            pathInstancePath.cubicTo(16.0389f, 20.8f, 16.389f, 20.4701f, 16.4141f, 20.0475f);
            pathInstancePath.lineTo(17.2265f, 6.39999f);
            pathInstancePath.lineTo(18.4286f, 6.39999f);
            pathInstancePath.lineTo(17.612f, 20.1188f);
            pathInstancePath.cubicTo(17.5491f, 21.1754f, 16.674f, 22.0f, 15.6155f, 22.0f);
            pathInstancePath.lineTo(8.38452f, 22.0f);
            pathInstancePath.cubicTo(7.32611f, 22.0f, 6.45095f, 21.1754f, 6.38806f, 20.1188f);
            pathInstancePath.lineTo(5.57146f, 6.39999f);
            pathInstancePath.lineTo(6.77359f, 6.39999f);
            pathInstancePath.close();
            pathInstancePath.moveTo(9.50003f, 8.99999f);
            pathInstancePath.lineTo(10.7f, 8.99999f);
            pathInstancePath.lineTo(11.2f, 18.0f);
            pathInstancePath.lineTo(10.0f, 18.0f);
            pathInstancePath.lineTo(9.50003f, 8.99999f);
            pathInstancePath.close();
            pathInstancePath.moveTo(13.3f, 8.99999f);
            pathInstancePath.lineTo(14.5f, 8.99999f);
            pathInstancePath.lineTo(14.0f, 18.0f);
            pathInstancePath.lineTo(12.8f, 18.0f);
            pathInstancePath.lineTo(13.3f, 8.99999f);
            pathInstancePath.close();
            pathInstancePath.moveTo(4.45908f, 2.35303f);
            pathInstancePath.lineTo(20.216f, 5.1314f);
            pathInstancePath.cubicTo(20.488f, 5.17935f, 20.6695f, 5.43868f, 20.6216f, 5.71062f);
            pathInstancePath.lineTo(20.5f, 6.39999f);
            pathInstancePath.lineTo(3.7583f, 3.44797f);
            pathInstancePath.lineTo(3.87985f, 2.75861f);
            pathInstancePath.cubicTo(3.92781f, 2.48666f, 4.18714f, 2.30507f, 4.45908f, 2.35303f);
            pathInstancePath.close();
            pathInstancePath.moveTo(10.7499f, 1.22837f);
            pathInstancePath.lineTo(14.6892f, 1.92296f);
            pathInstancePath.cubicTo(14.9611f, 1.97091f, 15.1427f, 2.23024f, 15.0948f, 2.50219f);
            pathInstancePath.lineTo(14.9732f, 3.19155f);
            pathInstancePath.lineTo(10.0492f, 2.32331f);
            pathInstancePath.lineTo(10.1707f, 1.63395f);
            pathInstancePath.cubicTo(10.2187f, 1.362f, 10.478f, 1.18042f, 10.7499f, 1.22837f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
