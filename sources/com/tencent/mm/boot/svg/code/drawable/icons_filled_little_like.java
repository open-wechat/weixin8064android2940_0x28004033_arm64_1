package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_little_like extends c {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(6.6f);
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(57.942196f, 21.72685f);
            pathInstancePath.cubicTo(55.65763f, 19.442284f, 52.663338f, 18.3f, 49.66905f, 18.3f);
            pathInstancePath.cubicTo(46.674755f, 18.3f, 43.680466f, 19.442284f, 41.395897f, 21.72685f);
            pathInstancePath.cubicTo(41.163303f, 21.959446f, 40.9035f, 22.215006f, 40.61644f, 22.493475f);
            pathInstancePath.lineTo(36.955902f, 25.987568f);
            pathInstancePath.lineTo(34.678135f, 23.841486f);
            pathInstancePath.cubicTo(34.31987f, 23.503931f, 33.988186f, 23.188755f, 33.68307f, 22.895971f);
            pathInstancePath.lineTo(32.499275f, 21.739794f);
            pathInstancePath.cubicTo(30.213083f, 19.446598f, 27.213144f, 18.3f, 24.213203f, 18.3f);
            pathInstancePath.cubicTo(21.218912f, 18.3f, 18.22462f, 19.442284f, 15.940054f, 21.72685f);
            pathInstancePath.cubicTo(13.678576f, 23.988329f, 12.536377f, 26.945248f, 12.5134f, 29.909332f);
            pathInstancePath.cubicTo(12.490443f, 32.870785f, 13.584305f, 35.83961f, 15.795814f, 38.12891f);
            pathInstancePath.lineTo(36.941f, 59.27432f);
            pathInstancePath.lineTo(58.085415f, 38.127476f);
            pathInstancePath.cubicTo(60.297375f, 35.83884f, 61.391483f, 32.870426f, 61.3687f, 29.909258f);
            pathInstancePath.cubicTo(61.345894f, 26.945274f, 60.203682f, 23.988337f, 57.942196f, 21.72685f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
