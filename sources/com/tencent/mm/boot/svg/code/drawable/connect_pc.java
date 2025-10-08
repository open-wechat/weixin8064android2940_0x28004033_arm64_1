package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class connect_pc extends c {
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
        pathInstancePath.moveTo(98.718056f, 16.4f);
        pathInstancePath.cubicTo(99.05054f, 16.4f, 99.17673f, 16.420479f, 99.29978f, 16.486292f);
        pathInstancePath.cubicTo(99.57952f, 16.823275f, 99.6f, 16.949463f, 99.6f, 17.281942f);
        pathInstancePath.lineTo(99.6f, 17.281942f);
        pathInstancePath.lineTo(99.6f, 74.718056f);
        pathInstancePath.cubicTo(99.6f, 75.05054f, 99.57952f, 75.17673f, 99.51371f, 75.29978f);
        pathInstancePath.cubicTo(99.17673f, 75.57952f, 99.05054f, 75.6f, 98.718056f, 75.6f);
        pathInstancePath.lineTo(98.718056f, 75.6f);
        pathInstancePath.lineTo(5.2819424f, 75.6f);
        pathInstancePath.cubicTo(4.949462f, 75.6f, 4.823275f, 75.57952f, 4.700217f, 75.51371f);
        pathInstancePath.cubicTo(4.4204793f, 75.17673f, 4.4f, 75.05054f, 4.4f, 74.718056f);
        pathInstancePath.lineTo(4.4f, 74.718056f);
        pathInstancePath.lineTo(4.4f, 17.281942f);
        pathInstancePath.cubicTo(4.4f, 16.949463f, 4.4204793f, 16.823275f, 4.4862914f, 16.700216f);
        pathInstancePath.cubicTo(4.823275f, 16.420479f, 4.949462f, 16.4f, 5.2819424f, 16.4f);
        pathInstancePath.lineTo(5.2819424f, 16.4f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(0.8f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(57.0f, 80.0f);
        pathInstancePath2.lineTo(57.0f, 87.59501f);
        pathInstancePath2.cubicTo(57.0f, 88.108765f, 57.389294f, 88.53893f, 57.900497f, 88.59005f);
        pathInstancePath2.lineTo(71.0995f, 89.90995f);
        pathInstancePath2.cubicTo(71.6107f, 89.96107f, 72.0f, 90.391235f, 72.0f, 90.90499f);
        pathInstancePath2.lineTo(72.0f, 91.0f);
        pathInstancePath2.cubicTo(72.0f, 91.552284f, 71.552284f, 92.0f, 71.0f, 92.0f);
        pathInstancePath2.lineTo(33.0f, 92.0f);
        pathInstancePath2.cubicTo(32.447716f, 92.0f, 32.0f, 91.552284f, 32.0f, 91.0f);
        pathInstancePath2.lineTo(32.0f, 90.90499f);
        pathInstancePath2.cubicTo(32.0f, 90.391235f, 32.389294f, 89.96107f, 32.900497f, 89.90995f);
        pathInstancePath2.lineTo(46.099503f, 88.59005f);
        pathInstancePath2.cubicTo(46.610706f, 88.53893f, 47.0f, 88.108765f, 47.0f, 87.59501f);
        pathInstancePath2.lineTo(47.0f, 80.0f);
        pathInstancePath2.lineTo(47.0f, 80.0f);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setStrokeWidth(0.8f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(98.87223f, 12.4f);
        pathInstancePath3.cubicTo(100.541985f, 12.4f, 101.15311f, 12.559718f, 101.76505f, 12.886991f);
        pathInstancePath3.cubicTo(102.34617f, 13.197774f, 102.80222f, 13.653834f, 103.11301f, 14.234948f);
        pathInstancePath3.cubicTo(103.440285f, 14.846895f, 103.6f, 15.458012f, 103.6f, 17.12777f);
        pathInstancePath3.lineTo(103.6f, 17.12777f);
        pathInstancePath3.lineTo(103.6f, 74.87223f);
        pathInstancePath3.cubicTo(103.6f, 76.541985f, 103.440285f, 77.15311f, 103.11301f, 77.76505f);
        pathInstancePath3.cubicTo(102.80222f, 78.34617f, 102.34617f, 78.80222f, 101.76505f, 79.11301f);
        pathInstancePath3.cubicTo(101.15311f, 79.440285f, 100.541985f, 79.6f, 98.87223f, 79.6f);
        pathInstancePath3.lineTo(98.87223f, 79.6f);
        pathInstancePath3.lineTo(5.1277704f, 79.6f);
        pathInstancePath3.cubicTo(3.4580119f, 79.6f, 2.8468952f, 79.440285f, 2.2349482f, 79.11301f);
        pathInstancePath3.cubicTo(1.6538347f, 78.80222f, 1.1977736f, 78.34617f, 0.88699067f, 77.76505f);
        pathInstancePath3.cubicTo(0.55971783f, 77.15311f, 0.4f, 76.541985f, 0.4f, 74.87223f);
        pathInstancePath3.lineTo(0.4f, 74.87223f);
        pathInstancePath3.lineTo(0.4f, 17.12777f);
        pathInstancePath3.cubicTo(0.4f, 15.458012f, 0.55971783f, 14.846895f, 0.88699067f, 14.234948f);
        pathInstancePath3.cubicTo(1.1977736f, 13.653834f, 1.6538347f, 13.197774f, 2.2349482f, 12.886991f);
        pathInstancePath3.cubicTo(2.8468952f, 12.559718f, 3.4580119f, 12.4f, 5.1277704f, 12.4f);
        pathInstancePath3.lineTo(5.1277704f, 12.4f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
