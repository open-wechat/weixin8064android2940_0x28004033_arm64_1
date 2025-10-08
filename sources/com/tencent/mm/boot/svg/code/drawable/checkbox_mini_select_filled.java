package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_mini_select_filled extends c {
    private final int width = 12;
    private final int height = 12;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 12;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16268960);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 6.0f);
        pathInstancePath.cubicTo(0.0f, 2.6862912f, 2.6862912f, 0.0f, 6.0f, 0.0f);
        pathInstancePath.lineTo(6.0f, 0.0f);
        pathInstancePath.cubicTo(9.313709f, 0.0f, 12.0f, 2.6862912f, 12.0f, 6.0f);
        pathInstancePath.lineTo(12.0f, 6.0f);
        pathInstancePath.cubicTo(12.0f, 9.313709f, 9.313709f, 12.0f, 6.0f, 12.0f);
        pathInstancePath.lineTo(6.0f, 12.0f);
        pathInstancePath.cubicTo(2.6862912f, 12.0f, 0.0f, 9.313709f, 0.0f, 6.0f);
        pathInstancePath.lineTo(0.0f, 6.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.83024f, 8.2528f);
        pathInstancePath2.lineTo(2.85034f, 6.2729f);
        pathInstancePath2.lineTo(3.34532f, 5.77792f);
        pathInstancePath2.lineTo(5.07773f, 7.51033f);
        pathInstancePath2.lineTo(9.03753f, 3.55054f);
        pathInstancePath2.lineTo(9.5325f, 4.04551f);
        pathInstancePath2.lineTo(5.32522f, 8.2528f);
        pathInstancePath2.cubicTo(5.18853f, 8.38948f, 4.96692f, 8.38948f, 4.83024f, 8.2528f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
