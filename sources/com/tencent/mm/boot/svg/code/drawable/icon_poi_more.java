package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_poi_more extends c {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-2565928);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.drawPath(pathInstancePath, c.instancePaint(paintInstancePaint3, looper));
            canvas.restore();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-2565928);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(72.0f, 0.0f);
            pathInstancePath2.lineTo(72.0f, 72.0f);
            pathInstancePath2.lineTo(0.0f, 72.0f);
            pathInstancePath2.lineTo(0.0f, 0.0f);
            pathInstancePath2.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.drawPath(pathInstancePath2, c.instancePaint(paintInstancePaint4, looper));
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint5.setColor(-16777216);
            Path pathInstancePath3 = c.instancePath(looper);
            pathInstancePath3.moveTo(18.0f, 18.0f);
            pathInstancePath3.lineTo(54.0f, 18.0f);
            pathInstancePath3.lineTo(54.0f, 24.0f);
            pathInstancePath3.lineTo(18.0f, 24.0f);
            pathInstancePath3.lineTo(18.0f, 18.0f);
            pathInstancePath3.close();
            canvas.drawPath(pathInstancePath3, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint6.setColor(-16777216);
            Path pathInstancePath4 = c.instancePath(looper);
            pathInstancePath4.moveTo(18.0f, 33.0f);
            pathInstancePath4.lineTo(54.0f, 33.0f);
            pathInstancePath4.lineTo(54.0f, 39.0f);
            pathInstancePath4.lineTo(18.0f, 39.0f);
            pathInstancePath4.lineTo(18.0f, 33.0f);
            pathInstancePath4.close();
            canvas.drawPath(pathInstancePath4, paintInstancePaint6);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint7.setColor(-16777216);
            Path pathInstancePath5 = c.instancePath(looper);
            pathInstancePath5.moveTo(18.0f, 48.0f);
            pathInstancePath5.lineTo(54.0f, 48.0f);
            pathInstancePath5.lineTo(54.0f, 54.0f);
            pathInstancePath5.lineTo(18.0f, 54.0f);
            pathInstancePath5.lineTo(18.0f, 48.0f);
            pathInstancePath5.close();
            canvas.drawPath(pathInstancePath5, paintInstancePaint7);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
