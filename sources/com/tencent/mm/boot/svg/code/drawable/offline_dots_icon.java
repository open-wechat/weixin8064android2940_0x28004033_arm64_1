package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class offline_dots_icon extends c {
    private final int width = 9;
    private final int height = 58;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 9;
        }
        if (i16 == 1) {
            return 58;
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
            paintInstancePaint3.setColor(-3552823);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 3.0f);
            pathInstancePath.lineTo(0.0f, 12.0f);
            pathInstancePath.lineTo(9.0f, 12.0f);
            pathInstancePath.lineTo(9.0f, 3.0f);
            pathInstancePath.lineTo(0.0f, 3.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(0.0f, 24.0f);
            pathInstancePath.lineTo(0.0f, 33.0f);
            pathInstancePath.lineTo(9.0f, 33.0f);
            pathInstancePath.lineTo(9.0f, 24.0f);
            pathInstancePath.lineTo(0.0f, 24.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(0.0f, 45.0f);
            pathInstancePath.lineTo(0.0f, 54.0f);
            pathInstancePath.lineTo(9.0f, 54.0f);
            pathInstancePath.lineTo(9.0f, 45.0f);
            pathInstancePath.lineTo(0.0f, 45.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
