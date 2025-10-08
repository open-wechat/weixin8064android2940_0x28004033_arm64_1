package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_selected_filled_easymode extends c {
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 0.0f);
            pathInstancePath.lineTo(72.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 72.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.saveLayerAlpha(null, 0, 31);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16676542);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(35.5679f, 1.0f);
            pathInstancePath2.cubicTo(55.33037f, 1.0f, 71.0f, 16.66963f, 71.0f, 36.4321f);
            pathInstancePath2.cubicTo(71.0f, 55.33037f, 55.33037f, 71.0f, 35.5679f, 71.0f);
            pathInstancePath2.cubicTo(16.66963f, 71.0f, 1.0f, 55.33037f, 1.0f, 36.4321f);
            pathInstancePath2.cubicTo(1.0f, 16.66963f, 16.66963f, 1.0f, 35.5679f, 1.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(53.03301f, 24.0f);
            pathInstancePath2.lineTo(31.091883f, 45.941124f);
            pathInstancePath2.lineTo(21.18198f, 36.031223f);
            pathInstancePath2.lineTo(18.0f, 39.213203f);
            pathInstancePath2.lineTo(28.970562f, 50.183765f);
            pathInstancePath2.cubicTo(30.142136f, 51.35534f, 32.04163f, 51.35534f, 33.213203f, 50.183765f);
            pathInstancePath2.lineTo(56.21499f, 27.18198f);
            pathInstancePath2.lineTo(53.03301f, 24.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
