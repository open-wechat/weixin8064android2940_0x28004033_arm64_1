package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_wecoin_entrance extends c {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-16777216);
            paintInstancePaint4.setStrokeWidth(1.2f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.0884f, 10.7079f);
            pathInstancePath.cubicTo(10.0884f, 10.7079f, 13.0574f, 8.9209f, 13.3214f, 5.4159f);
            pathInstancePath.cubicTo(13.3924f, 4.4879f, 13.0904f, 3.0409f, 12.6794f, 2.6249f);
            pathInstancePath.cubicTo(12.4344f, 2.3759f, 12.0134f, 2.5209f, 11.9804f, 2.8689f);
            pathInstancePath.cubicTo(11.9244f, 3.4389f, 11.7124f, 4.5189f, 11.1574f, 5.2589f);
            pathInstancePath.cubicTo(10.7114f, 5.8529f, 9.7674f, 6.5379f, 9.4294f, 6.7719f);
            pathInstancePath.cubicTo(8.6154f, 7.2499f, 7.8304f, 7.8489f, 7.1104f, 8.5689f);
            pathInstancePath.cubicTo(3.5844f, 12.0949f, 2.9154f, 17.1419f, 5.6154f, 19.8429f);
            pathInstancePath.cubicTo(8.3164f, 22.5429f, 13.3634f, 21.8739f, 16.8894f, 18.3479f);
            pathInstancePath.cubicTo(20.4154f, 14.8219f, 21.0844f, 9.7739f, 18.3844f, 7.0739f);
            pathInstancePath.cubicTo(17.4384f, 6.1279f, 16.0394f, 5.5629f, 14.9954f, 5.4459f);
            pathInstancePath.cubicTo(13.9514f, 5.3299f, 13.3554f, 5.4159f, 13.3554f, 5.4159f);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
