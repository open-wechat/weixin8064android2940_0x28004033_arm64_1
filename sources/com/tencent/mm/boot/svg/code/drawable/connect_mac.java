package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_mac extends c {
    private final int width = 104;
    private final int height = 104;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 104;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(0.8f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.4f, 16.4f);
        pathInstancePath.cubicTo(0.4f, 14.190861f, 2.190861f, 12.4f, 4.4f, 12.4f);
        pathInstancePath.lineTo(99.6f, 12.4f);
        pathInstancePath.cubicTo(101.809135f, 12.4f, 103.6f, 14.190861f, 103.6f, 16.4f);
        pathInstancePath.lineTo(103.6f, 75.6f);
        pathInstancePath.cubicTo(103.6f, 77.809135f, 101.809135f, 79.6f, 99.6f, 79.6f);
        pathInstancePath.lineTo(4.4f, 79.6f);
        pathInstancePath.cubicTo(2.190861f, 79.6f, 0.4f, 77.809135f, 0.4f, 75.6f);
        pathInstancePath.lineTo(0.4f, 16.4f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(0.8f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(60.0f, 79.5f);
        pathInstancePath2.lineTo(60.67726f, 85.25673f);
        pathInstancePath2.cubicTo(60.871513f, 86.90786f, 62.066837f, 88.26671f, 63.67972f, 88.66993f);
        pathInstancePath2.lineTo(68.029854f, 89.75746f);
        pathInstancePath2.cubicTo(68.60001f, 89.9f, 69.0f, 90.41229f, 69.0f, 91.0f);
        pathInstancePath2.cubicTo(69.0f, 91.552284f, 68.552284f, 92.0f, 68.0f, 92.0f);
        pathInstancePath2.lineTo(36.0f, 92.0f);
        pathInstancePath2.cubicTo(35.447716f, 92.0f, 35.0f, 91.552284f, 35.0f, 91.0f);
        pathInstancePath2.cubicTo(35.0f, 90.41229f, 35.399982f, 89.9f, 35.970142f, 89.75746f);
        pathInstancePath2.lineTo(40.32028f, 88.66993f);
        pathInstancePath2.cubicTo(41.933163f, 88.26671f, 43.128487f, 86.90786f, 43.32274f, 85.25673f);
        pathInstancePath2.lineTo(44.0f, 79.5f);
        pathInstancePath2.lineTo(44.0f, 79.5f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(0.8f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 66.5f);
        pathInstancePath3.lineTo(104.0f, 66.5f);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
