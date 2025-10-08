package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class count_down_4 extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 80;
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
            paintInstancePaint3.setColor(-1);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(45.344f, 14.0f);
            pathInstancePath.lineTo(52.544f, 14.0f);
            pathInstancePath.lineTo(52.544f, 47.984f);
            pathInstancePath.lineTo(60.32f, 47.984f);
            pathInstancePath.lineTo(60.32f, 54.248f);
            pathInstancePath.lineTo(52.544f, 54.248f);
            pathInstancePath.lineTo(52.544f, 65.408f);
            pathInstancePath.lineTo(45.056f, 65.408f);
            pathInstancePath.lineTo(45.056f, 54.248f);
            pathInstancePath.lineTo(20.0f, 54.248f);
            pathInstancePath.lineTo(20.0f, 46.832f);
            pathInstancePath.lineTo(45.344f, 14.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(44.84f, 23.936f);
            pathInstancePath.lineTo(26.408f, 47.984f);
            pathInstancePath.lineTo(45.056f, 47.984f);
            pathInstancePath.lineTo(45.056f, 23.936f);
            pathInstancePath.lineTo(44.84f, 23.936f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
