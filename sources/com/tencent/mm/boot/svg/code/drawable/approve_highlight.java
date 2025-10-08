package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class approve_highlight extends c {
    private final int width = 15;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 15;
        }
        if (i16 == 1) {
            return 16;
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
            paintInstancePaint3.setColor(-11048043);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(7.624182f, 0.028621675f);
            pathInstancePath.cubicTo(8.509319f, 0.16048354f, 9.499581f, 1.0177877f, 9.499581f, 2.6104255f);
            pathInstancePath.cubicTo(9.499581f, 3.7757175f, 9.310068f, 4.4710493f, 9.25998f, 5.0160246f);
            pathInstancePath.lineTo(9.250553f, 5.149321f);
            pathInstancePath.lineTo(13.112538f, 5.149321f);
            pathInstancePath.cubicTo(13.726087f, 5.149321f, 14.986115f, 5.921881f, 14.769511f, 7.332844f);
            pathInstancePath.cubicTo(14.381703f, 9.8590355f, 13.046923f, 12.510862f, 12.854087f, 12.918297f);
            pathInstancePath.cubicTo(12.250458f, 14.193681f, 11.325146f, 15.007201f, 10.553953f, 15.093657f);
            pathInstancePath.lineTo(10.419558f, 15.101312f);
            pathInstancePath.lineTo(1.116654f, 15.101312f);
            pathInstancePath.cubicTo(0.5391967f, 15.101312f, 0.059571058f, 14.221435f, 0.005142627f, 13.623581f);
            pathInstancePath.lineTo(-9.094947E-13f, 13.515072f);
            pathInstancePath.lineTo(-9.094947E-13f, 6.9973793f);
            pathInstancePath.cubicTo(-9.094947E-13f, 6.2707405f, 0.56460977f, 5.710601f, 1.141133f, 5.643422f);
            pathInstancePath.lineTo(1.2564327f, 5.636656f);
            pathInstancePath.lineTo(1.9645185f, 5.636656f);
            pathInstancePath.cubicTo(1.9645185f, 5.636656f, 3.9314516f, 5.946601f, 4.789839f, 4.5230713f);
            pathInstancePath.cubicTo(5.600806f, 3.1786008f, 5.620325f, 2.1474245f, 5.620325f, 1.1710285f);
            pathInstancePath.cubicTo(5.620325f, 0.19463253f, 6.757516f, -0.10048854f, 7.624182f, 0.028621675f);
            pathInstancePath.close();
            pathInstancePath.moveTo(2.6656635f, 6.079402f);
            pathInstancePath.cubicTo(2.3895211f, 6.079402f, 2.1656635f, 6.3032594f, 2.1656635f, 6.579402f);
            pathInstancePath.lineTo(2.1656635f, 6.579402f);
            pathInstancePath.lineTo(2.1656635f, 14.04999f);
            pathInstancePath.cubicTo(2.1656635f, 14.326133f, 2.3895211f, 14.54999f, 2.6656635f, 14.54999f);
            pathInstancePath.cubicTo(2.9418058f, 14.54999f, 3.1656635f, 14.326133f, 3.1656635f, 14.04999f);
            pathInstancePath.lineTo(3.1656635f, 14.04999f);
            pathInstancePath.lineTo(3.1656635f, 6.579402f);
            pathInstancePath.cubicTo(3.1656635f, 6.3032594f, 2.9418058f, 6.079402f, 2.6656635f, 6.079402f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
