package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_selected_filled_dark extends c {
    private final int width = 70;
    private final int height = 70;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 70;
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
            paintInstancePaint3.setColor(-16268960);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(34.5679f, 0.0f);
            pathInstancePath.cubicTo(54.33037f, 0.0f, 70.0f, 15.66963f, 70.0f, 35.4321f);
            pathInstancePath.cubicTo(70.0f, 54.33037f, 54.33037f, 70.0f, 34.5679f, 70.0f);
            pathInstancePath.cubicTo(15.66963f, 70.0f, 0.0f, 54.33037f, 0.0f, 35.4321f);
            pathInstancePath.cubicTo(0.0f, 15.66963f, 15.66963f, 0.0f, 34.5679f, 0.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(52.03301f, 23.0f);
            pathInstancePath2.lineTo(30.091883f, 44.941124f);
            pathInstancePath2.lineTo(20.18198f, 35.031223f);
            pathInstancePath2.lineTo(17.0f, 38.213203f);
            pathInstancePath2.lineTo(27.970562f, 49.183765f);
            pathInstancePath2.cubicTo(29.142136f, 50.35534f, 31.04163f, 50.35534f, 32.213203f, 49.183765f);
            pathInstancePath2.lineTo(55.21499f, 26.18198f);
            pathInstancePath2.lineTo(52.03301f, 23.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
